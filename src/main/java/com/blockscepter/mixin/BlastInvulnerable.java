package com.blockscepter.mixin;

import com.blockscepter.scepter.ScepterFunc.functions.HerobrineHeadFunc;
import com.blockscepter.tags.ModItemTags;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerEntity.class)
public class BlastInvulnerable {

    @Inject(method="isInvulnerableTo",at=@At("HEAD"), cancellable = true)
    public void isInvulnerableTo(DamageSource damageSource, CallbackInfoReturnable<Boolean> cir){
        ServerPlayerEntity player = (ServerPlayerEntity)(Object)this;
        if(player.getMainHandStack().isIn(ModItemTags.SCEPTER) && damageSource.isIn(DamageTypeTags.IS_EXPLOSION)){
            if(HerobrineHeadFunc.isHerobrineHead(player.getOffHandStack())
                || player.getOffHandStack().isOf(Items.TNT)){
                cir.setReturnValue(true);
            }
        }
    }
}
