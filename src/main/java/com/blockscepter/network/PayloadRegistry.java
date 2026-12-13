package com.blockscepter.network;

import com.blockscepter.BlockScepter;
import com.blockscepter.network.payloads.*;
//import com.blockscepter.network.payloads.CreationUIStateSyncPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class PayloadRegistry {
    public static void register(){
        // 注册创世功能执行请求包
        PayloadTypeRegistry.playC2S().register(CreatorFuncExePayload.ID, CreatorFuncExePayload.CODEC);

        // 注册创世神状态同步网络包
        PayloadTypeRegistry.playS2C().register(CreatorStateSyncPayload.ID, CreatorStateSyncPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(CreatorStateSyncPayload.ID, CreatorStateSyncPayload.CODEC);

        //注册创世神飞行开启网络包
        PayloadTypeRegistry.playC2S().register(CreatorFlightSyncPayload.ID,CreatorFlightSyncPayload.CODEC);

        //注册不死图腾祝福玩家同步网络包
        PayloadTypeRegistry.playS2C().register(BlessedPlayerAddPayload.ID, BlessedPlayerAddPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(BlessedPlayerRemovePayload.ID,BlessedPlayerRemovePayload.CODEC);

        //注册权杖副功能执行请求包
        PayloadTypeRegistry.playC2S().register(ScepterSubFuncExePayload.ID,ScepterSubFuncExePayload.CODEC);

        //注册服务器事务性能分析同步包
        PayloadTypeRegistry.playC2S().register(ServerProfilerSyncPayload.ID,ServerProfilerSyncPayload.CODEC);

        //注册青金石块粒子效果请求包
        PayloadTypeRegistry.playS2C().register(LapisFuncParticlePayload.ID, LapisFuncParticlePayload.CODEC);

        BlockScepter.LOGGER.info("Mod Networking Payloads Registered.");

    }
}
