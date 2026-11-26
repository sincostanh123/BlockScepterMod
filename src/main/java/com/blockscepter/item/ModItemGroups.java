package com.blockscepter.item;

import com.blockscepter.BlockScepter;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final RegistryKey<ItemGroup> BLOCKSCEPTER_GROUP = register("blockscepter_group");


    //注册新物品页面
    private static RegistryKey<ItemGroup> register(String id) {
        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(BlockScepter.MOD_ID,id));
    }

    //物品页面设置
    public static void registerModItemGroup() {
        Registry.register(Registries.ITEM_GROUP,BLOCKSCEPTER_GROUP,
                ItemGroup.create(ItemGroup.Row.TOP,7)
                        .displayName(Text.translatable("itemGroup.blockscepter_group"))
                        .icon(()->new ItemStack(ModItems.BLOCKSCEPTER))
                        .entries((displayContext, entries) -> {
                            entries.add(ModItems.BLOCKSCEPTER);
                            entries.add(ModItems.CREATION_SCEPTER);
                            entries.add(ModItems.CREATION_CORE);
                            entries.add(ModItems.NETHERITE_SPEAR);
                        }).build());
        BlockScepter.LOGGER.info("Mod Item Groups Registered.");
    }

}
