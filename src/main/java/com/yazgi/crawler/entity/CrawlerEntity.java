package com.yazgi.crawler.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import org.jspecify.annotations.Nullable;


public class CrawlerEntity extends Monster implements NeutralMob {

    private static final double FORGET_DISTANCE = 75.0;
    public static final double ANIMAL_KILL_RADIUS = 35.0;
    private long angerStartTime;
    private static final EntityDataAccessor<Boolean> DATA_STANDING = SynchedEntityData.defineId(CrawlerEntity.class, EntityDataSerializers.BOOLEAN);
    private static final float STANDING_HEIGHT = 1.1F;
    public final AnimationState standAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState collapseAnimationState = new AnimationState();

    private @Nullable EntityReference<LivingEntity> persistentAngerTarget;
    private long persistentAngerEndTime;

    public CrawlerEntity(final EntityType<? extends CrawlerEntity> type, final Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 8).add(Attributes.FOLLOW_RANGE, 48);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(3, new CrawlerStalkGoal(this));
        this.goalSelector.addGoal(2, new CrawlerAmbushGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false, this::isAngryAt));

    }

    @Override
    public long getPersistentAngerEndTime() {
        return this.persistentAngerEndTime;
    }

    @Override
    public void setPersistentAngerEndTime(long endTime) {
        this.persistentAngerEndTime = endTime;
    }

    @Override
    public @Nullable EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(final @Nullable EntityReference<LivingEntity> persistentAngerTarget) {
        this.persistentAngerTarget = persistentAngerTarget;
        if (persistentAngerTarget != null) {
            angerStartTime = this.level().getGameTime();
        }
    }

    public long getAngerStartTime() {
        return angerStartTime;
    }

    @Override
    public void startPersistentAngerTimer() {
        setPersistentAngerEndTime(Long.MAX_VALUE);
    }

    @Override
    protected void addAdditionalSaveData(final ValueOutput output) {
        super.addAdditionalSaveData(output);
        this.addPersistentAngerSaveData(output);

    }

    @Override
    protected void readAdditionalSaveData(final ValueInput input) {
        super.readAdditionalSaveData(input);
        this.readPersistentAngerSaveData(this.level(), input);

    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide()) {
            this.updatePersistentAnger((ServerLevel) this.level(), true);
            LivingEntity target = EntityReference.getLivingEntity(this.getPersistentAngerTarget(), this.level());

            if (target != null && this.distanceToSqr(target) > FORGET_DISTANCE * FORGET_DISTANCE) {
                this.stopBeingAngry();
            }
        }
    }

    @Override
    protected void defineSynchedData(final SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(DATA_STANDING, false);
    }

    public boolean isStanding() {
        return this.entityData.get(DATA_STANDING);
    }

    public void setStanding(boolean standing) {
        this.entityData.set(DATA_STANDING, standing);
    }

    @Override
    protected EntityDimensions getDefaultDimensions(final Pose pose) {
        if (isStanding()) {
            return EntityDimensions.scalable(1.2F, STANDING_HEIGHT);
        } else {
            return super.getDefaultDimensions(pose);
        }
    }

    @Override
    public void onSyncedDataUpdated(final EntityDataAccessor<?> accessor) {
        super.onSyncedDataUpdated(accessor);
        if (accessor.equals(DATA_STANDING)) {
            this.refreshDimensions();
            if (isStanding()) {
                this.playSound(ModSounds.CRAWLER_STAND, 1.0F, 1.0F);
                collapseAnimationState.stop();
                standAnimationState.start(this.tickCount);
            } else if (standAnimationState.isStarted() || attackAnimationState.isStarted()) {
                standAnimationState.stop();
                attackAnimationState.stop();
                collapseAnimationState.start(this.tickCount);
            }
        }
    }

    public boolean canStandUp() {
        AABB standingBox = this.getBoundingBox().setMaxY(this.getY() + STANDING_HEIGHT);
        return this.level().noCollision(this, standingBox);
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        this.level().broadcastEntityEvent(this, EntityEvent.START_ATTACKING);
        return super.doHurtTarget(level, target);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == EntityEvent.START_ATTACKING) {
            this.standAnimationState.stop();
            this.attackAnimationState.start(this.tickCount);
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSounds.CRAWLER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ModSounds.CRAWLER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.CRAWLER_DEATH;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 250;
    }

    @Override
    public void playAmbientSound() {
        playSound(this.getAmbientSound(), 0.8F, getVoicePitch());
    }

    public static boolean checkCrawlerSpawnRules(EntityType<CrawlerEntity> type, ServerLevelAccessor level, EntitySpawnReason spawnReason, BlockPos pos, RandomSource random) {
        if (pos.getY() >= level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ())) {
           return (level.getBiome(pos).is(BiomeTags.IS_FOREST) || level.getBiome(pos).is(BiomeTags.IS_TAIGA)) && checkMobSpawnRules(type, level, spawnReason, pos, random);
        } else {
            return checkMonsterSpawnRules(type, level, spawnReason, pos, random);
        }
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason spawnReason) {
        return true;
    }

}
