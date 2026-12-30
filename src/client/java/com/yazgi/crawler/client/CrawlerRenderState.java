package com.yazgi.crawler.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class CrawlerRenderState extends LivingEntityRenderState {
    public final AnimationState standAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState collapseAnimationState = new AnimationState();
    public boolean isStanding;
}
