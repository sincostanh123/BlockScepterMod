package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;

//对应数据包 scepter_use/wither_skeleton_skull：并排发射三枚凋灵骷髅头颅弹
public class WitherSkeletonSkullFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Util.playSound(player, SoundEvents.ENTITY_WITHER_SHOOT);
        Vec3d eyePos = player.getEyePos();
        Vec3d rotation = player.getRotationVector();
        for(double right:new double[]{0,0.7,-0.7}){
            Vec3d pos = Util.absVecFromRelativeVec(eyePos,rotation,new Vec3d(right,0,1));
            WitherSkullEntity witherSkull =
                    new WitherSkullEntity(world,player,pos);
            witherSkull.setPosition(pos.x,pos.y,pos.z);
            witherSkull.setOwner(player);
            witherSkull.setVelocity(rotation.multiply(2));
            world.spawnEntity(witherSkull);
        }
    }
}
