package net.greenjab.nekomasfixed.util;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.DyeColor;

import static net.minecraft.world.item.DyeColor.*;

public enum TreasureGlints implements StringRepresentable {
    WATER("water", new DyeColor[]{LIGHT_BLUE, CYAN, BLUE}, 80, new int[]{}, null),
    FIRE("fire", new DyeColor[]{YELLOW, ExtraDyes.AMBER, ORANGE, RED}, 80, new int[]{}, null),
    ENDER("ender", new DyeColor[]{PINK, PURPLE}, 80, new int[]{}, null),
    RAINBOW("rainbow", new DyeColor[]{RED, ORANGE, ExtraDyes.AMBER, YELLOW, LIME, GREEN, CYAN, ExtraDyes.AQUA, LIGHT_BLUE, BLUE, ExtraDyes.INDIGO, PURPLE, MAGENTA, PINK, BROWN, ExtraDyes.MAROON, WHITE, LIGHT_GRAY, GRAY, BLACK}, 200, new int[]{}, null),
    FROSTFIRE("frostfire", new DyeColor[]{BLUE, LIGHT_BLUE, CYAN, ExtraDyes.AQUA, GREEN, LIME, YELLOW, ORANGE, ExtraDyes.AMBER, RED, PINK, PURPLE}, 140, new int[]{}, null),
    JUNGLE("jungle", new DyeColor[]{GREEN, LIME}, 80, new int[]{}, null),
    VOID("void", new DyeColor[]{BLACK, GRAY, LIGHT_GRAY}, 80, new int[]{}, null),
    SKY("sky", new DyeColor[]{CYAN, LIGHT_BLUE, WHITE}, 80, new int[]{}, null),
    ANCIENT("ancient", new DyeColor[]{ExtraDyes.MAROON, ExtraDyes.AMBER, ExtraDyes.INDIGO, ExtraDyes.AQUA}, 80, new int[]{}, null),
    SCULK("sculk", new DyeColor[]{CYAN}, 80, new int[]{0x0A1C23}, "textures/misc/sculk_glint.png");

    private final String id;
    private final DyeColor[] dyes;
    private final int cycleTicks;
    private final int[] extraColors;
    private final String texture;

    TreasureGlints(final String id, final DyeColor[] dyes, final int cycleTicks, int[] extraColors, String texture) {
        this.id = id;
        this.dyes = dyes;
        this.cycleTicks = cycleTicks;
        this.extraColors = extraColors;
        this.texture = texture;
    }

    @Override
    public String getSerializedName() {
        return this.id;
    }

    public DyeColor[] getDyes() {
        return dyes;
    }

    public int getCycleTicks() {
        return cycleTicks;
    }

    public int[] getExtraColors() {
        return extraColors;
    }

    public String getTexture() {
        return texture;
    }
}
