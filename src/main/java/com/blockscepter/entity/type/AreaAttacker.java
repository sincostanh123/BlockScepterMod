package com.blockscepter.entity.type;

import com.blockscepter.Util;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.*;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.*;

public class AreaAttacker extends Entity {
    private int age = 0;
    private int lifeTime = 80;
    private PlayerEntity user = null;
    private static final TrackedData<Float> MAX_RADIUS =
            DataTracker.registerData(AreaAttacker.class, TrackedDataHandlerRegistry.FLOAT);
    protected Random randomSeed = new Random(this.uuid.getMostSignificantBits()-this.uuid.getLeastSignificantBits());
    private static final int waitingTicks=80;
    public static final String AGE_NBT_KEY = "age";
    public static final String LIFE_TIME_NBT_KEY = "lifeTime";
    public static final String MAX_RADIUS_NBT_KEY = "maxRadius";

    public int getAge() {return age;}
    public void setAge(int age) {this.age = age;}

    public int getLifeTime() {return lifeTime;}
    public void setLifeTime(int lifeTime) {this.lifeTime = lifeTime;}

    public float getMaxRadius() {return this.dataTracker.get(MAX_RADIUS);}
    public void setMaxRadius(float radius) {this.dataTracker.set(MAX_RADIUS,radius);}

    public PlayerEntity getUser(){return this.user;}
    public void setUser(PlayerEntity player){this.user = player;}

    public AreaAttacker(EntityType<?> type, World world) {
        super(type, world);
        this.setMaxRadius(50F);
    }

    @Override
    public void tick(){
        if(this.getWorld().isClient)return;
        if(this.age%15==0 && this.age >= 15 && this.age<lifeTime){
            for(int i=0;i<10;i++){
                AttackEntities.spawnTnt((ServerWorld) this.getWorld(),this.user,randomPos());
            }
            for(int i=0;i<20;i++){
                AttackEntities.spawnTrident((ServerWorld) this.getWorld(),this.user,randomPos(),this.attackerCmdTag());
                AttackEntities.spawnPotion((ServerWorld) this.getWorld(),this.user,randomPos());
                AttackEntities.spawnWitherSkull((ServerWorld) this.getWorld(),this.user,randomPos(),false);
            }
            for(int i=0;i<30;i++){
                AttackEntities.spawnArrow((ServerWorld) this.getWorld(),this.user,randomPos(),this.attackerCmdTag());
            }
            for(int i=0;i<10;i++){
                AttackEntities.spawnWitherSkull((ServerWorld) this.getWorld(),this.user,randomPos(),true);
                AttackEntities.spawnAnvil((ServerWorld) this.getWorld(),this.user,randomPos());
                AttackEntities.spawnFireBall((ServerWorld) this.getWorld(),this.user,randomPos());
            }
            for(int i=0;i<3;i++){
                AttackEntities.spawnLightning((ServerWorld) this.getWorld(),this.user,randomPos());
            }

        }
        this.age++;
        if(age>=this.lifeTime+waitingTicks){
            Util.executeCommand(this.getServer(), String.format("kill @e[type=!player,tag=%s]", this.attackerCmdTag()));
            this.discard();
        }
    }


    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(MAX_RADIUS,50F);
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        this.setAge(nbt.getInt(AGE_NBT_KEY));
        this.setLifeTime(nbt.getInt(LIFE_TIME_NBT_KEY));
        this.setMaxRadius(nbt.getFloat(MAX_RADIUS_NBT_KEY));
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putInt(AGE_NBT_KEY,this.getAge());
        nbt.putInt(LIFE_TIME_NBT_KEY,this.getLifeTime());
        nbt.putFloat(MAX_RADIUS_NBT_KEY,this.getMaxRadius());
    }

    private Vec3d randomPos(){
        double radius = this.getMaxRadius();
        Random random1 = new Random();
        Random random2 = new Random();
        double r = random1.nextDouble(0,1) * radius;
        double angle = random2.nextDouble(0,1)*360;
        double h = random1.nextDouble(-5,5);
        return new Vec3d(this.getX()+r*Math.cos(angle),this.getY()+h,this.getZ()+r*Math.sin(angle));


    }

    public String attackerCmdTag(){
        return "blockscepter.creation_func.area_attack."+this.uuidString;
    }

    public static class AttackEntities{
        private static final ItemStack potionItem = new ItemStack(Items.SPLASH_POTION);
        static{
            List<StatusEffectInstance> customEffects = new ArrayList<>();
            for(RegistryEntry<StatusEffect> effect : Util.NEGATIVE_EFFECTS){
                if(effect == StatusEffects.LEVITATION){
                    //customEffects.add(new StatusEffectInstance(effect,80,1));
                    continue;
                }
                customEffects.add(new StatusEffectInstance(effect,3600,2));
            }
            PotionContentsComponent component = new PotionContentsComponent(
                    Optional.empty(),
                    Optional.of(0xFFFFFF),
                    customEffects
            );
            potionItem.set(DataComponentTypes.POTION_CONTENTS, component);
        }


        public static void spawnPotion(ServerWorld world,PlayerEntity user,Vec3d pos){
            PotionEntity potion = EntityType.POTION.create(world);
            if (potion != null) {
                potion.setItem(potionItem);
                potion.setPosition(pos);
                if(user!=null) potion.setOwner(user);
                potion.setVelocity(0,-2,0);
            }
            world.spawnEntity(potion);
        }
        public static void spawnTnt(ServerWorld world, PlayerEntity user, Vec3d pos){
            TntEntity tnt;
            if(user!=null) {
                tnt = new TntEntity(world, pos.x, pos.y, pos.z, user);
            }else {
                tnt = EntityType.TNT.create(world);
            }
            if (tnt != null) {
                tnt.setVelocity(0,-1,0);
                tnt.setFuse(45);
            }
            world.spawnEntity(tnt);
        }
        public static void spawnFireBall(ServerWorld world, PlayerEntity user, Vec3d pos){
            FireballEntity fireball;
            if(user!=null){
                fireball = new FireballEntity(world,user,new Vec3d(0,-2,0),4);
                fireball.setPosition(pos);
            }else {
                fireball = EntityType.FIREBALL.create(world);
                NbtCompound nbt = new NbtCompound();
                nbt.putByte("ExplosionPower", (byte) 4);
                if (fireball != null) {
                    fireball.readCustomDataFromNbt(nbt);
                    fireball.setPosition(pos);
                    fireball.setVelocity(0,-2,0);
                }
            }
            world.spawnEntity(fireball);
        }
        public static void spawnWitherSkull(ServerWorld world,PlayerEntity user,Vec3d pos,boolean isBlue){
            WitherSkullEntity skull = EntityType.WITHER_SKULL.create(world);
            if (skull != null) {
                skull.setPosition(pos);
                if(isBlue){
                    skull.setCharged(true);
                    skull.setVelocity(0,-15,0);
                }
                else {
                    skull.setVelocity(0,-5,0);
                }
                if(user!=null) skull.setOwner(user);
                world.spawnEntity(skull);
            }
        }
        public static void spawnLightning(ServerWorld world, PlayerEntity user, Vec3d pos){
            for(int i=0;i<50;i++){
                if(!world.getBlockState(Util.blockPosFromVec(pos).down(i)).isOf(Blocks.AIR)){
                    EntityType.LIGHTNING_BOLT.spawn(world, Util.blockPosFromVec(pos).down(i), SpawnReason.EVENT);
                    break;
                }
            }
        }
        public static void spawnAnvil(ServerWorld world, PlayerEntity user, Vec3d pos){
            BlockPos blockPos = Util.blockPosFromVec(pos);
            for(int i=-1;i<=1;i++){
                for(int j=-1;j<=1;j++){
                    FallingBlockEntity fallingBlock = FallingBlockEntity.spawnFromBlock(
                            world,blockPos.add(i,0,j), Blocks.DAMAGED_ANVIL.getDefaultState()
                    );
                    fallingBlock.setHurtEntities(40,40);
                    //fallingBlock.setVelocity(0,-2,0);
                    world.spawnEntity(fallingBlock);
                }
            }
        }
        public static void spawnArrow(ServerWorld world, PlayerEntity user, Vec3d pos, String cmdTag){
            ArrowEntity arrow = EntityType.ARROW.create(world);
            if(arrow!=null){
                arrow.setVelocity(0,-5,0);
                arrow.setPosition(pos);
                if(user!=null) arrow.setOwner(user);
                arrow.addCommandTag(cmdTag);
                arrow.setOnFire(true);
                arrow.pickupType = PersistentProjectileEntity.PickupPermission.DISALLOWED;
//                NbtCompound nbt = new NbtCompound();
//                nbt.putBoolean("pickup",false);
//                arrow.readNbt(nbt);
            }
            world.spawnEntity(arrow);
        }
        public static void spawnTrident(ServerWorld world, PlayerEntity user, Vec3d pos, String cmdTag){
            TridentEntity trident;
            if(user!=null) {
                trident = new TridentEntity(world,user,new ItemStack(Items.TRIDENT));
            }else {
                trident = new TridentEntity(world,pos.getX(),pos.y,pos.z,new ItemStack(Items.TRIDENT));
            }
            trident.setPosition(pos);
            trident.setVelocity(0, -4, 0);
            if (user != null) trident.setOwner(user);
            trident.addCommandTag(cmdTag);
            //trident.pickupType = PersistentProjectileEntity.PickupPermission.DISALLOWED;
            NbtCompound nbt = new NbtCompound();
            nbt.putBoolean("pickup",false);
            trident.readCustomDataFromNbt(nbt);
            world.spawnEntity(trident);
        }

    }
}
