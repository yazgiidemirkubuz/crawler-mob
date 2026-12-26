package com.yazgi.crawler.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class CrawlerStalkGoal extends Goal {

    private final CrawlerEntity crawler;
    private static final double MIN_DISTANCE = 12;
    private static final double MAX_DISTANCE = 18;
    private static final double APPROACH_SPEED = 0.8;
    private static final double RETREAT_SPEED = 1;

    public CrawlerStalkGoal(CrawlerEntity crawler) {
        this.crawler = crawler;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.crawler.getTarget();
        if (target != null && target.isAlive() && target instanceof Player) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void tick() {
        LivingEntity target = this.crawler.getTarget();
        if (target == null) {
            return;
        }
        this.crawler.getLookControl().setLookAt(target);
        double distance = this.crawler.distanceTo(target);

        if (distance < MIN_DISTANCE) {
            if (this.crawler.getNavigation().isDone()) {
                Vec3 away = DefaultRandomPos.getPosAway(this.crawler, 16, 7, target.position());
                if (away != null) {
                    this.crawler.getNavigation().moveTo(away.x, away.y, away.z, RETREAT_SPEED);
                }
            }
        } else if (distance > MAX_DISTANCE) {
            this.crawler.getNavigation().moveTo(target, APPROACH_SPEED);
        } else {
            this.crawler.getNavigation().stop();
        }
    }


}
