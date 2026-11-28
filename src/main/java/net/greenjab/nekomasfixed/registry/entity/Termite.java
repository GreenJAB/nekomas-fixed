package net.greenjab.nekomasfixed.registry.entity;

import io.netty.buffer.ByteBuf;
import net.greenjab.nekomasfixed.registry.block.enums.HollowLogType;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.ByIdMap;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Comparator;
import java.util.Optional;
import java.util.function.IntFunction;
import java.util.function.Predicate;

public class Termite extends Monster {
    public static final EntityDataSerializer<State> STATE_SERIALIZER = EntityDataSerializer.forValueType(State.PACKET_CODEC);
    private static final EntityDataAccessor<State> STATE = SynchedEntityData.defineId(Termite.class, STATE_SERIALIZER);
    public final AnimationState swipeAnimationState = new AnimationState();
    private int swipeTicks;

    static {
        EntityDataSerializers.registerSerializer(STATE_SERIALIZER);
    }

    public Termite(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SearchForLogGoal(this));
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.4d));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6.0f));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 0.6F, false));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(STATE, State.IDLING);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.ATTACK_DAMAGE, 2d)
                .add(Attributes.ATTACK_SPEED, 1.6d)
                .add(Attributes.ATTACK_KNOCKBACK, 0.2d)
                .add(Attributes.MOVEMENT_SPEED, 0.4d)
                .add(Attributes.SAFE_FALL_DISTANCE, 2d)
                .add(Attributes.STEP_HEIGHT, 1d);
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        this.swipeTicks = 20;
        this.setState(State.SWIPING);
        return super.doHurtTarget(target);
    }

    private void setState(State state) {
        this.entityData.set(STATE, state);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
        if (STATE.equals(data)) {
            if (this.entityData.get(STATE) == State.SWIPING) {
                this.swipeAnimationState.start(this.tickCount);
            } else {
                this.swipeAnimationState.stop();
            }
            this.refreshDimensions();
        }
        super.onSyncedDataUpdated(data);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.entityData.get(STATE) == State.SWIPING && --this.swipeTicks <= 0) {
            this.setState(State.IDLING);
        }
    }

    private static class SearchForLogGoal extends Goal {
        private final Termite termite;
        private BlockPos targetPos;
        private int running;

        public SearchForLogGoal(Termite termite) {
            this.termite = termite;
        }

        @Override
        public boolean canUse() {
            return termite.getRandom().nextInt(40) == 0
                    && termite.level().isDay();
        }

        @Override
        public void start() {
            this.running = 0;
            Optional<BlockPos> target = Termite.findClosest(
                    termite.blockPosition(),
                    16,
                    8,
                    pos -> HollowLogType.getHollowBlock(termite.level().getBlockState(pos).getBlock()) != Blocks.AIR
            );

            target.ifPresent(pos -> {
                this.targetPos = pos;
                termite.getNavigation().moveTo(
                        pos.getX(), pos.getY(), pos.getZ(), 0.4
                );
            });
        }

        @Override
        public void tick() {
            if (targetPos == null) return;
            this.running++;
            if (termite.blockPosition().closerThan(targetPos, 1.5)) {
                BlockState state = termite.level().getBlockState(targetPos);
                BlockState newState = HollowLogType.getHollowState(state);
                if (newState != Blocks.AIR.defaultBlockState())
                    termite.level().setBlockAndUpdate(
                            targetPos,
                            newState
                    );

                this.stop();
            }
        }

        @Override
        public boolean canContinueToUse() {
            return running < 200 && targetPos != null;
        }

        @Override
        public void stop() {
            this.running = -1;
            this.targetPos = null;
        }
    }

    public static Optional<BlockPos> findClosest(BlockPos center, int horizontalRange, int verticalRange, Predicate<BlockPos> predicate) {
        return BlockPos.betweenClosedStream(
                        center.offset(-horizontalRange, -verticalRange, -horizontalRange),
                        center.offset(horizontalRange, verticalRange, horizontalRange)
                )
                .filter(predicate)
                .map(BlockPos::immutable)
                .min(Comparator.comparingDouble(center::distSqr));
    }

    public enum State {
        IDLING(0),
        SWIPING(1);

        public static final IntFunction<State> INDEX_TO_VALUE = ByIdMap.continuous(State::getIndex, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
        public static final StreamCodec<ByteBuf, State> PACKET_CODEC = ByteBufCodecs.idMapper(INDEX_TO_VALUE, State::getIndex);
        private final int index;

        State(final int index) {
            this.index = index;
        }

        public int getIndex() {
            return this.index;
        }
    }
}
