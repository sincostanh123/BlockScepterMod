package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.WeaponAttackerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;

//对应数据包 scepter_use/pointed_dripstone：在目标点附近实体头顶 4 格生成向下的钟乳石尖
public class PointedDripstoneFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
//        Vec3d center = Util.absVecFromRelativeVec(player.getPos(),player.getRotationVector(),new Vec3d(0,0,2.5));
//        Box box = Util.Box(center,2.4,2.4,2.4);
//        for(Entity entity:world.getOtherEntities(null,box, entity1 -> !(entity1 instanceof ItemEntity))){
//            if(entity.squaredDistanceTo(center)>2.4*2.4)continue;
//            BlockPos feetPos = Util.blockPosFromVec(entity.getPos());
//            //数据包用 barrier 临时垫高一格让悬空钟乳石可以生成，随后再移除
//            BlockPos ceilingPos = feetPos.up(5);
//            BlockPos dripstonePos = feetPos.up(4);
//            if(world.getBlockState(ceilingPos).isAir()){
//                world.setBlockState(ceilingPos,Blocks.BARRIER.getDefaultState());
//                if(world.getBlockState(dripstonePos).isAir()){
//                    world.setBlockState(dripstonePos,Blocks.POINTED_DRIPSTONE.getDefaultState()
//                            .with(PointedDripstoneBlock.THICKNESS, net.minecraft.block.enums.Thickness.TIP)
//                            .with(PointedDripstoneBlock.VERTICAL_DIRECTION, Direction.DOWN));
//                }
//                world.setBlockState(ceilingPos,Blocks.AIR.getDefaultState());
//            }
//        }
        AttackMarkerEntity.spawn(player,1,2,15, AttackMarkerTypes.POINTED_DRIPSTONE_BLOCK_ATTACKER);
    }
}
