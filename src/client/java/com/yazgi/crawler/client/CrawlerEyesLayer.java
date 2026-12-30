package com.yazgi.crawler.client;

import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class CrawlerEyesLayer extends EyesLayer <CrawlerRenderState, CrawlerModel> {
    private static final RenderType CRAWLER_EYES = RenderTypes.eyes(Identifier.fromNamespaceAndPath("crawler-mob", "textures/entity/crawler_eyes.png"));

    public CrawlerEyesLayer(final RenderLayerParent<CrawlerRenderState, CrawlerModel> renderer) {
        super(renderer);
    }

    @Override
    public RenderType renderType() {
        return CRAWLER_EYES;
    }
}
