package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;

public class EmeraldBlockFunc extends ScepterFunc{
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.HERO_OF_THE_VILLAGE,24000,1));
        Util.playSound(player, SoundEvents.ENTITY_VILLAGER_CELEBRATE);
    }
}
