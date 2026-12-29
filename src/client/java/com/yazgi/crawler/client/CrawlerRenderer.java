package com.yazgi.crawler.client;

import com.yazgi.crawler.entity.CrawlerEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class CrawlerRenderer extends MobRenderer<CrawlerEntity, LivingEntityRenderState, CrawlerModel> {
    private static final Identifier CRAWLER_LOCATION = Identifier.fromNamespaceAndPath("crawler-mob", "textures/entity/crawler.png");

    public CrawlerRenderer(final EntityRendererProvider.Context context) {
        super(context, new CrawlerModel(context.bakeLayer(CrawlerModel.LAYER_LOCATION)), 0.6F);
        this.addLayer(new CrawlerEyesLayer(this));
    }

    @Override
    public Identifier getTextureLocation(final LivingEntityRenderState state) {
        return CRAWLER_LOCATION;
    }

    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }
}
