package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.VertexFormatElement;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;
import java.util.Optional;

public class PickaxeFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        BlockPos staringBlock = Util.getStaringBlock(player,6);
        if(!world.getBlockState(staringBlock).isOf(Blocks.AIR)
            && !world.getBlockState(staringBlock).isIn(ModBlockTags.UNBREAKABLE_BLOCK)){
            //
            List<ItemStack> items = Block.getDroppedStacks(
                    world.getBlockState(staringBlock),
                    world,
                    staringBlock,
                    world.getBlockEntity(staringBlock),
                    player,
                    player.getOffHandStack()
            );
            for(ItemStack item : items){
                ItemScatterer.spawn(world,staringBlock.getX(),staringBlock.getY(),staringBlock.getZ(),item);
            }

            boolean isBroken = world.breakBlock(staringBlock,false);

        }

    }
}
