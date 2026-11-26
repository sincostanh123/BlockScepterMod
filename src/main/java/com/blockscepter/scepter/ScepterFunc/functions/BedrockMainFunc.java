package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public class BedrockMainFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        int explosionTick = 15;

        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Util.playSound(player,ModSoundEvents.ITEM_BLOCKSCEPTER_HIT);
        Vec3d centerPos = player.getPos().add(player.getRotationVector().multiply(4));
        for(int i=-2;i<=2;i++){
            for(int j=-2;j<=2;j++){
                for(int k=-2;k<=2;k++){
                    double r=Math.sqrt(i*i+j*j+k*k);
                    if(r>2.3||r<1.7)continue;
                    AttackMarkerEntity attackMarker = AttackMarkerEntity.spawn(
                            world,centerPos.add(i,j,k),player.getRotationVector(),3,12,
                            player,AttackMarkerTypes.BEDROCK_ATTACKER
                    );
                }
            }
        }
        AttackMarkerEntity centerMarker = AttackMarkerEntity.spawn(
                player,4,3,12, AttackMarkerTypes.BEDROCK_BALL_ATTACK_CENTER
        );
        centerMarker.addCommandTag("center");

    }

    @Override
    public int getCd(){return 20;}

}
