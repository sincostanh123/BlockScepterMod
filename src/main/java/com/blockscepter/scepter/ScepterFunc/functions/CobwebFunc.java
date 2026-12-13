package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

//对应数据包 scepter_use/cobweb：在目标点附近实体身上生成两格高蜘蛛网
public class CobwebFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d center = Util.absVecFromRelativeVec(player.getPos(), player.getRotationVector(), new Vec3d(0,0,2.5));
        Box box = Util.Box(center,2.4,2.4,2.4);
        for(Entity entity:world.getOtherEntities(null,box, entity1 -> !(entity1 instanceof ItemEntity))){
            if(entity.squaredDistanceTo(center)>2.4*2.4)continue;
            BlockPos feetPos = Util.blockPosFromVec(entity.getPos());
            for(int j=0;j<=1;j++){
                BlockPos pos = feetPos.up(j);
                if(world.getBlockState(pos).getBlock().getHardness()!=0)continue;
                world.setBlockState(pos,Blocks.COBWEB.getDefaultState());
            }
        }
    }
}
