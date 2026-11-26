package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;

public class BrewingStandMainFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION,9600,2));
        addEffect(player,StatusEffects.RESISTANCE);
        addEffect(player,StatusEffects.SPEED);
        addEffect(player,StatusEffects.JUMP_BOOST);
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.INSTANT_HEALTH,1,1));
        addEffect(player,StatusEffects.WATER_BREATHING);
        addEffect(player,StatusEffects.FIRE_RESISTANCE);
        addEffect(player,StatusEffects.NIGHT_VISION);
        addEffect(player,StatusEffects.STRENGTH);
        addEffect(player,StatusEffects.INVISIBILITY);

        Util.playSound(player,SoundEvents.BLOCK_BREWING_STAND_BREW);
    }

    private static void addEffect(PlayerEntity player, RegistryEntry<StatusEffect> effect){
        player.addStatusEffect(new StatusEffectInstance(effect,9600,1));
    }
}
