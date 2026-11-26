package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.network.payloads.BlessedPlayerAddPayload;
import com.blockscepter.network.payloads.BlessedPlayerRemovePayload;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TotemOfUndyingFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        BlessedPlayerManager.setPlayer(player,9600);
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d eyePos = player.getEyePos().add(player.getRotationVector().multiply(1));
        world.spawnParticles(ParticleTypes.TOTEM_OF_UNDYING,eyePos.x,eyePos.y,eyePos.z,20,0.3,0.3,0.3,0.01);
        Util.playSound(player,SoundEvents.ITEM_TOTEM_USE);
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,200,4));

    }


    public static class BlessedPlayerManager {
        private static final Map<UUID,Long> BLESSED_PLAYER_LIST = new HashMap<>();

        public static void removePlayer(PlayerEntity player){
            BLESSED_PLAYER_LIST.remove(player.getUuid());
            if(!player.getWorld().isClient){
                ServerPlayNetworking.send((ServerPlayerEntity) player,new BlessedPlayerRemovePayload());
            }
        }
        public static void setPlayer(PlayerEntity player,long durationTick){
            BLESSED_PLAYER_LIST.put(player.getUuid(),durationTick);
            if(!player.getWorld().isClient){
                ServerPlayNetworking.send((ServerPlayerEntity) player,new BlessedPlayerAddPayload(durationTick));
            }
        }
        public static boolean isBlessed(PlayerEntity player){
            return getPlayer(player)>=0;
        }
        public static boolean isBlessed(UUID playerID){
            return BLESSED_PLAYER_LIST.getOrDefault(playerID,-1L)>=0;
        }
        public static long getPlayer(PlayerEntity player){
            return BLESSED_PLAYER_LIST.getOrDefault(player.getUuid(),-1L);
        }

        public static void updateTick(MinecraftServer server){
            for(UUID uuid : BLESSED_PLAYER_LIST.keySet()){
                ServerPlayerEntity player = server.getPlayerManager().getPlayer(uuid);
                BLESSED_PLAYER_LIST.put(uuid, BLESSED_PLAYER_LIST.get(uuid)-1);
                if (player != null) {
                    Util.clearNegativeEffect(player);
                }
                if(BLESSED_PLAYER_LIST.get(uuid)<=0){
                    BLESSED_PLAYER_LIST.remove(uuid);
                }
            }
        }

        public static void updateTick(ServerPlayerEntity player){
            if(BLESSED_PLAYER_LIST.containsKey(player.getUuid())){
                UUID uuid = player.getUuid();
                BLESSED_PLAYER_LIST.put(uuid, BLESSED_PLAYER_LIST.get(uuid)-1);
                Util.clearNegativeEffect(player);
                if(BLESSED_PLAYER_LIST.get(uuid)<=0){
                    BLESSED_PLAYER_LIST.remove(uuid);
                }
            }
        }


    }

    public static void renderIcon(DrawContext context, InGameHud hud, UUID playerId){
        if(!BlessedPlayerManager.isBlessed(playerId))return;
        context.drawTexture(Identifier.of(BlockScepter.MOD_ID,"textures/gui/blessed_icon.png"),
                10,10,0,0,24,24,24,24);
    }

}
