package com.blockscepter.item;
import com.blockscepter.BlockScepter;
import com.blockscepter.item.custom.ScepterItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static final Identifier CREATION_SCEPTER_ATTRIBUTE_MODIFIER_ID = Identifier.of(BlockScepter.MOD_ID,"creation_scepter");

    public static final Item BLOCKSCEPTER = registerItem("blockscepter",new ScepterItem(new Item.Settings().rarity(Rarity.RARE).maxCount(1).maxDamage(500)));
    public static final Item CREATION_SCEPTER = registerItem("creation_scepter", new ScepterItem(new Item.Settings().rarity(Rarity.EPIC).maxCount(1).fireproof()));
    public static final Item CREATION_CORE = registerItem("creation_core",new Item(new Item.Settings().rarity(Rarity.EPIC).maxCount(1)));
    public static final Item NETHERITE_SPEAR = registerItem(
            "netherite_spear",
            new SwordItem(
                    ToolMaterials.NETHERITE,
                    new Item.Settings()
                            .rarity(Rarity.UNCOMMON)
                            .maxCount(1)
                            .attributeModifiers( SwordItem.createAttributeModifiers(
                                    ToolMaterials.NETHERITE, 20, 2.0F
                            ))

            )
    );
    public static final Item SHIELD_MODEL = registerItem("shield_model",new Item(new Item.Settings()));

    private static Item registerItem(String id, Item item){
        return Registry.register(Registries.ITEM,Identifier.of(BlockScepter.MOD_ID,id),item);
    }

    //加入物品栏
    private static void addItemTOIG(FabricItemGroupEntries fabricItemGroupEntries){
        fabricItemGroupEntries.add(BLOCKSCEPTER);
        fabricItemGroupEntries.add(CREATION_SCEPTER);
        fabricItemGroupEntries.add(CREATION_CORE);
        fabricItemGroupEntries.add(NETHERITE_SPEAR);
    }

    //整合进原版物品栏
    public static void registerModItems(){
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addItemTOIG);
        BlockScepter.LOGGER.info("Mod Items Registered.");
    }




}
