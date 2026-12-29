package com.yazgi.crawler.client;

import com.yazgi.crawler.entity.ModEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class CrawlerMobClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(CrawlerModel.LAYER_LOCATION, CrawlerModel::createBodyLayer);
        EntityRenderers.register(ModEntityTypes.CRAWLER, CrawlerRenderer::new);
    }
}
