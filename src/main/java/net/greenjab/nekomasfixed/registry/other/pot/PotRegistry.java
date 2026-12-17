package net.greenjab.nekomasfixed.registry.other.pot;

import net.greenjab.nekomasfixed.util.BlockDyeMap;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class PotRegistry {
    public static final PotFaceMaterial BRICKS = new PotFaceMaterial("bricks", 8735009, true);

    private static final Map<Block, PotFaceMaterial> FACES = new HashMap<>();
    private static final Map<Item, EngravingMaterial> ENGRAVINGS = new HashMap<>();
    private static final Map<Item, String> SHERDS = new HashMap<>();
    private static volatile boolean initialized;

    private PotRegistry() {
    }

    private static void ensureInitialized() {
        if (initialized) return;
        synchronized (PotRegistry.class) {
            if (initialized) return;
            registerEngravings();
            registerSherds();
            registerFaces();
            initialized = true;
        }
    }

    private static void registerEngravings() {
        engraving(Items.IRON_INGOT, "iron", 15527148);
        engraving(Items.GOLD_INGOT, "gold", 14594349);
        engraving(Items.DIAMOND, "diamond", 7269586);
        engraving(Items.RESIN_BRICK, "resin", 16545810);
        engraving(Items.REDSTONE, "redstone", 9901575);
        engraving(Items.NETHERITE_INGOT, "netherite", 6445145);
        engraving(Items.AMETHYST_SHARD, "amethyst", 10116294);
        engraving(Items.COPPER_INGOT, "copper", 11823181);
        engraving(Items.LAPIS_LAZULI, "lapis", 4288151);
        engraving(Items.QUARTZ, "quartz", 14931140);
        engraving(Items.EMERALD, "emerald", 1155126);
    }

    private static void registerSherds() {
        SHERDS.put(Items.BLADE_POTTERY_SHERD, "blade");
        SHERDS.put(Items.MOURNER_POTTERY_SHERD, "mourner");
        SHERDS.put(Items.MINER_POTTERY_SHERD, "miner");
        SHERDS.put(Items.PRIZE_POTTERY_SHERD, "prize");
        SHERDS.put(Items.SCRAPE_POTTERY_SHERD, "scrape");
        SHERDS.put(Items.PLENTY_POTTERY_SHERD, "plenty");
        SHERDS.put(Items.SHEAF_POTTERY_SHERD, "sheaf");
        SHERDS.put(Items.SHELTER_POTTERY_SHERD, "shelter");
        SHERDS.put(Items.SNORT_POTTERY_SHERD, "snort");
        SHERDS.put(Items.SKULL_POTTERY_SHERD, "skull");
    }

    private static void registerFaces() {
        for (DyeColor color : DyeColor.values()) {
            face(BlockDyeMap.GLAZED_TERRACOTTA.get(color), new PotFaceMaterial(color.getName(), color.getTextColor(), false));
            face(BlockDyeMap.TERRACOTTA.get(color), new PotFaceMaterial(color.getName(), color.getTextColor(), false));
        }
        face(Blocks.BRICKS, BRICKS);
        face(BlockDyeMap.GLAZED_TERRACOTTA.get(DyeColor.LIGHT_BLUE),
                new PotFaceMaterial("light_blue", DyeColor.LIGHT_BLUE.getTextColor(), true));
    }

    private static void engraving(Item item, String id, int chatColor) {
        ENGRAVINGS.put(item, new EngravingMaterial(id, chatColor));
    }

    private static void face(@Nullable Block block, PotFaceMaterial material) {
        if (block != null) FACES.put(block, material);
    }

    public static PotFaceMaterial face(Block block) {
        ensureInitialized();
        return FACES.getOrDefault(block, BRICKS);
    }

    public static PotFaceMaterial renderFace(Block block) {
        PotFaceMaterial material = face(block);
        return material.hasSprites() ? material : BRICKS;
    }

    public static @Nullable EngravingMaterial engraving(Item item) {
        ensureInitialized();
        return ENGRAVINGS.get(item);
    }

    public static String sherd(Item item) {
        ensureInitialized();
        return SHERDS.getOrDefault(item, "blank");
    }
}