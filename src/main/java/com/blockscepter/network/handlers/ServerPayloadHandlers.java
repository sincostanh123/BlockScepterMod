package com.blockscepter.network.handlers;

import com.blockscepter.BlockScepter;
import com.blockscepter.network.payloads.*;
import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import com.blockscepter.scepter.CreatorFunc.CreatorFuncs;
import com.blockscepter.scepter.CreatorFunc.CreatorModeManager;
import com.blockscepter.item.ModItems;
//import com.blockscepter.network.payloads.CreationUIStateSyncPayload;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.scepter.ScepterFunc.ScepterSubFuncs;
import com.blockscepter.server.ServerEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.Objects;

public class ServerPayloadHandlers {

    public static void register() {
        //创世神状态同步处理器
        ServerPlayNetworking.registerGlobalReceiver(CreatorStateSyncPayload.ID, (payload, context) -> {
            Objects.requireNonNull(context.player().getServer()).execute(()->{
                CreatorModeManager.setActive(context.player(),payload.activate());
                if(payload.activate()){
                    CreatorFuncs.enterCreatorMode(context.player());
                }else{
                    CreatorFuncs.exitCreatorMode(context.player());
                }
            });
        });

        // 创世权杖功能处理器
        ServerPlayNetworking.registerGlobalReceiver(CreatorFuncExePayload.ID,
                (payload, context) -> {
                    int slot = payload.slot();
                    Objects.requireNonNull(context.player().getServer()).execute(() -> {
                        ServerPlayerEntity player = context.player();
                        if (CreatorModeManager.isActive(player.getUuid()) &&
                                isPlayerHoldingCreationScepter(player)) {
                            CreatorFunc function = CreatorFuncs.getFunction(slot);
                            if (function != null) {
                                function.execute(player);
                                player.getItemCooldownManager().set(ModItems.CREATION_SCEPTER, 10);
                            }
                        }
                    });
                });

        //创世神开启飞行处理器
        ServerPlayNetworking.registerGlobalReceiver(CreatorFlightSyncPayload.ID, (payload, context) -> {
            context.player().getAbilities().flying = payload.isFlying();
            context.player().sendAbilitiesUpdate();
        });

        //权杖副功能处理器
        ServerPlayNetworking.registerGlobalReceiver(ScepterSubFuncExePayload.ID, (payload, context) -> {
            ServerPlayerEntity player = context.player();
            if(player!=null){
                ScepterFunc function = ScepterSubFuncs.getFunc(payload.id());
                function.execute(player);
                player.getItemCooldownManager().set(player.getMainHandStack().getItem(),function.getCd());
            }
        });
        //服务器事务性能同步
        ServerPlayNetworking.registerGlobalReceiver(ServerProfilerSyncPayload.ID, (payload, context) -> {
            ServerEvents.ServerEventProfiler.isEnabled = payload.isEnabled();
        });

        BlockScepter.LOGGER.info("Mod Server Payload Handler Registered.");
    }

    private static boolean isPlayerHoldingCreationScepter(ServerPlayerEntity player) {
        return player.getMainHandStack().getItem() == ModItems.CREATION_SCEPTER;
    }
}
