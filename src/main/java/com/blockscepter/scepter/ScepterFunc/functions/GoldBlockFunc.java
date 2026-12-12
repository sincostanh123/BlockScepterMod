package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector3f;

public class GoldBlockFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

        Vec3d pos = player.getEyePos().add(player.getRotationVector().multiply(2));

        NetheriteBlockFunc.breakBall(world,pos,1.7,true);
        NetheriteBlockFunc.breakBall(world,player.getEyePos().add(player.getRotationVector().multiply(1)),1.7,true);
        world.createExplosion(player,pos.getX(),pos.getY(),pos.getZ(),3, World.ExplosionSourceType.MOB);

        ParticleEffect particle = new DustParticleEffect(new Vector3f(1f,1f,0f),3);
        world.spawnParticles(particle,pos.getX(),pos.getY(),pos.getZ(),40,2,1,2,0);
        Util.executeCommand(player,"stopsound @s * minecraft:entity.generic.explode");
        Util.playSound(player, ModSoundEvents.ITEM_BLOCKSCEPTER_HIT);
    }
}
