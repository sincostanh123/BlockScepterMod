package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.server.world.ServerWorld;

public class EnderPearlSubFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        EnderPearlEntity enderPearl = EntityType.ENDER_PEARL.create(world);
        if (enderPearl != null) {
            Util.setPosAndV(enderPearl,player,2,2);
            enderPearl.setOwner(player);
        }
        world.spawnEntity(enderPearl);
    }

    @Override
    public int getCd(){return 5;}
}
