package com.example.witherzombie;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

public class WitherZombieMod implements ModInitializer {
    public static final String MOD_ID = "witherzombie";

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    // Mismas dimensiones que el zombie normal
    public static final EntityType<WitherZombie> WITHER_ZOMBIE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            id("wither_zombie"),
            EntityType.Builder.of(WitherZombie::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .fireImmune() // es del Nether: inmune al fuego y la lava
                    .build(MOD_ID + ":wither_zombie"));

    public static final Item WITHER_ZOMBIE_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            id("wither_zombie_spawn_egg"),
            new SpawnEggItem(WITHER_ZOMBIE, 0x1C1C1C, 0x3E5F55, new Item.Properties()));

    @Override
    public void onInitialize() {
        // Mismos atributos que el zombie vanilla (vida, daño, velocidad, etc.)
        FabricDefaultAttributeRegistry.register(WITHER_ZOMBIE, WitherZombie.createAttributes());

        SpawnPlacements.register(
                WITHER_ZOMBIE,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkAnyLightMonsterSpawnRules);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(WITHER_ZOMBIE_SPAWN_EGG));
    }
}
