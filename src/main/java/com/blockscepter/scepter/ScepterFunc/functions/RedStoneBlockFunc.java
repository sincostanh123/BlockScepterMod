package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public class RedStoneBlockFunc extends ScepterFunc {
    public static final int cd = 20;

    public void execute(PlayerEntity player){
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d pos = player.getPos();
        AttackMarkerEntity attackMarker = AttackMarkerEntity.spawn(
                world, player.getEyePos().add(player.getRotationVector()), player.getRotationVector(),4, 30,
                player, AttackMarkerTypes.REDSTONE_LASER
        );

//        attackMarker.setCrashDetector((attackMarker1 -> {
//            World world1 = attackMarker1.getWorld();
//            Vec3d nextPos = attackMarker1.getPos().add(attackMarker1.getRotationVector().normalize());
//            BlockPos nextBlockPos = new BlockPos(MathHelper.floor(nextPos.x),MathHelper.floor(nextPos.y),MathHelper.floor(nextPos.z));
//            BlockState nextBlock = world1.getBlockState(nextBlockPos);
//            BlockState block = world1.getBlockState(attackMarker1.getBlockPos());
//            return (nextBlock.isIn(ModBlockTags.UNBREAKABLE_BLOCK) || nextBlock.getBlock().getHardness()>2
//                    ||block.isIn(ModBlockTags.UNBREAKABLE_BLOCK) || block.getBlock().getHardness()>2 );
//        }));
//
//        attackMarker.setCrashAction((user, attackMarker1, world1)->{
//            attackMarker1.discard();
//        });
//        attackMarker.setPassAction((user, attackMarker1, world1)->{
//            ParticleEffect particle = new DustParticleEffect(new Vector3f(1,0,0),2);
//            world1.spawnParticles(
//                    particle,
//                    attackMarker1.getX(),attackMarker1.getY(),attackMarker1.getZ(),
//                    1,0,0,0,0
//            );
//            Box box = new Box(
//                    attackMarker1.getBlockPos().getX(),attackMarker1.getBlockPos().getY(),attackMarker1.getBlockPos().getZ(),
//                    attackMarker1.getBlockPos().getX()+1,
//                    attackMarker1.getBlockPos().getY()+1,
//                    attackMarker1.getBlockPos().getZ()+1);
//            for(Entity entity:world1.getOtherEntities(attackMarker1,box)){
//                if(entity.getUuid().equals(attackMarker1.getUserID()))continue;
//                entity.damage(world1.getDamageSources().indirectMagic(user,user),30);
//            }
//            world1.setBlockState(attackMarker1.getBlockPos(), Blocks.AIR.getDefaultState());
//
//        });
        Util.playSound(player, ModSoundEvents.ITEM_BLOCKSCEPTER_LASER);
        //Util.executeCommand(player,"playsound blockscepter:item.blockscepter.laser");
    }

    @Override
    public int getCd() {
        return 10;
    }
}
