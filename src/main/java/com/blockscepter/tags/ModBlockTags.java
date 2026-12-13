package com.blockscepter.tags;

import com.blockscepter.BlockScepter;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModBlockTags {
    public static final TagKey<Block> SCEPTER_ENABLED_BLOCK = of("scepter_enabled_block");
    public static final TagKey<Block> UNBREAKABLE_BLOCK = of("unbreakable_block");
    public static final TagKey<Block> AIR = of("air");
    public static final TagKey<Block> EASY_BREAK = of("easy_break");
    public static final TagKey<Block> FLUID_BLOCK = of("fluid_block");


    private static TagKey<Block> of(String id) {
        return TagKey.of(RegistryKeys.BLOCK, Identifier.of(BlockScepter.MOD_ID,id));
    }

    public static void registerModBlockTags(){
        BlockScepter.LOGGER.info("Mod Block Tags Registered.");
    }
}
