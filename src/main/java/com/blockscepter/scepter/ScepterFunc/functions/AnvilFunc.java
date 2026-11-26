package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.entity.MarkerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;


public class AnvilFunc extends ScepterFunc {

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

        //Util.executeCommand(player,"playsound block.anvil.land");
        Util.playSound(player,SoundEvents.BLOCK_ANVIL_LAND);
        MarkerEntity marker = EntityType.MARKER.create(world);
        if(marker==null)return;
        marker.setPosition(player.getEyePos().add(player.getRotationVector().multiply(3)));
        world.spawnEntity(marker);

        for(Entity entity:Util.getNearEntitiesInCube(marker,2)){
            if(entity==player)continue;
            FallingBlockEntity anvil = FallingBlockEntity.spawnFromBlock(
                    world,entity.getBlockPos().up(3), Blocks.ANVIL.getDefaultState()
            );
            anvil.setHurtEntities(40,40);
        }
        marker.discard();
    }

    @Override
    public int getCd(){return 30;}
}
