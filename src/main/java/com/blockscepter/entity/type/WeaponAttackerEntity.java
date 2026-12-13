package com.blockscepter.entity.type;

import com.blockscepter.Util;
import com.blockscepter.entity.ModEntityTypes;
import com.blockscepter.entity.type.attack_marker.*;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class WeaponAttackerEntity extends AttackMarkerEntity{
    private static final TrackedData<ItemStack> ITEM_STACK =
            DataTracker.registerData(WeaponAttackerEntity.class, TrackedDataHandlerRegistry.ITEM_STACK);
    private static final String ITEM_NBT_KEY = "Item";

    public static final PassAction WEAPON_ON_PASSING_FUNC = ((user1, attackMarker, world) -> {
        WeaponAttackerEntity weaponMarker = (WeaponAttackerEntity) attackMarker;
        for(Entity entity : Util.getNearEntitiesInCube(attackMarker,0.5)){
            if(!(entity instanceof LivingEntity livingEntity)) continue;
            entity.damage(world.getDamageSources().create(DamageTypes.GENERIC,user1),
                    Util.calculateDamage(user1,weaponMarker.getItemStack(),livingEntity,false));
        }
    });


    public ItemStack getItemStack(){return this.dataTracker.get(ITEM_STACK);}
    public void setItemStack(ItemStack itemStack){this.dataTracker.set(ITEM_STACK,itemStack);}
    public void setItemStack(Item item){this.dataTracker.set(ITEM_STACK,item.getDefaultStack());}

    public static WeaponAttackerEntity spawn(
            ServerWorld world, PlayerEntity user, Vec3d pos,Vec3d rotationVec,int v,int remainingTick,
            ItemStack itemStack, AttackMarkerType attackerType
            ){
        WeaponAttackerEntity weaponMarker = ModEntityTypes.WEAPON_MARKER_ENTITY.create(world);
        if(weaponMarker!=null){
            weaponMarker.userID = user.getUuid();
            weaponMarker.setUser(user);
            weaponMarker.remainingTick = remainingTick;
            weaponMarker.setPos(pos.x,pos.y,pos.z);
            weaponMarker.setRotation((float) Util.getYawDeg(rotationVec), (float) Util.getPitchDeg(rotationVec));
            weaponMarker.v = v;
            weaponMarker.setBlockState(Blocks.AIR);
            weaponMarker.attackerType = attackerType;
            weaponMarker.setItemStack(itemStack);
        }
        world.spawnEntity(weaponMarker);
        return weaponMarker;
    }
    public static WeaponAttackerEntity spawn(
            ServerWorld world, PlayerEntity user, Vec3d pos,Vec3d rotationVec,int v,int remainingTick,ItemStack itemStack
            ){
        WeaponAttackerEntity weaponMarker = ModEntityTypes.WEAPON_MARKER_ENTITY.create(world);
        if(weaponMarker!=null){
            weaponMarker.userID = user.getUuid();
            weaponMarker.setUser(user);
            weaponMarker.remainingTick = remainingTick;
            weaponMarker.setPos(pos.x,pos.y,pos.z);
            weaponMarker.setRotation((float) Util.getYawDeg(rotationVec), (float) Util.getPitchDeg(rotationVec));
            weaponMarker.v = v;
            weaponMarker.setBlockState(Blocks.AIR);
            weaponMarker.attackerType = AttackMarkerTypes.WEAPON_MARKER;
            weaponMarker.setItemStack(itemStack);
        }
        world.spawnEntity(weaponMarker);
        return weaponMarker;
    }
    public static WeaponAttackerEntity spawn(
            ServerWorld world, PlayerEntity user, Vec3d pos,Vec3d rotationVec,int v,int remainingTick,Item item
    ){
        return spawn(world,user,pos,rotationVec,v,remainingTick,item.getDefaultStack());
    }

    public WeaponAttackerEntity(EntityType<?> entityType, World world) {
        super(entityType, world);
        this.setItemStack(Items.WOODEN_SWORD);
        this.attackerType = AttackMarkerTypes.WEAPON_MARKER;
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(ITEM_STACK,new ItemStack(Items.WOODEN_SWORD));
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        if (nbt.contains(ITEM_NBT_KEY, NbtElement.COMPOUND_TYPE)) {
            NbtCompound nbtCompound = nbt.getCompound(ITEM_NBT_KEY);
            this.setItemStack(ItemStack.fromNbt(this.getRegistryManager(), nbtCompound).orElse(ItemStack.EMPTY));
        } else {
            this.setItemStack(ItemStack.EMPTY);
        }

    }
    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        if (!this.getItemStack().isEmpty()) {
            nbt.put(ITEM_NBT_KEY, this.getItemStack().encode(this.getRegistryManager()));
        }
    }

}
