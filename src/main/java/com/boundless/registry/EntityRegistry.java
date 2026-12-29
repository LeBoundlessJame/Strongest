package com.boundless.registry;

import com.boundless.BoundlessAPI;
import com.boundless.entity.ability.*;
import com.boundless.entity.divine_dogs.kuro.DivineDogKuroEntity;
import com.boundless.entity.divine_dogs.DivineDogShiroEntity;
import com.boundless.entity.finger_bearer.FingerBearerEntity;
import com.boundless.entity.gama.GamaEntity;
import com.boundless.entity.malevolent_shrine.MalevolentShrineEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class EntityRegistry {
    public static final EntityType<HeroActionEntity> HERO_ACTION_ENTITY = registerEntityType("hero_action", HeroActionEntity::new, 1, 1);
    public static final EntityType<DivineDogKuroEntity> DIVINE_DOG_KURO = registerEntityType("divine_dog_kuro", DivineDogKuroEntity::new, 0.6F, 0.85F, 0.68F);
    public static final EntityType<DivineDogShiroEntity> DIVINE_DOG_SHIRO = registerEntityType("divine_dog_shiro", DivineDogShiroEntity::new, 0.6F, 0.85F, 0.68F);
    public static final EntityType<GamaEntity> GAMA = registerEntityType("gama", GamaEntity::new, 0.6F, 0.85F, 0.68F);
    public static final EntityType<GrappleEntity> GRAPPLE = registerEntityType("grapple", GrappleEntity::new, 0.6F, 0.85F, 0.68F);
    public static final EntityType<OpenEntity> OPEN = registerEntityType("open", OpenEntity::new, 1, 1);
    public static final EntityType<MalevolentShrineEntity> MALEVOLENT_SHRINE = registerEntityType("malevolent_shrine", MalevolentShrineEntity::new, 8, 8);
    public static final EntityType<NailEntity> NAIL = registerEntityType("nail", NailEntity::new, 0.5f, 0.5f);
    public static final EntityType<CursedEnergyArrowEntity> CURSED_ENERGY_ARROW = registerEntityType("cursed_energy_arrow", CursedEnergyArrowEntity::new, 1, 1);

    public static final EntityType<FingerBearerEntity> FINGER_BEARER = registerEntityType("finger_bearer", FingerBearerEntity::new, 0.6F, 1.8F, 1.62F);

    public static <T extends Entity> EntityType<T> registerEntityType(String name, EntityType.EntityFactory<T> factory, float width, float height) {
        return Registry.register(Registries.ENTITY_TYPE, BoundlessAPI.id(name), EntityType.Builder.<T>create(factory, SpawnGroup.MISC).dimensions(width, height).build(name));
    }

    public static <T extends Entity> EntityType<T> registerEntityType(String name, EntityType.EntityFactory<T> factory, float width, float height, float eyeHeight) {
        return Registry.register(Registries.ENTITY_TYPE, BoundlessAPI.id(name), EntityType.Builder.<T>create(factory, SpawnGroup.MISC).dimensions(width, height).eyeHeight(eyeHeight).build(name));
    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(DIVINE_DOG_KURO, DivineDogKuroEntity.createWolfAttributes());
        FabricDefaultAttributeRegistry.register(DIVINE_DOG_SHIRO, DivineDogShiroEntity.createWolfAttributes());
        FabricDefaultAttributeRegistry.register(GAMA, GamaEntity.createFrogAttributes());
        FabricDefaultAttributeRegistry.register(FINGER_BEARER, FingerBearerEntity.createAttributes());
    }

    public static void initialize() {
        registerAttributes();
    }
}
