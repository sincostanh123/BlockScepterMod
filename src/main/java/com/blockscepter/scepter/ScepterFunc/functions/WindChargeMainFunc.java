package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;

public class WindChargeMainFunc extends ScepterFunc {

    public static final double finalSpeed = 2.5;
    public static final double keepRatio = 0.5;
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d rotation = player.getRotationVector();
        Vec3d v0 = player.getVelocity();
        Vec3d v1 = v0.multiply(keepRatio).add(rotation.multiply(finalSpeed*(1-keepRatio)));
        if(v1.length() > finalSpeed){
            v1 = v1.normalize().multiply(v0.length());
        }
        player.setVelocity(v1);
        player.velocityModified = true;

        Util.playSound(player, SoundEvents.ENTITY_WIND_CHARGE_WIND_BURST);
        world.spawnParticles(ParticleTypes.GUST_EMITTER_SMALL,player.getX(),player.getY(),player.getZ(),1,0,0,0,0.1);


    }


}
