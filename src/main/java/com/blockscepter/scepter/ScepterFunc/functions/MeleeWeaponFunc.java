package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.entity.type.WeaponAttackerEntity;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class MeleeWeaponFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        WeaponAttackerEntity weaponMarker = WeaponAttackerEntity.spawn(
                world,player, player.getEyePos().add(player.getRotationVector().multiply(1)),
                player.getRotationVector(),2,20,player.getOffHandStack()
        );

    }

    @Override
    public int getCd(){return 0;}
}
