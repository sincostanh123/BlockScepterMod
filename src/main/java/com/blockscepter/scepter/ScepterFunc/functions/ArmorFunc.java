package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.effect.ModStatusEffects;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

//对应数据包 scepter_use/armor：8 分钟内护甲 +20、护甲韧性 +12，并用 Boss 栏显示剩余时间
public class ArmorFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        player.addStatusEffect(new StatusEffectInstance(ModStatusEffects.ARMOR, 9600, 1));
        Util.playSound(player, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE);
    }
}
