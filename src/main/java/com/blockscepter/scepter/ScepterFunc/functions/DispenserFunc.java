package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworkExplosionComponent;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import it.unimi.dsi.fastutil.ints.IntArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

//对应数据包 scepter_use/dispenser：交替模式，先三连发箭矢，再发射一枚烟花，循环切换
public class DispenserFunc extends ScepterFunc {

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        UUID uuid = player.getUuid();
        Vec3d eyePos = player.getEyePos();
        Vec3d rotation = player.getRotationVector();
        for(double right:new double[]{0,0.7,-0.7}){
            Vec3d pos = Util.absVecFromRelativeVec(eyePos,rotation,new Vec3d(right,0,1));
            ArrowEntity arrow = new ArrowEntity(EntityType.ARROW,world);
            arrow.setPosition(pos);
            arrow.setOwner(player);
            arrow.setGlowing(true);
            arrow.pickupType = PersistentProjectileEntity.PickupPermission.DISALLOWED;
            arrow.setVelocity(rotation.multiply(5));
            world.spawnEntity(arrow);
        }
    }
}
