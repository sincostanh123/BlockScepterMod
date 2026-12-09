package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.WindChargeEntity;
import net.minecraft.server.world.ServerWorld;

public class WindChargeSubFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

        WindChargeEntity windCharge = new WindChargeEntity(player,world,0,0,0);
        Util.setPosAndV(windCharge, player, 1, 1.5);

        world.spawnEntity(windCharge);

    }
}
