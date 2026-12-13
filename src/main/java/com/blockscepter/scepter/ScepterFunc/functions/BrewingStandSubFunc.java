package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BrewingStandSubFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if (player.getWorld().isClient) return;
        ServerWorld world = (ServerWorld) player.getWorld();
        ItemStack potionItem = new ItemStack(Items.SPLASH_POTION);
        List<StatusEffectInstance> customEffects = new ArrayList<>();
        customEffects.add(new StatusEffectInstance(StatusEffects.POISON,3600,1));
        customEffects.add(new StatusEffectInstance(StatusEffects.WEAKNESS,3600,1));
        customEffects.add(new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE,1,1));
        customEffects.add(new StatusEffectInstance(StatusEffects.SLOWNESS,3600,1));
        PotionContentsComponent component = new PotionContentsComponent(
                Optional.empty(),
                Optional.of(0xFFFFFF),
                customEffects
        );
        potionItem.set(DataComponentTypes.POTION_CONTENTS,component);
        PotionEntity potionEntity = EntityType.POTION.create(world);
        if (potionEntity != null) {
            potionEntity.setOwner(player);
            potionEntity.setItem(potionItem);
            Util.setPosAndV(potionEntity,player,1,1);
            potionEntity.setOwner(player);
        }
        world.spawnEntity(potionEntity);
    }
}
