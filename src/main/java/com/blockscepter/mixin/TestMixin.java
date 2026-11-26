package com.blockscepter.mixin;


import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerEntity.class)
public class TestMixin {

    @Shadow
    private boolean ignoreFallDamageFromCurrentExplosion;

    public boolean ignoreDamage() {
        return ignoreFallDamageFromCurrentExplosion;
    }
}
