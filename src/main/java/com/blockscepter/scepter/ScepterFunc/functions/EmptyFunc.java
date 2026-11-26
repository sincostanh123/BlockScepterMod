package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.item.ModItems;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class EmptyFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        BlockPos staringPos = Util.getStaringBlock(player,15);
        BlockState staringBlock = world.getBlockState(staringPos);
        if(staringBlock.isIn(ModBlockTags.SCEPTER_ENABLED_BLOCK)){
            if((staringBlock.isIn(ModBlockTags.UNBREAKABLE_BLOCK) && player.getMainHandStack().isOf(ModItems.CREATION_SCEPTER))
                || !staringBlock.isIn(ModBlockTags.UNBREAKABLE_BLOCK)
            ){
                world.setBlockState(staringPos, Blocks.AIR.getDefaultState());
                player.getInventory().setStack(PlayerInventory.OFF_HAND_SLOT,new ItemStack(staringBlock.getBlock().asItem()));
                Util.playSound(player, ModSoundEvents.ITEM_BLOCKSCEPTER_FILL);
            }
        }
    }
}
