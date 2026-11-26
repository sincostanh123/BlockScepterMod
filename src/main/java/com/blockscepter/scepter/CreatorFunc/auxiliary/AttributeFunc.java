package com.blockscepter.scepter.CreatorFunc.auxiliary;

import com.blockscepter.Util;
import com.blockscepter.scepter.CreatorFunc.CreatorFuncs;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

public class AttributeFunc {
    public static final Identifier CREATOR_ATTRIBUTE_MODIFIER_ID = Util.idOf("item.creation_scepter");
    public static final Map<RegistryEntry<EntityAttribute>, EntityAttributeModifier> CREATOR_ATTRIBUTE_MODIFIERS = new HashMap<>();
    static {
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.GENERIC_ATTACK_DAMAGE, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                50,
                EntityAttributeModifier.Operation.ADD_VALUE
        ));
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.GENERIC_ATTACK_SPEED, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                4,
                EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        ));
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.GENERIC_ATTACK_KNOCKBACK, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                2,
                EntityAttributeModifier.Operation.ADD_VALUE
        ));
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                2,
                EntityAttributeModifier.Operation.ADD_VALUE
        ));
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.GENERIC_ARMOR, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                20,
                EntityAttributeModifier.Operation.ADD_VALUE
        ));
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.GENERIC_MAX_HEALTH, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                2,
                EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        ));
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.GENERIC_MOVEMENT_SPEED, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                0.2,
                EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        ));
        CREATOR_ATTRIBUTE_MODIFIERS.put(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, new EntityAttributeModifier(
                CREATOR_ATTRIBUTE_MODIFIER_ID,
                0.5,
                EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        ));
    }
    public static void addAttributeModifiers(ServerPlayerEntity player){
        for(RegistryEntry<EntityAttribute> attribute : AttributeFunc.CREATOR_ATTRIBUTE_MODIFIERS.keySet()){
            EntityAttributeInstance attributeInstance = player.getAttributeInstance(attribute);
            if(attributeInstance==null)return;
            if(attributeInstance.hasModifier(AttributeFunc.CREATOR_ATTRIBUTE_MODIFIER_ID))return;
            attributeInstance.addTemporaryModifier(AttributeFunc.CREATOR_ATTRIBUTE_MODIFIERS.get(attribute));
        }
    }

    public static void removeAttributeModifiers(ServerPlayerEntity player){
        for(RegistryEntry<EntityAttribute> attribute : AttributeFunc.CREATOR_ATTRIBUTE_MODIFIERS.keySet()){
            EntityAttributeInstance attributeInstance = player.getAttributeInstance(attribute);
            if(attributeInstance==null)return;
            if(!attributeInstance.hasModifier(AttributeFunc.CREATOR_ATTRIBUTE_MODIFIER_ID))return;
            attributeInstance.removeModifier(AttributeFunc.CREATOR_ATTRIBUTE_MODIFIER_ID);
        }
    }

}
