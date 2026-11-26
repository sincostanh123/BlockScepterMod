package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.item.ModItems;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public class CreationCoreFunc extends ScepterFunc {

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

        PlayerInventory inventory = player.getInventory();
        inventory.setStack(PlayerInventory.OFF_HAND_SLOT, ItemStack.EMPTY);
        inventory.setStack(inventory.selectedSlot,new ItemStack(ModItems.CREATION_SCEPTER));

        Vec3d eyePos = player.getEyePos();
        world.spawnParticles(ParticleTypes.ENCHANT,eyePos.x,eyePos.y, eyePos.z,100,0.8,0.8,0.8,0.1);
        world.spawnParticles(new DustParticleEffect(new Vector3f(0,0,0),2),eyePos.x,eyePos.y,eyePos.z,
                60,0.8,0.8,0.8,0.05);
        LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(world);
        if(lightning!=null) {
            lightning.setPosition(player.getPos().add(0,100,0));
            world.spawnEntity(lightning);
        }
        Util.playSound(player, SoundEvents.UI_TOAST_CHALLENGE_COMPLETE);
        Util.triggerAdvancement((ServerPlayerEntity) player,Util.idOf("get_creation_scepter"),"a");

    }
}
