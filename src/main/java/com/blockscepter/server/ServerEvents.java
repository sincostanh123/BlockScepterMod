package com.blockscepter.server;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.network.payloads.ServerProfilerSyncPayload;
import com.blockscepter.scepter.CreatorFunc.CreatorFuncs;
import com.blockscepter.scepter.ScepterFunc.functions.CampfireMainFunc;
import com.blockscepter.scepter.ScepterFunc.functions.NetheriteBlockFunc;
import com.blockscepter.scepter.ScepterFunc.functions.PlayerHeadFunc;
import com.blockscepter.scepter.ScepterFunc.functions.TotemOfUndyingFunc;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.impl.screenhandler.client.ClientNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public class ServerEvents {

    public static void register(){
        ServerTickEvents.START_SERVER_TICK.register(server -> {
            ServerEventProfiler.currentNanoTime = System.nanoTime();
//            TotemOfUndyingFunc.BlessedPlayerManager.updateTick(server);
            ServerScheduledEvent.tick(server);
            for(ServerPlayerEntity player : server.getPlayerManager().getPlayerList()){
                TotemOfUndyingFunc.BlessedPlayerManager.updateTick(player);
                CampfireMainFunc.holdingEffect(player);
                NetheriteBlockFunc.AttributeFunc.updateTick(player);
                CreatorFuncs.inCreatorMode(player);
                PlayerHeadFunc.tick(player);
            }
            ServerEventProfiler.eventMilliTime = (System.nanoTime() - ServerEventProfiler.currentNanoTime)/1e6;
            ServerEventProfiler.report(server);
        });

        AttackEntityCallback.EVENT.register(CampfireMainFunc::attackingEntity);
        AttackEntityCallback.EVENT.register(CreatorFuncs::attackingEntity);


        BlockScepter.LOGGER.info("Mod Server Events Registered.");

    }

    public static class ServerEventProfiler{
        public static boolean isEnabled = false;
        public static double eventMilliTime = 0;
        public static long currentNanoTime = 0;

        public static void report(MinecraftServer server){
            if(isEnabled && server!=null && server.getTicks()%20==0){
                server.getPlayerManager().getPlayerList().forEach(player ->
                        Util.tell(player, "server event consumed "+eventMilliTime+" ms"));
            }
        }

        public static void toggle(){
            isEnabled = !isEnabled;
        }

        public static void clientEvent(MinecraftClient client){
//            if(client.options.togglePerspectiveKey.wasPressed()){
//                toggle();
//                ClientPlayNetworking.send(new ServerProfilerSyncPayload(isEnabled));
//                client.options.togglePerspectiveKey.setPressed(true);
//            }
        }



    }



}
