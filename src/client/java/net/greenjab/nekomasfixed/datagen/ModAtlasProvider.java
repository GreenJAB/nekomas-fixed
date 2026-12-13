package net.greenjab.nekomasfixed.datagen;

import net.greenjab.nekomasfixed.registries.SheetRegistry;
import net.minecraft.client.data.AtlasProvider;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.renderer.texture.atlas.SpriteSource;
import net.minecraft.client.renderer.texture.atlas.sources.PalettedPermutations;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.providers.EnchantmentProvider;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.minecraft.world.level.block.entity.DecoratedPotPattern;
import net.minecraft.world.level.block.entity.DecoratedPotPatterns;
import org.spongepowered.asm.mixin.Unique;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ModAtlasProvider extends AtlasProvider {


    private static final List<String> ENGRAVED_PATTERNS = List.of(
            "blank", "blade", "miner", "mourner", "plenty", "prize",
            "scrape", "sheaf", "shelter", "skull", "snort");


    public ModAtlasProvider(PackOutput output) {
        super(output);
    }


    @Unique
    private static List<SpriteSource> sherdFaces() {
        List<Identifier> textures = ENGRAVED_PATTERNS.stream()
                .map(pattern -> Identifier.fromNamespaceAndPath("nekomasfixed", "trims/entity/pot/" + pattern))
                .toList();

        Map<String, Identifier> trimPaletteValues = Arrays.stream(TrimMaterials.Palette.values())
                .collect(Collectors.toMap(TrimMaterials.Palette::suffix, TrimMaterials.Palette::id));

        return List.of(new PalettedPermutations(textures, AtlasProvider.TRIM_PALETTE_KEY, trimPaletteValues));
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {

        return CompletableFuture.allOf(
                this.storeAtlas(cache, Identifier.fromNamespaceAndPath("nekomasfixed","custom_pot"), sherdFaces()),
                this.storeAtlas(cache, Identifier.fromNamespaceAndPath("nekomasfixed","terracotta_decorated_pot"), simpleMapper(SheetRegistry.TERRACOTTA_DECORATED_POT_MAPPER))
        );

    }
}
