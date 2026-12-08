package net.greenjab.nekomasfixed.util;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.MapColor;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Locale;

public class ModColors implements StringRepresentable {
    public static final ModColors AMBER = new ModColors("amber", 0xE0AF0B, MapColor.GOLD);
    public static final ModColors AQUA = new ModColors("aqua", 0xA6CEC7, MapColor.TERRACOTTA_CYAN);
    public static final ModColors INDIGO = new ModColors("indigo", 0xFF453C8F, MapColor.TERRACOTTA_PURPLE);
    public static final ModColors MAROON = new ModColors("maroon", 0xFFA62D10, MapColor.TERRACOTTA_RED);

    public static final List<ModColors> VALUES = List.of(AMBER, AQUA, INDIGO, MAROON);

    private final String name;
    private final int color;
    private final MapColor mapColor;


    public ModColors(String name, int color, MapColor mapColor){
        this.name = name;
        this.color = color;
        this.mapColor = mapColor;
    }

    public String getName(){
        return name;
    }

    public int getColor(){
        return color;
    }

    public MapColor getMapColor(){
        return mapColor;
    }

    public DyeColor getDye(){
        return DyeColor.valueOf(name.toUpperCase(Locale.ROOT));
    }

    @Override
    public @NonNull String getSerializedName() {
        return this.name;
    }
}