package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.effect.ModStatusEffects;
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
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d eyePos = player.getEyePos().add(player.getRotationVector().multiply(1));
        world.spawnParticles(ParticleTypes.TOTEM_OF_UNDYING,eyePos.x,eyePos.y,eyePos.z,20,0.3,0.3,0.3,0.01);
        Util.playSound(player,SoundEvents.ITEM_TOTEM_USE);
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,200,4));
        player.addStatusEffect(new StatusEffectInstance(ModStatusEffects.BLESSING,3600));

    }


}
