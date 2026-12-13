package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

//对应数据包 scepter_use/enchanting_table：附魔目标点附近（2.9 格）掉落的铁/钻/合金装备
public class EnchantingTableFunc extends ScepterFunc {
    private static final Map<Item, Map<RegistryKey<Enchantment>,Integer>> ITEM_ENCHANTMENTS = new HashMap<>();
    static {
        Map<RegistryKey<Enchantment>,Integer> sword = new LinkedHashMap<>();
        sword.put(Enchantments.SHARPNESS,5);
        sword.put(Enchantments.LOOTING,3);
        sword.put(Enchantments.FIRE_ASPECT,2);
        sword.put(Enchantments.SWEEPING_EDGE,3);
        sword.put(Enchantments.UNBREAKING,3);
        sword.put(Enchantments.MENDING,1);
        Map<RegistryKey<Enchantment>,Integer> pickaxe = new LinkedHashMap<>();
        pickaxe.put(Enchantments.FORTUNE,3);
        pickaxe.put(Enchantments.EFFICIENCY,5);
        pickaxe.put(Enchantments.UNBREAKING,3);
        pickaxe.put(Enchantments.MENDING,1);
        Map<RegistryKey<Enchantment>,Integer> axe = new LinkedHashMap<>();
        axe.put(Enchantments.SILK_TOUCH,1);
        axe.put(Enchantments.EFFICIENCY,5);
        axe.put(Enchantments.UNBREAKING,3);
        axe.put(Enchantments.MENDING,1);
        Map<RegistryKey<Enchantment>,Integer> helmet = new LinkedHashMap<>();
        helmet.put(Enchantments.PROTECTION,5);
        helmet.put(Enchantments.AQUA_AFFINITY,2);
        helmet.put(Enchantments.RESPIRATION,4);
        helmet.put(Enchantments.UNBREAKING,3);
        helmet.put(Enchantments.MENDING,1);
        Map<RegistryKey<Enchantment>,Integer> chestplate = new LinkedHashMap<>();
        chestplate.put(Enchantments.PROTECTION,5);
        chestplate.put(Enchantments.UNBREAKING,3);
        chestplate.put(Enchantments.MENDING,1);
        Map<RegistryKey<Enchantment>,Integer> leggings = new LinkedHashMap<>();
        leggings.put(Enchantments.PROTECTION,5);
        leggings.put(Enchantments.UNBREAKING,3);
        leggings.put(Enchantments.SWIFT_SNEAK,3);
        leggings.put(Enchantments.MENDING,1);
        Map<RegistryKey<Enchantment>,Integer> boots = new LinkedHashMap<>();
        boots.put(Enchantments.PROTECTION,5);
        boots.put(Enchantments.DEPTH_STRIDER,3);
        boots.put(Enchantments.SOUL_SPEED,3);
        boots.put(Enchantments.FEATHER_FALLING,4);
        boots.put(Enchantments.UNBREAKING,3);
        boots.put(Enchantments.MENDING,1);
        Map<RegistryKey<Enchantment>,Integer> bow = new LinkedHashMap<>();
        bow.put(Enchantments.POWER,5);
        bow.put(Enchantments.PUNCH,2);
        bow.put(Enchantments.FLAME,1);
        bow.put(Enchantments.MENDING,1);
        bow.put(Enchantments.UNBREAKING,3);
        Map<RegistryKey<Enchantment>,Integer> crossbow = new LinkedHashMap<>();
        crossbow.put(Enchantments.QUICK_CHARGE,3);
        crossbow.put(Enchantments.MULTISHOT,1);
        crossbow.put(Enchantments.PIERCING,3);

        for(Item[] tier:new Item[][]{
                {Items.IRON_SWORD,Items.IRON_PICKAXE,Items.IRON_AXE,Items.IRON_HELMET,Items.IRON_CHESTPLATE,Items.IRON_LEGGINGS,Items.IRON_BOOTS},
                {Items.DIAMOND_SWORD,Items.DIAMOND_PICKAXE,Items.DIAMOND_AXE,Items.DIAMOND_HELMET,Items.DIAMOND_CHESTPLATE,Items.DIAMOND_LEGGINGS,Items.DIAMOND_BOOTS},
                {Items.NETHERITE_SWORD,Items.NETHERITE_PICKAXE,Items.NETHERITE_AXE,Items.NETHERITE_HELMET,Items.NETHERITE_CHESTPLATE,Items.NETHERITE_LEGGINGS,Items.NETHERITE_BOOTS}
        }){
            ITEM_ENCHANTMENTS.put(tier[0],sword);
            ITEM_ENCHANTMENTS.put(tier[1],pickaxe);
            ITEM_ENCHANTMENTS.put(tier[2],axe);
            ITEM_ENCHANTMENTS.put(tier[3],helmet);
            ITEM_ENCHANTMENTS.put(tier[4],chestplate);
            ITEM_ENCHANTMENTS.put(tier[5],leggings);
            ITEM_ENCHANTMENTS.put(tier[6],boots);
        }
        ITEM_ENCHANTMENTS.put(Items.BOW,bow);
        ITEM_ENCHANTMENTS.put(Items.CROSSBOW,crossbow);
    }

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d center = Util.frontOfEyes(player,2);
        Box box = Util.Box(center,2.9,2.9,2.9);
        for(Entity entity:world.getOtherEntities(null,box, entity1 -> entity1 instanceof ItemEntity)){
            if(!(entity instanceof ItemEntity itemEntity))continue;
            ItemStack stack = itemEntity.getStack().copy();
            Map<RegistryKey<Enchantment>,Integer> enchantments = ITEM_ENCHANTMENTS.get(stack.getItem());
            if(enchantments == null)continue;
            for(Map.Entry<RegistryKey<Enchantment>,Integer> entry:enchantments.entrySet()){
                Util.enchantItemStack(stack,entry.getKey(),entry.getValue(),world);
            }
            itemEntity.setStack(stack);
            world.spawnParticles(net.minecraft.particle.ParticleTypes.ENCHANT,
                    entity.getX(),entity.getY(),entity.getZ(),20,0.3,0.3,0.3,0);
        }
        if(!player.getWorld().isClient){
            world.playSound(null,center.x,center.y,center.z, SoundEvents.BLOCK_ENCHANTMENT_TABLE_USE,
                    net.minecraft.sound.SoundCategory.PLAYERS,20,1);
        }
    }
}
