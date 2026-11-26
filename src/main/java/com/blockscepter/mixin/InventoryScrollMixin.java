package com.blockscepter.mixin;

import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import com.blockscepter.scepter.CreatorFunc.CreatorModeManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(PlayerInventory.class)
public class InventoryScrollMixin {
//    @Shadow @Final public PlayerEntity player;

    @Inject(method = "scrollInHotbar", at = @At("HEAD"),cancellable = true)
    public void scrollInHotbar(double scrollAmount, CallbackInfo ci) {
        CreatorModeManager.scrollInventory(scrollAmount,ci);
    }
}
