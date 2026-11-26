package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class EnderPearlMainFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        BlockPos staringBlock = Util.getStaringBlock(player,40);
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d targetPos;
        Vec3d partilePos = player.getEyePos().add(player.getRotationVector().multiply(1));
        if(world.getBlockState(staringBlock).isIn(ModBlockTags.AIR)){
            Util.tell(player,"Out of Range!");
        }else {
            targetPos = Util.vecFromBlockPos(staringBlock.up()).add(0.5,0.1,0.5);
            player.teleport(world,targetPos.x,targetPos.y,targetPos.z, PositionFlag.VALUES,player.getYaw(),player.getPitch());
            Util.playSound(player, SoundEvents.ENTITY_PLAYER_TELEPORT);
            //Util.executeCommand(player,"particle portal ^ ^ ^1 0.8 0.8 0.8 0 80");
            world.spawnParticles(ParticleTypes.PORTAL,partilePos.x,partilePos.y,partilePos.z,
                    80,0.8,0.8,0.8,0);
            player.fallDistance = 0;
        }
    }

    @Override
    public int getCd(){return 10;}
}
