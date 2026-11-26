package com.blockscepter.tags;

import com.blockscepter.BlockScepter;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModItemTags {
    public static final TagKey<Item> SNOW = of("snow");
    public static final TagKey<Item> ICE = of("ice");
    public static final TagKey<Item> MELEE_WEAPON = of("melee_weapon");
    public static final TagKey<Item> SCEPTER = of("scepter");


    private static TagKey<Item> of(String id) {
        return TagKey.of(RegistryKeys.ITEM, Identifier.of(BlockScepter.MOD_ID,id));
    }

    public static void registerModItemTags(){
        BlockScepter.LOGGER.info("Mod Item Tags Registered.");
    }
}
