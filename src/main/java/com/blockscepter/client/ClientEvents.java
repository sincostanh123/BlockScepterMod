package com.blockscepter.client;

import com.blockscepter.BlockScepter;
import com.blockscepter.scepter.CreatorFunc.CreatorModeManager;
import com.blockscepter.scepter.CreatorFunc.auxiliary.FlightManager;
import com.blockscepter.scepter.ScepterFunc.ScepterSubFuncs;
import com.blockscepter.scepter.ScepterFunc.functions.TotemOfUndyingFunc;
import com.blockscepter.server.ServerEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class ClientEvents {
    public static void register() {
        //创世神模式飞行管理
        FlightManager flightManager = new FlightManager();
        ClientTickEvents.START_CLIENT_TICK.register(flightManager::tick);
        // 权杖副功能时间监测
        ClientTickEvents.START_CLIENT_TICK.register(ScepterSubFuncs::clientKeyEvent);
        // 创世权杖功能处理
        ClientTickEvents.START_CLIENT_TICK.register(CreatorModeManager::clientKeyEvent);
        ClientTickEvents.START_CLIENT_TICK.register(ServerEvents.ServerEventProfiler::clientEvent);
        BlockScepter.LOGGER.info("Client Events Registered.");

        // HUD 渲染
        HudRenderCallback.EVENT.register((context, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            ClientPlayerEntity player = client.player;
            if (player == null) return;

            CreatorModeManager.renderHUD(context, client.inGameHud, player.getUuid());
            TotemOfUndyingFunc.renderIcon(context,client.inGameHud,player.getUuid());
        });
        BlockScepter.LOGGER.info("UI/HUD Renderer Registered.");
    }

}
