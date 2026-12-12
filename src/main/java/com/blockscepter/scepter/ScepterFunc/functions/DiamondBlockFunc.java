package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector3f;

public class DiamondBlockFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

        Vec3d pos = player.getEyePos().add(player.getRotationVector().multiply(2));

        NetheriteBlockFunc.breakBall(world,pos,2,true);
        NetheriteBlockFunc.breakBall(world,player.getEyePos().add(player.getRotationVector().multiply(1)),2,true);
        NetheriteBlockFunc. breakBall(world,player.getEyePos().add(player.getRotationVector().multiply(3)),2,true);
        world.createExplosion(player,pos.getX(),pos.getY(),pos.getZ(),5, World.ExplosionSourceType.MOB);

        ParticleEffect particle = new DustParticleEffect(new Vector3f(0.5f,0.5f,1f),3);
        world.spawnParticles(particle,pos.getX(),pos.getY(),pos.getZ(),60,2,1,2,0);
        Util.executeCommand(player,"stopsound @s * minecraft:entity.generic.explode");
        Util.playSound(player, ModSoundEvents.ITEM_BLOCKSCEPTER_HIT);

    }

    @Override
    public int getCd(){return 20;}
}
