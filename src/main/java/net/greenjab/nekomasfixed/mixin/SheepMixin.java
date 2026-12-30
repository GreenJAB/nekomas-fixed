package net.greenjab.nekomasfixed.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.greenjab.nekomasfixed.target_access.SheepAccess;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Sheep.class)
public abstract class SheepMixin extends Animal implements SheepAccess {

    protected SheepMixin(EntityType<? extends Animal> entityType, Level world) {
        super(entityType, world);
    }

    @Unique
    private static final EntityDataAccessor<Boolean> SPOTTED = SynchedEntityData.defineId(Sheep.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private static final EntityDataAccessor<Boolean> GLOWING =
            SynchedEntityData.defineId(Sheep.class, EntityDataSerializers.BOOLEAN);

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Animal;mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"), method = "mobInteract", cancellable = true)
    private void interactMob (Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (itemStack.is(Items.GLOW_INK_SAC)) {
            if (!this.level().isClientSide() && !nekomasfixed$isGlowing()) {
                nekomasfixed$setGlowing(true);

                if (player instanceof ServerPlayer serverPlayer) {
                    CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY.trigger(serverPlayer, itemStack, this);
                }
                this.gameEvent(GameEvent.ENTITY_INTERACT, player);
                this.level().playSound(null, this, SoundEvents.GLOW_INK_SAC_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
                player.awardStat(Stats.ITEM_USED.get(itemStack.getItem()));
                itemStack.shrink(1);
                cir.setReturnValue(InteractionResult.SUCCESS_SERVER);
            } else {
                cir.setReturnValue(InteractionResult.CONSUME);
            }
        }
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void initSpottedTracker(SynchedEntityData.Builder entityData, CallbackInfo ci) {
        entityData.define(SPOTTED, false);
        entityData.define(GLOWING, false);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void writeSpottedNbt(ValueOutput output, CallbackInfo ci) {
        output.putBoolean("Spotted", this.entityData.get(SPOTTED));
        if (nekomasfixed$isGlowing()) {
            output.putBoolean("nekomasfixed.glowing", true);
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readSpottedNbt(ValueInput input, CallbackInfo ci) {
        this.entityData.set(SPOTTED, input.getBooleanOr("Spotted", false));
        nekomasfixed$setGlowing(input.getBooleanOr("nekomasfixed.glowing", false));
    }

    @Override
    public boolean nekomasfixed$isSpotted() {
        return this.entityData.get(SPOTTED);
    }

    @Override
    public void nekomasfixed$setSpotted(boolean spotted) {
        this.entityData.set(SPOTTED, spotted);
    }

    @Override
    public boolean nekomasfixed$isGlowing() {
        return this.entityData.get(GLOWING);
    }

    @Override
    public void nekomasfixed$setGlowing(boolean glowing) {
        this.entityData.set(GLOWING, glowing);
    }

    @Inject(method = "getColor", at = @At("HEAD"), cancellable = true)
    private void customGetColor(CallbackInfoReturnable<DyeColor> cir) {
        Sheep self = (Sheep)(Object)this;
        int id = self.getEntityData().get(Sheep.DATA_WOOL_ID) & 31;
        cir.setReturnValue(DyeColor.byId(id));
    }

    @Inject(method = "setColor", at = @At("HEAD"), cancellable = true)
    private void customSetColor(DyeColor color, CallbackInfo ci) {
        Sheep self = (Sheep)(Object)this;
        byte current = self.getEntityData().get(Sheep.DATA_WOOL_ID);
        self.getEntityData().set(Sheep.DATA_WOOL_ID, (byte)(current & 224 | color.getId() & 31));
        ci.cancel();
    }

    @Inject(method = "isSheared", at = @At("HEAD"), cancellable = true)
    private void customSheared(CallbackInfoReturnable<Boolean> cir) {
        Sheep self = (Sheep)(Object)this;
        cir.setReturnValue((self.getEntityData().get(Sheep.DATA_WOOL_ID) & 32) != 0);
    }

    @Inject(method = "setSheared", at = @At("HEAD"), cancellable = true)
    private void setShearedCustom(boolean value, CallbackInfo ci) {
        Sheep self = (Sheep)(Object)this;
        byte current = self.getEntityData().get(Sheep.DATA_WOOL_ID);
        if (value) {
            self.getEntityData().set(Sheep.DATA_WOOL_ID, (byte)(current | 32));
        } else {
            self.getEntityData().set(Sheep.DATA_WOOL_ID, (byte)(current & -33));
        }
        ci.cancel();
    }

    @WrapOperation(method = "lambda$shear$0", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;copyWithCount(I)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack swapWoolType(ItemStack instance, int count, Operation<ItemStack> original) {
        return original.call(nekomasfixed$getWool(instance), count);
    }
}