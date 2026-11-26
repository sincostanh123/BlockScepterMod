package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public class ObsidianFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d centerPos = player.getPos().add(player.getRotationVector().multiply(3));
        for(int i=-2;i<=2;i++){
            for(int j=-2;j<=2;j++){
                for(int k=-2;k<=2;k++){
                    double r=Math.sqrt(i*i+j*j+k*k);
                    if(r>2.3||r<1.7)continue;
                    //AttackMarkerEntity attackMarker = spawnObsidianAttackMarker(player,world,centerPos.add(i,j,k));
                    AttackMarkerEntity.spawn(world,centerPos.add(i,j,k),player.getRotationVector(),3,3,player, AttackMarkerTypes.OBSIDIAN_ATTACKER);
                }
            }
        }

        Util.playSound(player,ModSoundEvents.ITEM_BLOCKSCEPTER_HIT);
    }

    public int getCd(){return 20;}

//    public static AttackMarkerEntity spawnObsidianAttackMarker(PlayerEntity player,ServerWorld world,Vec3d pos){
//        AttackMarkerEntity attackMarker = AttackMarkerEntity.spawn(
//                world, pos, player.getRotationVector(),3, 3, player, Blocks.OBSIDIAN
//        );
//        attackMarker.setCrashDetector(attackMarker1 ->{
//            World world1 = attackMarker1.getWorld();
//            Vec3d nextPos = attackMarker1.getPos().add(attackMarker1.getRotationVector().normalize());
//            BlockPos nextBlockPos = new BlockPos(MathHelper.floor(nextPos.x),MathHelper.floor(nextPos.y),MathHelper.floor(nextPos.z));
//            BlockState nextBlock = world1.getBlockState(nextBlockPos);
//            BlockState block = world1.getBlockState(attackMarker1.getBlockPos());
//            return (nextBlock.isIn(ModBlockTags.UNBREAKABLE_BLOCK)
//                    ||block.isIn(ModBlockTags.UNBREAKABLE_BLOCK));
//        });
//        attackMarker.setCrashAction((user, attackMarker1, world1) ->{
//            if(!world1.getBlockState(attackMarker1.getBlockPos()).isIn(ModBlockTags.UNBREAKABLE_BLOCK)) {
//                world1.setBlockState(attackMarker1.getBlockPos(), Blocks.OBSIDIAN.getDefaultState());
//            }
//        });
//
//        attackMarker.setPassAction((user, attackMarker1, world1) -> {
//            for(Entity entity : Util.getNearEntitiesInCube(attackMarker1,2)){
//                if(entity.getUuid().equals(attackMarker1.getUserID()))continue;
//                entity.damage(world1.getDamageSources().outOfWorld(),40);
//            }
//            BlockPos lastBlockPos = Util.blockPosFromVec(attackMarker1.getPos().add(attackMarker1.getRotationVector().multiply(-1)));
//            world1.setBlockState(attackMarker1.getBlockPos(),Blocks.AIR.getDefaultState());
//            world1.setBlockState(lastBlockPos,Blocks.AIR.getDefaultState());
//        });
//        return attackMarker;
//    }


}
