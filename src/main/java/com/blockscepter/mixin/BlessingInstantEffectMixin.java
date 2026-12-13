package com.blockscepter.mixin;


import com.blockscepter.effect.ModStatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 目标类 net.minecraft.entity.effect.InstantHealthOrDamageStatusEffect 是包私有（非 public）类，
 * 无法用 @Mixin(X.class) 直接引用，只能用 @Mixin(targets="全限定名") 以字符串定位。
 *
 * 关键点：喷溅药水 / 滞留药水的瞬间伤害并不走 applyUpdateEffect，
 * 而是由 PotionEntity / AreaEffectCloudEntity / PotionItem 调用 applyInstantEffect 直接结算，
 * 因此只注入 applyUpdateEffect 不会生效，必须同时注入 applyInstantEffect。
 *
 * 同一类被 instant_damage(HARMFUL, damage=true) 与 instant_health(BENEFICIAL, damage=false) 复用，
 * 用 getCategory()==HARMFUL 区分，只免疫"瞬间伤害"，不误伤"瞬间治疗"。
 */
@Mixin(targets = "net.minecraft.entity.effect.InstantHealthOrDamageStatusEffect")
public class BlessingInstantEffectMixin {
    @Inject(method = "applyInstantEffect", at = @At("HEAD"), cancellable = true)
    public void blockscepter$applyInstantEffect(
            Entity source, Entity areaEffectCloud, LivingEntity target,
            int amplifier, double saturation, CallbackInfo ci) {
        StatusEffect self = (StatusEffect) (Object) this;
        if (self.getCategory() == StatusEffectCategory.HARMFUL
                && target.hasStatusEffect(ModStatusEffects.BLESSING)) {
            ci.cancel();
        }
    }

    /**
     * 兜底：当瞬间效果以状态效果实例形式被 tick 施加时（applyUpdateEffect 路径），
     * 同样在目标带有祝福时跳过伤害结算。
     */
    @Inject(method = "applyUpdateEffect", at = @At("HEAD"), cancellable = true)
    public void blockscepter$applyUpdateEffect(
            LivingEntity entity, int amplifier, CallbackInfoReturnable<Boolean> cir) {
        StatusEffect self = (StatusEffect) (Object) this;
        if (self.getCategory() == StatusEffectCategory.HARMFUL
                && entity.hasStatusEffect(ModStatusEffects.BLESSING)) {
            cir.setReturnValue(false);
        }
    }

}
