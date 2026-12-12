package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;

public class EnchantedGoldenAppleFunc extends ScepterFunc{
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 400, 1));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 2400, 3));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 6000, 0));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 6000, 0));
        Util.executeCommand(player,"particle item{item:{id:enchanted_golden_apple}} ^ ^1.2 ^0.3 0.1 0.1 0.1 0.07 10");
        Util.playSound(player, SoundEvents.ENTITY_PLAYER_BURP);
    }
}
