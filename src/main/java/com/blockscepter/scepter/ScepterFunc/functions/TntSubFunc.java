package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public class TntSubFunc extends ScepterFunc {
    public static final int cd = 5;

    public void execute(PlayerEntity player){
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d pos = player.getPos();
        AttackMarkerEntity.spawn(player,2,4,15, AttackMarkerTypes.TNT_ATTACKER);
    }

    @Override
    public int getCd() {
        return 2;
    }
}
