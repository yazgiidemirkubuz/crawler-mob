package com.yazgi.crawler.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class CrawlerAmbushGoal extends MeleeAttackGoal {
    private static final float LOW_HEALTH = 10.0F;
    private static final int COMBAT_MEMORY = 100;
    private static final long ATTACK_COOLDOWN = 80L;
    private long lastAttackTime;
    private static final double CORNERED_DISTANCE = 4.0;
    private final CrawlerEntity crawler;
    private static final long ANGER_GRACE = 100L;
    private static final int WARNING_TIME = 8;
    private int warningTicks;
    private static final double STAND_DISTANCE = 3.0;
    private boolean hasStood;

    public CrawlerAmbushGoal(CrawlerEntity crawler) {
        super(crawler, 1.5, true);
        this.crawler = crawler;
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.mob.getTarget();

        if (target == null) {
            return false;
        }
        boolean lowHealth = target.getHealth() <= LOW_HEALTH;

        return isCooldownOver() && (lowHealth || isInCombat(target) || isCornered(target)) && super.canUse();
    }

    private boolean isCooldownOver() {
        return this.mob.level().getGameTime() - this.lastAttackTime >= ATTACK_COOLDOWN;
    }

    @Override
    protected void checkAndPerformAttack(LivingEntity target) {
        if (this.canPerformAttack(target)) {
            super.checkAndPerformAttack(target);
            this.lastAttackTime = this.mob.level().getGameTime();
        }
    }

    @Override
    public boolean canContinueToUse() {
        return isCooldownOver() && super.canContinueToUse();
    }

    private boolean isInCombat(LivingEntity target) {
        LivingEntity attacker = target.getLastHurtByMob();
        if (attacker != null && attacker != this.mob && target.tickCount - target.getLastHurtByMobTimestamp() < COMBAT_MEMORY) {
            return true;
        }
        LivingEntity victim = target.getLastHurtMob();
        if (victim != null && victim != this.mob && target.tickCount - target.getLastHurtMobTimestamp() < COMBAT_MEMORY) {
            return true;
        }
        return false;
    }

    private boolean isCornered(LivingEntity target) {
        if (this.mob.getLastHurtByMob() == target && this.mob.tickCount - this.mob.getLastHurtByMobTimestamp() < COMBAT_MEMORY && this.mob.distanceTo(target) < CORNERED_DISTANCE && this.mob.level().getGameTime() - this.crawler.getAngerStartTime() > ANGER_GRACE) {
            return true;
        }
        return false;
    }

    @Override
    public void start() {
        super.start();
        hasStood = false;
        warningTicks = 0;

    }

    @Override
    public void stop() {
        super.stop();
        this.crawler.setStanding(false);
    }

    @Override
    public void tick() {
        LivingEntity target = this.mob.getTarget();
        if (!hasStood && target != null && this.mob.distanceTo(target) < STAND_DISTANCE) {
            if (crawler.canStandUp()) {
                this.crawler.setStanding(true);
                hasStood = true;
                warningTicks = WARNING_TIME;
            } else {
                this.crawler.getNavigation().stop();
                this.crawler.getLookControl().setLookAt(target);
                return;
            }
        }

        if (warningTicks > 0) {
            warningTicks--;
            this.crawler.getNavigation().stop();
            if (target != null) {
                this.crawler.getLookControl().setLookAt(target);
            }
            return;
        }
        super.tick();
    }
}
