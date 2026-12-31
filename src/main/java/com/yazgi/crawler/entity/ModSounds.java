package com.yazgi.crawler.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent CRAWLER_AMBIENT = register("entity.crawler.ambient");
    public static final SoundEvent CRAWLER_HURT = register("entity.crawler.hurt");
    public static final SoundEvent CRAWLER_DEATH = register("entity.crawler.death");
    public static final SoundEvent CRAWLER_STAND = register("entity.crawler.stand");

    private static SoundEvent register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath("crawler-mob", name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }
    public static void initialize() {}
}
