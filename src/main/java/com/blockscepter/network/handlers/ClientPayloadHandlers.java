package com.blockscepter.network.handlers;

import com.blockscepter.BlockScepter;
import com.blockscepter.network.payloads.BlessedPlayerAddPayload;
import com.blockscepter.network.payloads.BlessedPlayerRemovePayload;
import com.blockscepter.network.payloads.CreatorStateSyncPayload;
import com.blockscepter.scepter.CreatorFunc.CreatorModeManager;
import com.blockscepter.scepter.ScepterFunc.functions.TotemOfUndyingFunc;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;

import java.util.UUID;


public class ClientPayloadHandlers {
    public static void register() {
        ClientPlayNetworking.registerGlobalReceiver(CreatorStateSyncPayload.ID,
                (payload, context) -> {
                    UUID playerId = context.player().getUuid();
                    CreatorModeManager.setActive(context.player(), payload.activate());
                });

        ClientPlayNetworking.registerGlobalReceiver(BlessedPlayerAddPayload.ID,
                (payload, context) -> {
                    PlayerEntity player = context.player();
                    TotemOfUndyingFunc.BlessedPlayerManager.setPlayer(player,payload.durationTick());
                });

        ClientPlayNetworking.registerGlobalReceiver(BlessedPlayerRemovePayload.ID,
                (payload, context) -> {
                    PlayerEntity player = context.player();
                    TotemOfUndyingFunc.BlessedPlayerManager.removePlayer(player);
                });

        BlockScepter.LOGGER.info("Mod Client Payload Handler Registered.");
    }
}
