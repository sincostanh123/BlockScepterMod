package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

//对应数据包 scepter_use/snow_block：目标点附近实体被埋入 3x3x3 细雪并冰冻 50 秒
public class SnowBlockMainFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d center = Util.absVecFromRelativeVec(player.getPos(),player.getRotationVector(),new Vec3d(0,0,3));
        Box box = Util.Box(center,2.9,2.9,2.9);
        for(Entity entity:world.getOtherEntities(null,box, entity1 -> !(entity1 instanceof ItemEntity))){
            if(entity.squaredDistanceTo(center)>2.9*2.9)continue;
            BlockPos feetPos = Util.blockPosFromVec(entity.getPos());
            for(int i=-1;i<=1;i++){
                for(int j=-1;j<=1;j++){
                    for(int k=-1;k<=1;k++){
                        BlockPos pos = feetPos.add(i,j,k);
                        if(!world.getBlockState(pos).isIn(ModBlockTags.AIR))continue;
                        world.setBlockState(pos,Blocks.POWDER_SNOW.getDefaultState());
                    }
                }
            }
            if(entity instanceof LivingEntity livingEntity)livingEntity.setFrozenTicks(1000);
        }
    }
}
