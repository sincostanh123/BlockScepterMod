package com.blockscepter.scepter.CreatorFunc;
import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.entity.type.BlackHoleEntity;
import com.blockscepter.item.ModItems;
import com.blockscepter.scepter.CreatorFunc.auxiliary.AttributeFunc;
import com.blockscepter.scepter.CreatorFunc.auxiliary.FlightManager;
import com.blockscepter.scepter.CreatorFunc.functions.*;
import com.blockscepter.scepter.ScepterFunc.functions.TotemOfUndyingFunc;
import com.blockscepter.server.ServerScheduledEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public class CreatorFuncs {
    private static final List<CreatorFunc> FUNCTIONS = new ArrayList<>();
    public static final String EXIT_CREATOR_EVENT_NAME = "exit_creator_mode";

    public static void register() {
        // 注册9个功能
        registerFunction(0, new GiantSwordFunc(Util.idOf("textures/gui/func_icon/giant_sword.png")));
        registerFunction(1, new AreaAttackFunc(Util.idOf("textures/gui/func_icon/area_attack.png")));
        registerFunction(2, new ShieldFunc(Util.idOf("textures/gui/func_icon/shield.png")));
        registerFunction(3,new ThornyBushFunc(Util.USELESS_ID));
        registerFunction(4,new LightBeamFunc(Util.idOf("textures/gui/func_icon/shield.png")));
        registerFunction(5,new VoidFunction(null));
        registerFunction(6,new VoidFunction(null));
        registerFunction(7,new VoidFunction(null));
        registerFunction(8,new BlackHoleFunction(Util.idOf("textures/gui/func_icon/black_hole.png")));
        BlockScepter.LOGGER.info("Creation Scepter Functions Registered.");
    }

    private static void registerFunction(int slot, CreatorFunc function) {
        if (FUNCTIONS.size() <= slot) {
            FUNCTIONS.add(slot, function);
        } else {
            FUNCTIONS.set(slot, function);
        }
    }

    public static CreatorFunc getFunction(int slot) {
        if (slot >= 0 && slot < FUNCTIONS.size()) {
            return FUNCTIONS.get(slot);
        }
        return null;
    }


    public static void enterCreatorMode(ServerPlayerEntity player){
        ServerScheduledEvent.removeEventOfName(EXIT_CREATOR_EVENT_NAME);
        float health;
        if(player.getAttributes().hasModifierForAttribute(EntityAttributes.GENERIC_MAX_HEALTH,AttributeFunc.CREATOR_ATTRIBUTE_MODIFIER_ID)){
            health = player.getHealth()/3;
        } else {
            health = player.getHealth();
        }
        AttributeFunc.addAttributeModifiers(player);
        player.setHealth(3 * health);
        FlightManager.switchFlightAbility(player,true);
    }

    public static void exitCreatorMode(ServerPlayerEntity player){
        ServerScheduledEvent.register(600,EXIT_CREATOR_EVENT_NAME, player.getServerWorld(), world -> {
            EntityAttributeInstance attributeInstance = player.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
            if(attributeInstance!=null){
                if(attributeInstance.hasModifier(AttributeFunc.CREATOR_ATTRIBUTE_MODIFIER_ID)){
                    player.setHealth(player.getHealth() / 3);
                }
            }
            AttributeFunc.removeAttributeModifiers(player);
        });
        FlightManager.switchFlightAbility(player,false);
        FlightManager.switchFlightState(player,false);
    }
    public static void inCreatorMode(ServerPlayerEntity player){
        if(CreatorModeManager.isActive(player.getUuid())) {
            if(player.getWorld().getTime()%5==0){
                TotemOfUndyingFunc.BlessedPlayerManager.setPlayer(player,600);
                for(RegistryEntry<StatusEffect> effect : Util.POSITIVE_EFFECTS){
                    if(effect == StatusEffects.SLOW_FALLING)continue;
                    if(effect == StatusEffects.INSTANT_HEALTH)continue;
                    if(effect == StatusEffects.HEALTH_BOOST)continue;
                    if(effect == StatusEffects.ABSORPTION)continue;
                    player.addStatusEffect(new StatusEffectInstance(effect,600,1));
                }
            }
            if(!player.getAbilities().allowFlying){
                FlightManager.switchFlightAbility(player,true);
            }
            player.setFireTicks(-1);
            player.setFrozenTicks(-1);
        }
    }

    public static ActionResult attackingEntity(
            PlayerEntity player, World world, Hand hand, Entity entity, @Nullable EntityHitResult hitResult){
        if(!world.isClient
                && player.getMainHandStack().isOf(ModItems.CREATION_SCEPTER)
                && CreatorModeManager.isActive(player)
        ) {
            ServerWorld world1 = (ServerWorld) world;
            world1.spawnParticles(ParticleTypes.ENCHANT,entity.getX(),entity.getY(),entity.getZ(),40,0.5,0.5,0.5,0.7);
            DustParticleEffect dust = new DustParticleEffect(new Vector3f(0,0,0),1);
            if(entity instanceof BlackHoleEntity blackHole){
                // 黑洞本体是 invulnerable 的，damage 走不进；这里直接移除并记录半径供粒子参考
                float radius = blackHole.getRadius();
                blackHole.discard();
                world1.spawnParticles(dust,entity.getX(),entity.getY(),entity.getZ(),
                        40,radius / 2,radius / 2,radius / 2,0.7);
                // SUCCESS：事件已处理，取消原版攻击后续逻辑（伤害/击退/统计）
                return ActionResult.SUCCESS;
            }
            world1.spawnParticles(dust,entity.getX(),entity.getY(),entity.getZ(),40,0.5,0.5,0.5,0.7);
        }
        return ActionResult.PASS;
    }


}
