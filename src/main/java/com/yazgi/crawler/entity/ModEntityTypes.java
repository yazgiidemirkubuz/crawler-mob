package com.yazgi.crawler.entity;

import com.yazgi.crawler.CrawlerMob;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Monster;

public class ModEntityTypes {
    public static final ResourceKey<EntityType<?>> CRAWLER_KEY = create("crawler");
    private static <T extends Entity> EntityType<T> register(final ResourceKey<EntityType<?>> id, final EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(id));
    }

    private static ResourceKey<EntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, CrawlerMob.id(name));
    }

    public static final EntityType<CrawlerEntity> CRAWLER = register(
            CRAWLER_KEY,
            EntityType.Builder.<CrawlerEntity>of(CrawlerEntity::new, MobCategory.MONSTER)
                    .sized(1.2F, 0.8F)
                    .notInPeaceful()
    );

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(CRAWLER, CrawlerEntity.createAttributes());
    }
}

