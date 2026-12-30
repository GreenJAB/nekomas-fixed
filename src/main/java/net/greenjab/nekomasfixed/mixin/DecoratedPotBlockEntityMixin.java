package net.greenjab.nekomasfixed.mixin;

import net.greenjab.nekomasfixed.registry.registries.ComponentRegistry;
import net.greenjab.nekomasfixed.target_access.DecoratedPotAccess;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.level.block.entity.DecoratedPotBlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Mixin(DecoratedPotBlockEntity.class)
public class DecoratedPotBlockEntityMixin implements DecoratedPotAccess {
    @Unique
    private List<Boolean> nekomasfixed$sherdGlowOverrides = nekomasfixed$getEmptyGlowOverrides();

    @Unique
    private static List<Boolean> nekomasfixed$getEmptyGlowOverrides() {
        return List.of(false, false, false, false);
    }

    @Override
    public boolean nekomasfixed$getSherdGlow(int index) {
        return nekomasfixed$sherdGlowOverrides.get(index);
    }

    @Override
    public void nekomasfixed$setSherdGlow(int index, boolean glowing) {
        nekomasfixed$sherdGlowOverrides = new ArrayList<>(nekomasfixed$sherdGlowOverrides);
        nekomasfixed$sherdGlowOverrides.set(index, glowing);
    }

    @Inject(at = @At("TAIL"), method = "saveAdditional")
    private void writeData(ValueOutput output, CallbackInfo ci) {
        if (
                nekomasfixed$getSherdGlow(0) ||
                nekomasfixed$getSherdGlow(1) ||
                nekomasfixed$getSherdGlow(2) ||
                nekomasfixed$getSherdGlow(3)
        ) {
            output.putByteArray(SHERD_GLOW_OVERRIDES_KEY, new byte[]{
                    (byte) (nekomasfixed$getSherdGlow(0) ? 1 : 0),
                    (byte) (nekomasfixed$getSherdGlow(1) ? 1 : 0),
                    (byte) (nekomasfixed$getSherdGlow(2) ? 1 : 0),
                    (byte) (nekomasfixed$getSherdGlow(3) ? 1 : 0)
            });
        }
    }

    @Inject(at = @At("TAIL"), method = "loadAdditional")
    private void readData(ValueInput input, CallbackInfo ci) {
        if (input != null) {
            Optional<byte[]> optionalOverrides = input.getOptionalByteArray(SHERD_GLOW_OVERRIDES_KEY);
            optionalOverrides.ifPresent(overrides ->
                    nekomasfixed$sherdGlowOverrides = IntStream.range(0, 4)
                            .mapToObj(i -> overrides[i] != 0)
                            .collect(Collectors.toList()));
        } else {
            nekomasfixed$sherdGlowOverrides = nekomasfixed$getEmptyGlowOverrides();
        }
    }

    @Inject(at = @At("TAIL"), method = "collectImplicitComponents")
    protected void addComponents(DataComponentMap.Builder components, CallbackInfo ci) {
        components.set(ComponentRegistry.SHERD_GLOW_OVERRIDES, nekomasfixed$sherdGlowOverrides);
    }

    @Inject(at = @At("TAIL"), method = "applyImplicitComponents")
    protected void readComponents(DataComponentGetter components, CallbackInfo ci) {
        this.nekomasfixed$sherdGlowOverrides = components.get(ComponentRegistry.SHERD_GLOW_OVERRIDES);
        if (nekomasfixed$sherdGlowOverrides == null) {
            nekomasfixed$sherdGlowOverrides = nekomasfixed$getEmptyGlowOverrides();
        }
    }

    @Inject(at = @At("TAIL"), method = "removeComponentsFromTag")
    protected void removeFromCopiedStackData(ValueOutput output, CallbackInfo ci) {
        output.discard(SHERD_GLOW_OVERRIDES_KEY);
    }
}
