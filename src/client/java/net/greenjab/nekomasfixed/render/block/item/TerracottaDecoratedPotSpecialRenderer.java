package net.greenjab.nekomasfixed.render.block.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.render.block.entity.TerracottaDecoratedPotBlockEntityRenderer;
import net.greenjab.nekomasfixed.render.block.entity.state.TerracottaDecoratePotRenderState;
import net.greenjab.nekomasfixed.render.block.pot.PotAppearance;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.PotDecorations;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class TerracottaDecoratedPotSpecialRenderer implements SpecialModelRenderer<PotAppearance> {

    private final TerracottaDecoratedPotBlockEntityRenderer decoratedPotRenderer;

    public TerracottaDecoratedPotSpecialRenderer(final TerracottaDecoratedPotBlockEntityRenderer decoratedPotRenderer) {
        this.decoratedPotRenderer = decoratedPotRenderer;
    }

    @Override
    public void submit(@Nullable PotAppearance appearance, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
        TerracottaDecoratePotRenderState state = new TerracottaDecoratePotRenderState();
        state.appearance = appearance != null ? appearance : PotAppearance.fallback();
        this.decoratedPotRenderer.submit(state, poseStack, submitNodeCollector, lightCoords, overlayCoords, outlineColor);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        this.decoratedPotRenderer.getExtents(output);
    }

    @Override
    public @Nullable PotAppearance extractArgument(ItemStack stack) {
        PotDecorations vanilla = stack.get(DataComponents.POT_DECORATIONS);
        PotFaceDecoration face = stack.get(ComponentRegistry.POT_FACE_BLOCK);
        PotEngravingDecoration engraving = stack.get(ComponentRegistry.POT_ENGRAVED_DECORATIONS);

        return PotAppearance.of(
                vanilla != null ? vanilla : PotDecorations.EMPTY,
                engraving != null ? engraving : PotEngravingDecoration.EMPTY,
                face != null ? face : PotFaceDecoration.FALLBACK_BRICKS
        );
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<PotAppearance> {
        public static final MapCodec<TerracottaDecoratedPotSpecialRenderer.Unbaked> MAP_CODEC = MapCodec.unit(new TerracottaDecoratedPotSpecialRenderer.Unbaked());

        @Override
        public MapCodec<? extends SpecialModelRenderer.Unbaked<PotAppearance>> type() {
            return MAP_CODEC;
        }

        public TerracottaDecoratedPotSpecialRenderer bake(final SpecialModelRenderer.BakingContext context) {
            return new TerracottaDecoratedPotSpecialRenderer(new TerracottaDecoratedPotBlockEntityRenderer(context));
        }
    }
}