package net.greenjab.nekomasfixed.registries;

import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.greenjab.nekomasfixed.NekomasFixed;
import net.greenjab.nekomasfixed.registry.registries.EntityTypeRegistry;
import net.greenjab.nekomasfixed.render.entity.BaobabBoatRenderer;
import net.greenjab.nekomasfixed.render.entity.BigBoatRenderer;
import net.greenjab.nekomasfixed.render.entity.FakeBoatRenderer;
import net.greenjab.nekomasfixed.render.entity.HugeBoatRenderer;
import net.greenjab.nekomasfixed.render.entity.DerelictRenderer;
import net.greenjab.nekomasfixed.render.entity.DrenchedRenderer;
import net.greenjab.nekomasfixed.render.entity.FireBombRenderer;
import net.greenjab.nekomasfixed.render.entity.RimeRenderer;
import net.greenjab.nekomasfixed.render.entity.SuspiciousSpiderRenderer;
import net.greenjab.nekomasfixed.render.entity.MoobloomRenderer;
import net.greenjab.nekomasfixed.render.entity.TargetDummyRenderer;
import net.greenjab.nekomasfixed.render.entity.TermiteRenderer;
import net.greenjab.nekomasfixed.render.entity.ThrownWildfireTridentRenderer;
import net.greenjab.nekomasfixed.render.entity.WildfireRenderer;
import net.greenjab.nekomasfixed.render.entity.model.*;
import net.greenjab.nekomasfixed.util.BoatWoods;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class ModEntityRendererRegistry {

    public static final ModelLayerLocation BAOBAB_BOAT_LAYER =
            new ModelLayerLocation(NekomasFixed.id("boat/baobab"), "main");
    public static final ModelLayerLocation BAOBAB_CHEST_BOAT_LAYER =
            new ModelLayerLocation(NekomasFixed.id("chest_boat/baobab"), "main");
    public static final ModelLayerLocation TARGET_DUMMY =
            new ModelLayerLocation(NekomasFixed.id("target_dummy"), "main");
    public static final ModelLayerLocation TARGET_DUMMY_BASE =
            new ModelLayerLocation(NekomasFixed.id("target_dummy"), "base");
    public static final ModelLayerLocation TARGET_DUMMY_INNER_ARMOR =
            new ModelLayerLocation(NekomasFixed.id("target_dummy"), "inner_armor");
    public static final ModelLayerLocation TARGET_DUMMY_OUTER_ARMOR =
            new ModelLayerLocation(NekomasFixed.id("target_dummy"), "outer_armor");
    public static final ModelLayerLocation MOOBLOOM =
            new ModelLayerLocation(NekomasFixed.id("moobloom"), "main");
    public static final ModelLayerLocation MOOBLOOM_BABY =
            new ModelLayerLocation(NekomasFixed.id("moobloom"), "baby");
    public static final ModelLayerLocation DERELICT =
            new ModelLayerLocation(NekomasFixed.id("derelict"), "main");
    public static final ModelLayerLocation DERELICT_OUTER_LAYER =
            new ModelLayerLocation(NekomasFixed.id("derelict"), "outer");
    public static final ModelLayerLocation DRENCHED =
            new ModelLayerLocation(NekomasFixed.id("drenched"), "main");
    public static final ModelLayerLocation RIME =
            new ModelLayerLocation(NekomasFixed.id("rime"), "main");
    public static final ModelLayerLocation RIME_OUTER_LAYER =
            new ModelLayerLocation(NekomasFixed.id("rime"), "outer");
    public static final ModelLayerLocation FLOWER_CROWN =
            new ModelLayerLocation(NekomasFixed.id("flower_crown"), "main");
    public static final ModelLayerLocation GOAT_HORN_HELMET =
            new ModelLayerLocation(NekomasFixed.id("goat_horn_helmet"), "main");
    public static final ModelLayerLocation GOAT_HORN_HELMET_TRIM =
            new ModelLayerLocation(NekomasFixed.id("goat_horn_helmet"), "trim");
    public static final ModelLayerLocation SUSPICIOUS_SPIDER =
            new ModelLayerLocation(NekomasFixed.id("suspicious_spider"), "main");
    public static final ModelLayerLocation WILDFIRE =
            new ModelLayerLocation(NekomasFixed.id("wildfire"), "main");
    public static final ModelLayerLocation TERMITE =
            new ModelLayerLocation(NekomasFixed.id("termite"), "main");

    public static void registerEntityRenderer() {
        EntityModelLayerRegistry.registerModelLayer(BAOBAB_BOAT_LAYER, BoatModel::createBodyModel);
        EntityModelLayerRegistry.registerModelLayer(BAOBAB_CHEST_BOAT_LAYER, ChestBoatModel::createBodyModel);
        for (BoatWoods wood : BoatWoods.values()) {
            ModelLayerLocation big = new ModelLayerLocation(NekomasFixed.id("big_boat/" + wood.id()), "main");
            ModelLayerLocation huge = new ModelLayerLocation(NekomasFixed.id("huge_boat/" + wood.id()), "main");
            EntityModelLayerRegistry.registerModelLayer(big, BigBoatModel::createBodyLayer);
            EntityModelLayerRegistry.registerModelLayer(huge, HugeBoatModel::createBodyLayer);
            EntityRendererRegistry.register(EntityTypeRegistry.BIG_BOATS.get(wood), context -> new BigBoatRenderer(context, big));
            EntityRendererRegistry.register(EntityTypeRegistry.HUGE_BOATS.get(wood), context -> new HugeBoatRenderer(context, huge));
        }
        EntityModelLayerRegistry.registerModelLayer(TARGET_DUMMY, TargetDummyModel::createBodyModel);
        EntityModelLayerRegistry.registerModelLayer(TARGET_DUMMY_BASE, BasePlateModel::createBodyModel);
        EntityModelLayerRegistry.registerModelLayer(TARGET_DUMMY_INNER_ARMOR,
                () -> TargetDummyArmorModel.createBodyModel(new CubeDeformation(0.5F)));
        EntityModelLayerRegistry.registerModelLayer(TARGET_DUMMY_OUTER_ARMOR,
                () -> TargetDummyArmorModel.createBodyModel(new CubeDeformation(1.0F)));
        EntityModelLayerRegistry.registerModelLayer(MOOBLOOM, MoobloomModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(MOOBLOOM_BABY, BabyMoobloomModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(DERELICT, DerelictModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(DERELICT_OUTER_LAYER, DerelictModel::createOuterLayer);
        EntityModelLayerRegistry.registerModelLayer(DRENCHED, DrenchedModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(RIME, RimeModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(RIME_OUTER_LAYER, RimeModel::createOuterLayer);
        EntityModelLayerRegistry.registerModelLayer(SUSPICIOUS_SPIDER, SuspiciousSpiderModel::createBodyLayer);
        EntityModelLayerRegistry.registerModelLayer(WILDFIRE, WildfireModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(TERMITE, TermiteModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(FLOWER_CROWN, FlowerCrownModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(GOAT_HORN_HELMET, GoatHornHelmetModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(GOAT_HORN_HELMET_TRIM, GoatHornHelmetModel::getTexturedModelDataForTrim);

        EntityRendererRegistry.register(EntityTypeRegistry.BAOBAB_BOAT, context ->
                new BaobabBoatRenderer(context, BAOBAB_BOAT_LAYER, false,
                        NekomasFixed.id("textures/entity/boat/baobab.png")));
        EntityRendererRegistry.register(EntityTypeRegistry.BAOBAB_CHEST_BOAT, context ->
                new BaobabBoatRenderer(context, BAOBAB_CHEST_BOAT_LAYER, true,
                        NekomasFixed.id("textures/entity/chest_boat/baobab.png")));
        EntityRendererRegistry.register(EntityTypeRegistry.FAKE_BOAT, FakeBoatRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.TARGET_DUMMY, TargetDummyRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.CLEAR_ITEM_FRAME, ItemFrameRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.MOOBLOOM, MoobloomRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.DERELICT, DerelictRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.DRENCHED, DrenchedRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.RIME, RimeRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.SUSPICIOUS_SPIDER, SuspiciousSpiderRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.WILDFIRE, WildfireRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.TERMITE, TermiteRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.FIRE_BOMB, FireBombRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.WILDFIRE_TRIDENT, ThrownWildfireTridentRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.SLOWNESS_SNOWBALL, ThrownItemRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.SLINGSHOT_PROJECTILE, ThrownItemRenderer::new);
    }
}
