package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class GoldenCarrotFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.SATURATION,3600));
        Util.executeCommand(player,"particle item{item:{id:golden_carrot}} ^ ^1.2 ^0.3 0.1 0.1 0.1 0.07 10");
        Util.playSound(player, SoundEvents.ENTITY_PLAYER_BURP);
    }
}
