package net.greenjab.nekomasfixed.render.block.pot;

import net.greenjab.nekomasfixed.registry.block.enums.SpriteFacing;
import net.greenjab.nekomasfixed.registry.other.PotEngravingDecoration;
import net.greenjab.nekomasfixed.registry.other.PotFaceDecoration;
import net.greenjab.nekomasfixed.registry.other.pot.PotFaceMaterial;
import net.greenjab.nekomasfixed.registry.other.pot.PotRegistry;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.PotDecorations;

import java.util.Optional;

public record PotAppearance(SpriteId base, SpriteId face, SpriteId front, SpriteId back, SpriteId left, SpriteId right) {

    public static PotAppearance fallback() {
        return of(PotDecorations.EMPTY, PotEngravingDecoration.EMPTY, PotFaceDecoration.FALLBACK_BRICKS);
    }

    public static PotAppearance of(PotDecorations decorations, PotEngravingDecoration engravings, PotFaceDecoration faceDecoration) {
        PotFaceMaterial face = PotRegistry.renderFace(faceDecoration.getSafeBlock());
        return new PotAppearance(
                PotSprites.base(face),
                PotSprites.face(face),
                resolveSide(face, decorations, engravings, SpriteFacing.FRONT),
                resolveSide(face, decorations, engravings, SpriteFacing.BACK),
                resolveSide(face, decorations, engravings, SpriteFacing.LEFT),
                resolveSide(face, decorations, engravings, SpriteFacing.RIGHT)
        );
    }


    private static SpriteId resolveSide(PotFaceMaterial face, PotDecorations decorations, PotEngravingDecoration engravings, SpriteFacing facing) {
        String sherd = PotRegistry.sherd(sherdItem(decorations, facing));
        Item engraved = engravings.getDecoration(facing);
        return PotSprites.side(face, sherd, engraved == Items.AIR ? null : PotRegistry.engraving(engraved));
    }

    private static Item sherdItem(PotDecorations decorations, SpriteFacing facing) {
        Optional<ItemStackTemplate> template = switch (facing) {
            case FRONT -> decorations.front();
            case BACK -> decorations.back();
            case LEFT -> decorations.left();
            case RIGHT -> decorations.right();
        };
        return template.map(t -> t.create().getItem()).orElse(Items.BRICK);
    }
}