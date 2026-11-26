package com.blockscepter.entity.type.attack_marker;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

@FunctionalInterface
public interface CrashDetector {
    boolean test(AttackMarkerEntity attackMarker);

    CrashDetector EMPTY = (attackMarker -> false);
    CrashDetector CRASH_ON_BLOCK = crashOnBlockOf(0);

    static CrashDetector crashOnBlockOf(double hardness) {
        return (attackMarker -> {
            if (hardness < 0) return false;
            World world1 = attackMarker.getWorld();
            Vec3d nextPos = attackMarker.getPos().add(attackMarker.getRotationVector().normalize());
            BlockPos nextBlockPos = Util.blockPosFromVec(nextPos);
            BlockState nextBlock = world1.getBlockState(nextBlockPos);
            BlockState block = world1.getBlockState(attackMarker.getBlockPos());
            return (nextBlock.isIn(ModBlockTags.UNBREAKABLE_BLOCK) || nextBlock.getBlock().getHardness() > hardness
                    || block.isIn(ModBlockTags.UNBREAKABLE_BLOCK) || block.getBlock().getHardness() > hardness);
        });
    }

    static CrashDetector crashOnBlockOf(Block block) {
        return crashOnBlockOf(block.getHardness());
    }

    static CrashDetector crashOnBlockOf(BlockState blockState) {
        return crashOnBlockOf(blockState.getBlock());
    }

    CrashDetector CRASH_ON_ENTITY = (attackMarker -> !Util.getNearEntitiesInCube(attackMarker, 1, entity -> !entity.getUuid().equals(attackMarker.getUserID())).isEmpty());
}
