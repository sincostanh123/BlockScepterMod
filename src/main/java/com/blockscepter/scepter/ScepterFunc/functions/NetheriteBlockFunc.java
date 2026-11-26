package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.item.custom.ScepterItem;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import com.blockscepter.tags.ModBlockTags;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector3f;

import java.util.*;

public class NetheriteBlockFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        Vec3d pos = player.getEyePos().add(player.getRotationVector().multiply(3));
        BlockPos blockPos = Util.blockPosFromVec(pos);

        if(isHittingOn(player,pos)){
            player.addVelocity(new Vec3d(0,Math.max(1,1-player.getVelocity().y),0));
            player.velocityModified = true;
        }
//        NbtCompound nbt = new NbtCompound();
//        nbt.putInt("current_impulse_context_reset_grace_time",50);
//        player.readCustomDataFromNbt(nbt);

        breakBall(world,pos,3,true);
        breakBall(world,player.getEyePos().add(player.getRotationVector().multiply(2)),3,true);
        breakBall(world,player.getEyePos().add(player.getRotationVector().multiply(4)),3,true);
        world.createExplosion(player,pos.getX(),pos.getY(),pos.getZ(),7, World.ExplosionSourceType.MOB);

        ParticleEffect particle = new DustParticleEffect(new Vector3f(0,0,0),3);
        world.spawnParticles(particle,pos.getX(),pos.getY(),pos.getZ(),60,2,1,2,0);
        Util.executeCommand(player,"stopsound @s * minecraft:entity.generic.explode");
        Util.playSound(player, ModSoundEvents.ITEM_BLOCKSCEPTER_HIT);


    }

    @Override
    public int getCd(){return 40;}

    private static void breakBall(ServerWorld world,Vec3d center,double range,boolean isDrop){
        BlockPos blockPos = Util.blockPosFromVec(center);
        int intRange = MathHelper.ceil(range);

        for(int i=-intRange;i<=intRange;i++){
            for(int j=-intRange;j<=intRange;j++){
                for(int k=-intRange;k<=intRange;k++){
                    if(i*i+j*j+k*k>intRange*intRange) continue;
                    if(world.getBlockState(blockPos.add(i,j,k)).isIn(ModBlockTags.UNBREAKABLE_BLOCK))continue;
                    world.breakBlock(blockPos.add(i,j,k), isDrop);
                }
            }
        }
    }

    public static boolean isHittingOn(PlayerEntity player,Vec3d center){
        BlockPos centerPos = BlockPos.ofFloored(center);
        for(BlockPos blockPos : BlockPos.iterate(centerPos.add(-4,-4,-4),centerPos.add(4,4,4))){
            if(!player.getWorld().getBlockState(blockPos).isAir())return true;
        }
        return !Util.getNearEntitiesInBall(player, 4).isEmpty();
    }

    public static class AttributeFunc {
        public static final Identifier NETHERITE_ATTRIBUTE_MODIFIER_ID = Util.idOf("item.scepter.netherite_block");
        public static final Map<RegistryEntry<EntityAttribute>, EntityAttributeModifier> netherite_attribute_modifiers = new HashMap<>();
        static {
            netherite_attribute_modifiers.put(EntityAttributes.GENERIC_ATTACK_DAMAGE, new EntityAttributeModifier(
                    NETHERITE_ATTRIBUTE_MODIFIER_ID,
                    20,
                    EntityAttributeModifier.Operation.ADD_VALUE
            ));
            netherite_attribute_modifiers.put(EntityAttributes.GENERIC_ATTACK_SPEED, new EntityAttributeModifier(
                    NETHERITE_ATTRIBUTE_MODIFIER_ID,
                    -0.2,
                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            ));
            netherite_attribute_modifiers.put(EntityAttributes.GENERIC_ATTACK_KNOCKBACK, new EntityAttributeModifier(
                    NETHERITE_ATTRIBUTE_MODIFIER_ID,
                    4,
                    EntityAttributeModifier.Operation.ADD_VALUE
            ));
            netherite_attribute_modifiers.put(EntityAttributes.GENERIC_ARMOR, new EntityAttributeModifier(
                    NETHERITE_ATTRIBUTE_MODIFIER_ID,
                    10,
                    EntityAttributeModifier.Operation.ADD_VALUE
            ));
            netherite_attribute_modifiers.put(EntityAttributes.GENERIC_MOVEMENT_SPEED, new EntityAttributeModifier(
                    NETHERITE_ATTRIBUTE_MODIFIER_ID,
                    -0.2,
                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            ));
            netherite_attribute_modifiers.put(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, new EntityAttributeModifier(
                    NETHERITE_ATTRIBUTE_MODIFIER_ID,
                    0.5,
                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            ));
        }

        public static void updateTick(PlayerEntity player){
            for(RegistryEntry<EntityAttribute> attributeType
                    : NetheriteBlockFunc.AttributeFunc.netherite_attribute_modifiers.keySet()){
                EntityAttributeInstance attributeInstance = player.getAttributeInstance(attributeType);
                if(attributeInstance==null)continue;
                boolean holding = (player.getMainHandStack().getItem() instanceof ScepterItem
                        &&player.getOffHandStack().isOf(Items.NETHERITE_BLOCK));
                boolean hasModifier = attributeInstance.hasModifier(NETHERITE_ATTRIBUTE_MODIFIER_ID);
                if(holding && !hasModifier){
                    attributeInstance.addPersistentModifier(netherite_attribute_modifiers.get(attributeType));
                }
                if(!holding && hasModifier){
                    attributeInstance.removeModifier(NETHERITE_ATTRIBUTE_MODIFIER_ID);
                }
            }
        }


    }
}
