package com.blockscepter.entity.type.attack_marker;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.function.Predicate;

@FunctionalInterface
public interface CrashDetector {
    boolean test(AttackMarkerEntity attackMarker);

    default CrashDetector and(CrashDetector other) {
        return (attackMarker -> this.test(attackMarker) && other.test(attackMarker));
    }

    default CrashDetector or(CrashDetector other) {
        return (attackMarker -> this.test(attackMarker) || other.test(attackMarker));
    }

    default CrashDetector negate() {
        return (attackMarker -> !this.test(attackMarker));
    }

    CrashDetector EMPTY = (attackMarker -> false);
    CrashDetector CRASH_ON_BLOCK = crashOnBlockHarderThan(0);

    static CrashDetector crashOnBlockHarderThan(double hardness) {
        return (attackMarker -> {
            if (hardness < 0) return false;
            World world1 = attackMarker.getWorld();
            Vec3d nextPos = attackMarker.getPos().add(attackMarker.getRotationVector().normalize());
            BlockPos nextBlockPos = Util.blockPosFromVec(nextPos);
            BlockState nextBlock = world1.getBlockState(nextBlockPos);
            BlockState block = world1.getBlockState(attackMarker.getBlockPos());
            return harderThan(nextBlock, hardness) || harderThan(block, hardness);
        });
    }

    static CrashDetector crashOnBlockHarderThan(Block block) {
        return crashOnBlockHarderThan(block.getHardness());
    }

    static CrashDetector crashOnBlockHarderThan(BlockState blockState) {
        return crashOnBlockHarderThan(blockState.getBlock());
    }

    static CrashDetector crashOnBlockOf(Block block){
        return attackMarker -> {
            World world1 = attackMarker.getWorld();
            BlockPos nextBlockPos = Util.blockPosFromVec(attackMarker.getPos().add(attackMarker.getRotationVector().normalize()));
            BlockState nextBlock = world1.getBlockState(nextBlockPos);
            return nextBlock.getBlock() == block;
        };
    }
    static CrashDetector crashOnBlockOf(BlockState block){
        return attackMarker -> {
            World world1 = attackMarker.getWorld();
            BlockPos nextBlockPos = Util.blockPosFromVec(attackMarker.getPos().add(attackMarker.getRotationVector().normalize()));
            BlockState nextBlock = world1.getBlockState(nextBlockPos);
            return nextBlock.isOf(block.getBlock());
        };
    }
    static boolean harderThan(BlockState block, double hardness){
        return block.isIn(ModBlockTags.UNBREAKABLE_BLOCK)
                || block.getBlock().getHardness() > hardness && !block.isIn(ModBlockTags.FLUID_BLOCK);
    }

    CrashDetector CRASH_ON_ENTITY = (attackMarker -> !Util.getNearEntitiesInCube(attackMarker, 1, entity -> !entity.getUuid().equals(attackMarker.getUserID())).isEmpty());
    CrashDetector CRASH_ON_ANY = CRASH_ON_BLOCK.or(CRASH_ON_ENTITY);
}
