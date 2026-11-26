package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class BeaconFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        //Util.executeCommand(player,"playsound block.beacon.activate");
        Util.playSound(player,SoundEvents.BLOCK_BEACON_ACTIVATE);
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION,2400,1));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH,2400,1));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED,2400,1));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.HASTE,2400,1));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST,2400,1));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,2400,1));
    }
}
