package com.blockscepter.network.handlers;

import com.blockscepter.BlockScepter;
import com.blockscepter.network.payloads.BlessedPlayerAddPayload;
import com.blockscepter.network.payloads.BlessedPlayerRemovePayload;
import com.blockscepter.network.payloads.CreatorStateSyncPayload;
import com.blockscepter.network.payloads.LapisFuncParticlePayload;
import com.blockscepter.scepter.CreatorFunc.CreatorModeManager;
import com.blockscepter.scepter.ScepterFunc.functions.TotemOfUndyingFunc;
import it.unimi.dsi.fastutil.ints.IntList;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.entity.player.PlayerEntity;

import java.util.List;
import java.util.UUID;


public class ClientPayloadHandlers {
    public static void register() {
        ClientPlayNetworking.registerGlobalReceiver(CreatorStateSyncPayload.ID,
                (payload, context) -> {
                    UUID playerId = context.player().getUuid();
                    CreatorModeManager.setActive(context.player(), payload.activate());
                });

        ClientPlayNetworking.registerGlobalReceiver(LapisFuncParticlePayload.ID,
                (payload, context) ->{
                    ClientWorld world = (ClientWorld) context.player().getWorld();
                    world.addFireworkParticle(
                            payload.x(), payload.y(), payload.z(),
                            0,0,0,
                            List.of(new FireworkExplosionComponent(
                                    FireworkExplosionComponent.Type.LARGE_BALL,
                                    IntList.of(0x0000FF),IntList.of(),
                                    false,true
                            ))
                    );
                });

        BlockScepter.LOGGER.info("Mod Client Payload Handler Registered.");
    }
}
