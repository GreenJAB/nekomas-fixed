package net.greenjab.nekomasfixed.util;

import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.NotNull;

public final class ExtraDyes {
    public static final DyeColor AMBER  = get("amber");
    public static final DyeColor AQUA   = get("aqua");
    public static final DyeColor INDIGO = get("indigo");
    public static final DyeColor MAROON = get("maroon");

    @NotNull
    private static DyeColor get(String name) {
        for (DyeColor c : DyeColor.values())
            if (c.getName().equals(name)) return c;
        throw new IllegalStateException("DyeColorMixin did not add " + name);
    }
}
