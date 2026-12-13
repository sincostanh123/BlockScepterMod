package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;

//对应数据包 scepter_use/ice：扇形发射 5 发冰冻效果弹（17 冰冻伤害 + 冰冻值）
public class IceMainFunc extends ScepterFunc {
    private static final Vec3d[] OFFSETS = {
            new Vec3d(0,0,2),
            new Vec3d(1,0,1),
            new Vec3d(0,1,1),
            new Vec3d(-1,0,1),
            new Vec3d(0,-1,1)
    };

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Util.playSound(player, SoundEvents.ENTITY_PLAYER_HURT_FREEZE);
        Vec3d eyePos = player.getEyePos();
        Vec3d rotation = player.getRotationVector();
        for(Vec3d offset:OFFSETS){
            Vec3d pos = Util.absVecFromRelativeVec(eyePos,rotation,offset);
            AttackMarkerEntity.spawn(world,pos,rotation,2,16,player, AttackMarkerTypes.ICE_EFFECT_ATTACKER);
        }
    }

    @Override
    public int getCd(){return 20;}
}
