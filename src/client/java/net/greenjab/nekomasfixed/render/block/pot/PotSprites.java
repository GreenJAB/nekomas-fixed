package net.greenjab.nekomasfixed.render.block.pot;

import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registries.SheetRegistry;
import net.greenjab.nekomasfixed.registry.other.pot.EngravingMaterial;
import net.greenjab.nekomasfixed.registry.other.pot.PotFaceMaterial;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public final class PotSprites {
    private static final Identifier VANILLA_ATLAS = Identifier.withDefaultNamespace("textures/atlas/decorated_pot.png");
    private static final Identifier TERRACOTTA_ATLAS = SheetRegistry.TERRACOTTA_DECORATED_POT_SHEET;
    private static final Identifier ENGRAVED_ATLAS = SheetRegistry.POT_FACE_ITEMS_SHEET;

    private PotSprites() {
    }

    public static SpriteId base(PotFaceMaterial face) {
        return terracotta(face.id() + "_base");
    }

    public static SpriteId face(PotFaceMaterial face) {
        return terracotta(face.id() + "_side");
    }

    public static SpriteId side(PotFaceMaterial face, String sherd, @Nullable EngravingMaterial engraving) {
        if (engraving != null) return engraved(sherd, engraving);
        if (face.isBricks()) return vanilla(sherd);
        return terracotta("blank_" + sherd + "_pottery_pattern");
    }

    private static SpriteId terracotta(String name) {
        return new SpriteId(TERRACOTTA_ATLAS,
                NekomasFixed.id("entity/terracotta_decorated_pot/terracotta_decorated_pot_" + name));
    }

    private static SpriteId engraved(String sherd, EngravingMaterial engraving) {
        return new SpriteId(ENGRAVED_ATLAS, NekomasFixed.id("trims/entity/pot/" + sherd + "_" + engraving.id()));
    }

    private static SpriteId vanilla(String sherd) {
        String path = sherd.equals("blank")
                ? "entity/decorated_pot/decorated_pot_side"
                : "entity/decorated_pot/" + sherd + "_pottery_pattern";
        return new SpriteId(VANILLA_ATLAS, Identifier.withDefaultNamespace(path));
    }
}