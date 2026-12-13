package com.blockscepter.entity;

import com.blockscepter.BlockScepter;
import com.blockscepter.entity.type.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntityTypes {
    public static final EntityType<TestEntity> TEST_ENTITY = register(
            "test_entity",
            EntityType.Builder.create(TestEntity::new, SpawnGroup.MISC)
                    .dimensions(1f, 1f) // 宽度和高度
                    .maxTrackingRange(128) // 跟踪范围
                    .trackingTickInterval(1)
    );
    public static final EntityType<BlackHoleEntity> BLACK_HOLE = register(
            "black_hole",
            EntityType.Builder.create(BlackHoleEntity::new, SpawnGroup.MISC)
                    .dimensions(1f, 1f) // 宽度和高度
                    .maxTrackingRange(128) // 跟踪范围
                    .trackingTickInterval(1)
    );
    public static final EntityType<AttackMarkerEntity> ATTACK_MARKER = register(
            "attack_marker",
            EntityType.Builder.create(AttackMarkerEntity::new,SpawnGroup.MISC)
                    .dimensions(1f,1f)
                    .maxTrackingRange(128).trackingTickInterval(1)
    );
    public static final EntityType<GiantSwordEntity> GIANT_SWORD = register(
            "giant_sword",
            EntityType.Builder.create(GiantSwordEntity::new,SpawnGroup.MISC)
                    .dimensions(1f, 1f) // 宽度和高度
                    .maxTrackingRange(128) // 跟踪范围
                    .trackingTickInterval(1)
                    .eyeHeight(0)
    );
    public static final EntityType<WeaponAttackerEntity> WEAPON_MARKER_ENTITY = register(
            "weapon_marker",
            EntityType.Builder.create(WeaponAttackerEntity::new,SpawnGroup.MISC)
                    .dimensions(1f,1f)
                    .maxTrackingRange(128).trackingTickInterval(1)
    );
    public static final EntityType<AreaAttacker> AREA_ATTACKER = register(
            "area_attacker",
            EntityType.Builder.create(AreaAttacker::new,SpawnGroup.MISC)
                    .dimensions(1f,1f)
                    .maxTrackingRange(128).trackingTickInterval(1)
    );
    public static final EntityType<ShieldEntity> SHIELD_ENTITY = register(
            "shield",
            EntityType.Builder.create(ShieldEntity::new,SpawnGroup.MISC)
                    .dimensions(1f,1f)
                    .maxTrackingRange(128).trackingTickInterval(1)
    );
    public static final EntityType<LightBeamEntity> LIGHT_BEAM = register(
            "light_beam",
            EntityType.Builder.create(LightBeamEntity::new,SpawnGroup.MISC)
                    .dimensions(1f,1f)
                    .maxTrackingRange(128).trackingTickInterval(1)
    );


    private static <T extends Entity> EntityType<T> register(String id,EntityType.Builder<T> entityType){
        return Registry.register(
                Registries.ENTITY_TYPE,
                Identifier.of(BlockScepter.MOD_ID,id),
                entityType.build(id)
        );
    }
    public static <T extends Entity> EntityType<T> register(String id, EntityType.EntityFactory<T> entityFactory){
        return Registry.register(
                Registries.ENTITY_TYPE,
                Identifier.of(BlockScepter.MOD_ID,id),
                EntityType.Builder.create(entityFactory, SpawnGroup.MISC).build(id)
        );
    }

    public static void registerModEntityTypes(){
        BlockScepter.LOGGER.info("Mod Entity Types Registered.");
    }
    public static void registerModEntityAttributes(){
        //FabricDefaultAttributeRegistry.register(ModEntityType.BLACK_HOLE, BlackHoleEntity.createBlackHoleAttribute());
        BlockScepter.LOGGER.info("Mod Entity Attributes Registered.");
    }


}
