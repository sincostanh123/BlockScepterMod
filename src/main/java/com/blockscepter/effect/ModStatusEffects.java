package com.blockscepter.effect;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

public class ModStatusEffects {

    public static final RegistryEntry<StatusEffect> BLESSING = register("blessing", new ModStatusEffect(StatusEffectCategory.BENEFICIAL, 0xaaff00));
    public static final RegistryEntry<StatusEffect> ARMOR = register(
            "armor",
            new ModStatusEffect(StatusEffectCategory.BENEFICIAL, 0xCCCCCC)
                    .addAttributeModifier(EntityAttributes.GENERIC_ARMOR,Util.idOf("armor"),20, EntityAttributeModifier.Operation.ADD_VALUE)
                    .addAttributeModifier(EntityAttributes.GENERIC_ARMOR_TOUGHNESS,Util.idOf("armor_toughness"),12, EntityAttributeModifier.Operation.ADD_VALUE)
    );
    public static RegistryEntry<StatusEffect> register(String name, StatusEffect effect){
        return Registry.registerReference(Registries.STATUS_EFFECT, Util.idOf(name),effect);
    }

    public static void init(){
        BlockScepter.LOGGER.info("Mod Status Effects Registered.");
    }
}
