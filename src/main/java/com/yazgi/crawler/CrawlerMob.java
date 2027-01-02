package com.yazgi.crawler;

import com.yazgi.crawler.entity.CrawlerEntity;
import com.yazgi.crawler.entity.ModEntityTypes;
import com.yazgi.crawler.entity.ModSounds;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.resources.Identifier;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class CrawlerMob implements ModInitializer {
	public static final String MOD_ID = "crawler-mob";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ModEntityTypes.initialize();
		ModSounds.initialize();
		BiomeModifications.addSpawn(
				BiomeSelectors.foundInOverworld(),
				MobCategory.MONSTER,
				ModEntityTypes.CRAWLER,
				20,
				1,
				1
		);
		SpawnPlacements.register(
				ModEntityTypes.CRAWLER,
				SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				CrawlerEntity::checkCrawlerSpawnRules
		);
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
			if (entity instanceof Animal && damageSource.getEntity() instanceof Player player) {
				List<CrawlerEntity> crawlers = entity.level().getEntitiesOfClass(CrawlerEntity.class, entity.getBoundingBox().inflate(CrawlerEntity.ANIMAL_KILL_RADIUS));
				for (CrawlerEntity crawler : crawlers) {
					crawler.setTarget(player);
				}
			}
		});
		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
