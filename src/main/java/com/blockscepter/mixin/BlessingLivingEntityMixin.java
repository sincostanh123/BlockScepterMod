package com.blockscepter.mixin;


import com.blockscepter.effect.ModStatusEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LivingEntity.class)
public class BlessingLivingEntityMixin {

    @Inject(method="baseTick", at=@At("HEAD"))
    public void baseTickMixin(CallbackInfo ci){
        LivingEntity entity = (LivingEntity) (Object) this;
        if(entity.hasStatusEffect(ModStatusEffects.BLESSING)){
            List<RegistryEntry<StatusEffect>> negativeEffects = entity.getStatusEffects()
                    .stream().map(StatusEffectInstance::getEffectType)
                    .filter(effect->effect.value().getCategory()==StatusEffectCategory.HARMFUL)
                    .toList();
            for(RegistryEntry<StatusEffect> effect : negativeEffects){
                entity.removeStatusEffect(effect);
            }
        }
    }

}
