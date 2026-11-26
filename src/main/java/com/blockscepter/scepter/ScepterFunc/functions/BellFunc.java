package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;

public class BellFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        //Util.executeFunction(player,"playsound block.bell.use");
        Util.playSound(player, SoundEvents.BLOCK_BELL_USE);
        for(Entity entity : Util.getNearEntitiesInCube(player,4)){
            if(entity instanceof LivingEntity livingEntity){
                livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA,600,1));
                livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS,600,1));
                livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS,600,1));
            }
        }
    }

    @Override
    public int getCd() {
        return 15;
    }
}
