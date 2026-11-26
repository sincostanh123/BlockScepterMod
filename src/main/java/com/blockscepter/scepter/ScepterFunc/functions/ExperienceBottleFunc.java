package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class ExperienceBottleFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

        ExperienceOrbEntity.spawn(world,player.getEyePos().add(player.getRotationVector().multiply(1)),3);
        ExperienceOrbEntity.spawn(world,player.getEyePos().add(player.getRotationVector().multiply(1)),3);
        ExperienceOrbEntity.spawn(world,player.getEyePos().add(player.getRotationVector().multiply(1)),3);
    }
}
