package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

//对应数据包 scepter_drop/snow_block：向前发射一颗归属玩家的雪球
public class SnowBlockSubFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d eyePos = player.getEyePos();
        Vec3d rotation = player.getRotationVector();
        Vec3d pos = Util.absVecFromRelativeVec(eyePos,rotation,new Vec3d(0,0,2));
        SnowballEntity snowball = new SnowballEntity(world,pos.x,pos.y,pos.z);
        snowball.setOwner(player);
        Util.setPosAndV(snowball, player, 1,1.5);
        world.spawnEntity(snowball);
    }
}
