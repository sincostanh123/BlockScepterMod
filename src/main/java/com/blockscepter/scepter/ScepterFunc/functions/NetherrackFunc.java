package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

//对应数据包 scepter_use/netherrack：向注视点上方生成一团地狱岩球，垂直落下砸向目标区域
public class NetherrackFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        BlockPos staringPos = Util.getStaringBlock(player,10);
        Vec3d center = Util.vecFromBlockPos(staringPos).add(0.5,10.5,0.5);
        Vec3d down = new Vec3d(0,-2,0);
        int range = 2;
        for(int i=-range;i<=range;i++){
            for(int j=-range;j<=range;j++){
                for(int k=-range;k<=range;k++){
                    double r = Math.sqrt(i*i+j*j+k*k);
                    if(r>2.3||r<1.7)continue;
                    AttackMarkerEntity.spawn(
                            world,center.add(i,j,k),down,
                            2,9,player, AttackMarkerTypes.NETHERRACK_BALL_ATTACKER
                    );
                }
            }
        }
    }

    @Override
    public int getCd(){return 20;}
}
