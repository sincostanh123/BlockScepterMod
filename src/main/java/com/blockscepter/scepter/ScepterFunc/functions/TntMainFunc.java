package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.api.TntPowerHolder;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class TntMainFunc extends ScepterFunc {

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        TntEntity tnt = new TntEntity(world,0,0,0,player);
        Util.setPosAndV(tnt, player, 2, 1.5);
        tnt.setFuse(40);
        ((TntPowerHolder) tnt).setPower(6);
        world.spawnEntity(tnt);
    }

    @Override
    public int getCd(){
        return 2;
    }
}
