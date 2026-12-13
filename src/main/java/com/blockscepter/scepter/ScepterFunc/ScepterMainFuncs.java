package com.blockscepter.scepter.ScepterFunc;

import com.blockscepter.BlockScepter;
import com.blockscepter.item.ModItems;
import com.blockscepter.scepter.ScepterFunc.functions.*;
import com.blockscepter.tags.ModItemTags;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;

import java.util.HashMap;
import java.util.Map;

public class ScepterMainFuncs {
    public static final Map<Item,ScepterFunc> SCEPTER_MAIN_FUNCS = new HashMap<>();

    public static void register(){
        registerFunc(null,new EmptyFunc());
        registerFunc(Items.REDSTONE_BLOCK,new RedStoneBlockFunc());
        registerFunc(Items.BREWING_STAND,new BrewingStandMainFunc());
        registerFunc(Items.TNT,new TntMainFunc());
        registerFunc(Items.NETHERITE_BLOCK,new NetheriteBlockFunc());
        registerFunc(Items.TOTEM_OF_UNDYING,new TotemOfUndyingFunc());
        registerFunc(Items.ENDER_PEARL,new EnderPearlMainFunc());
        registerFunc(Items.LIGHTNING_ROD,new LightningRodMainFunc());
        registerFunc(Items.CAMPFIRE,new CampfireMainFunc());
        registerFunc(ModItems.CREATION_CORE,new CreationCoreFunc());
        registerFunc(Items.BEDROCK,new BedrockMainFunc());
        registerFunc(Items.GOLDEN_CARROT,new GoldenCarrotFunc());
        registerFunc(Items.OBSIDIAN,new ObsidianFunc());
        registerFunc(Items.BEACON,new BeaconFunc());
        registerFunc(Items.ANVIL,new AnvilFunc());
        registerFunc(Items.BELL,new BellFunc());
        registerFunc(Items.CAULDRON,new CauldronFunc());
        registerFunc(Items.STONE,new StoneMainFunc());
        registerFunc(Items.EXPERIENCE_BOTTLE,new ExperienceBottleFunc());
        registerFunc(Items.FIREWORK_ROCKET,new FireworkRocketFunc());
        registerFunc(Items.WIND_CHARGE,new WindChargeMainFunc());
        registerFunc(Items.DIAMOND_BLOCK,new DiamondBlockFunc());
        registerFunc(Items.GOLD_BLOCK,new GoldBlockFunc());
        registerFunc(Items.EMERALD_BLOCK,new EmeraldBlockFunc());
        registerFunc(Items.ENCHANTED_GOLDEN_APPLE,new EnchantedGoldenAppleFunc());
        registerFunc(Items.LAPIS_BLOCK,new LapisBlockFunc());
        registerFunc(Items.NETHERRACK,new NetherrackFunc());
        registerFunc(Items.WITHER_SKELETON_SKULL,new WitherSkeletonSkullFunc());
        registerFunc(Items.PISTON,new PistonFunc());
        registerFunc(Items.COBWEB,new CobwebFunc());
        registerFunc(Items.POINTED_DRIPSTONE,new PointedDripstoneFunc());
        registerFunc(Items.OAK_LOG,new OakLogFunc());
        registerFunc(Items.JUNGLE_LOG,new JungleLogFunc());
        registerFunc(Items.ENCHANTING_TABLE,new EnchantingTableFunc());
        registerFunc(Items.JUKEBOX,new JukeboxFunc());
        registerFunc(Items.DISPENSER,new DispenserFunc());
        registerFunc(Items.NOTE_BLOCK,new NoteBlockFunc());


        BlockScepter.LOGGER.info("Scepter Main Funcs Registered.");
        BlockScepter.LOGGER.info(ScepterMainFuncs.getStringList());
    }


    public static ScepterFunc getFunc(ItemStack itemStack){
        Item item = itemStack.getItem();
        if(item == null || item == Items.AIR){
            return new EmptyFunc();
        }
        if(item.getDefaultStack().isIn(ItemTags.PICKAXES)){
            return new PickaxeFunc();
        }
        if(item.getDefaultStack().isIn(ModItemTags.MELEE_WEAPON)) {
            return new MeleeWeaponFunc();
        }
        if(HerobrineHeadFunc.isHerobrineHead(itemStack)){
            return new HerobrineHeadFunc();
        }
        //数据包中按物品标签路由的：冰 #blockscepter:ice / 雪 #blockscepter:snow / 护甲 #blockscepter:armor
        if(itemStack.isIn(ModItemTags.ICE)){
            return new IceMainFunc();
        }
        if(itemStack.isIn(ModItemTags.SNOW)){
            return new SnowBlockMainFunc();
        }
        if(itemStack.isIn(ItemTags.HEAD_ARMOR) || itemStack.isIn(ItemTags.CHEST_ARMOR)
                || itemStack.isIn(ItemTags.LEG_ARMOR) || itemStack.isIn(ItemTags.FOOT_ARMOR)){
            return new ArmorFunc();
        }
        return SCEPTER_MAIN_FUNCS.getOrDefault(item,new VoidFunc());
    }

    private static void registerFunc(Item item,ScepterFunc function){
        SCEPTER_MAIN_FUNCS.put(item,function);
    }

    public static String getStringList(){
        StringBuilder stringBuilder= new StringBuilder();
        stringBuilder.append("\n");
        for(Item item : SCEPTER_MAIN_FUNCS.keySet()){
            if(item == null){
                stringBuilder.append("\"").append("empty").append("\"").append(" : ")
                        .append("\"").append(SCEPTER_MAIN_FUNCS.get(null).toString()).append("\"")
                        .append("\n");
                continue;
            }
            stringBuilder.append("\"").append(item.toString()).append("\"").append(" : ")
                    .append("\"").append(SCEPTER_MAIN_FUNCS.get(item).toString()).append("\"")
                    .append("\n");
        }
        return stringBuilder.toString();

    }
}
