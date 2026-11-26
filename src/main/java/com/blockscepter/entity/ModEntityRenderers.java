package com.blockscepter.entity;

import com.blockscepter.BlockScepter;
import com.blockscepter.entity.renderer.*;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class ModEntityRenderers {

    public static void register(){
        EntityRendererRegistry.register(ModEntityTypes.BLACK_HOLE, BlackHoleRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.ATTACK_MARKER, AttackMarkerRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.GIANT_SWORD, GiantSwordRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.WEAPON_MARKER_ENTITY, WeaponMarkerRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.TEST_ENTITY, TestEntityRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.AREA_ATTACKER, AreaAttackerRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.SHIELD_ENTITY, ShieldEntityRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.LIGHT_BEAM, LightBeamRenderer::new);
        BlockScepter.LOGGER.info("Mod Entity Renderers Registered.");
    }
}
