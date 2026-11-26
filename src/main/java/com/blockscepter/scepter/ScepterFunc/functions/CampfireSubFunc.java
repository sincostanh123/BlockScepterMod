package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.server.world.ServerWorld;

public class CampfireSubFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        FireballEntity fireball = EntityType.FIREBALL.create(world);
        if (fireball != null) {
            Util.setPosAndV(fireball,player,2,2);
            fireball.setOwner(player);
        }
        world.spawnEntity(fireball);
    }
}
