package com.yazgi.crawler.client;

import com.yazgi.crawler.entity.CrawlerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class CrawlerRenderer extends MobRenderer<CrawlerEntity, CrawlerRenderState, CrawlerModel> {
    private static final Identifier CRAWLER_LOCATION = Identifier.fromNamespaceAndPath("crawler-mob", "textures/entity/crawler.png");

    public CrawlerRenderer(final EntityRendererProvider.Context context) {
        super(context, new CrawlerModel(context.bakeLayer(CrawlerModel.LAYER_LOCATION)), 0.6F);
        this.addLayer(new CrawlerEyesLayer(this));
    }

    @Override
    public Identifier getTextureLocation(final CrawlerRenderState state) {
        return CRAWLER_LOCATION;
    }

    public CrawlerRenderState createRenderState() {
        return new CrawlerRenderState();
    }

    public void extractRenderState(final CrawlerEntity entity, final CrawlerRenderState state, final float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.attackAnimationState.copyFrom(entity.attackAnimationState);
        state.isStanding = entity.isStanding();
        state.standAnimationState.copyFrom(entity.standAnimationState);
        state.collapseAnimationState.copyFrom(entity.collapseAnimationState);
    }
}

