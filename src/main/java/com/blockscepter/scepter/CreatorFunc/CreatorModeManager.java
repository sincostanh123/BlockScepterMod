package com.blockscepter.scepter.CreatorFunc;


import com.blockscepter.BlockScepter;
import com.blockscepter.client.ModKeyBindings;
import com.blockscepter.item.ModItems;
import com.blockscepter.mixin.TestMixin;
import com.blockscepter.network.payloads.CreatorFuncExePayload;
import com.blockscepter.network.payloads.CreatorStateSyncPayload;
import com.blockscepter.scepter.CreatorFunc.auxiliary.FlightManager;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.*;

public class CreatorModeManager {
    private static final Map<UUID, Boolean> CREATOR_STATES = new HashMap<>();
    private static final Map<UUID, Integer> SELECTED_SLOTS = new HashMap<>();

    public static boolean isActive(UUID playerId) {
        return CREATOR_STATES.getOrDefault(playerId, false);
    }
    public static boolean isActive(PlayerEntity player){
        return isActive(player.getUuid());
    }

    public static void setActive(PlayerEntity player, boolean active) {
        CREATOR_STATES.put(player.getUuid(), active);
        if (active && !SELECTED_SLOTS.containsKey(player.getUuid())) {
            SELECTED_SLOTS.put(player.getUuid(), 0);
        }
        if(player.getWorld().isClient){
            ClientPlayNetworking.send(new CreatorStateSyncPayload(active));
        }
    }
    
    public static int getSelectedSlot(UUID playerId) {
        return SELECTED_SLOTS.getOrDefault(playerId, 0);
    }
    public static void setSelectedSlot(UUID playerId,int slot) { SELECTED_SLOTS.put(playerId,slot); }

    public static boolean toggle(PlayerEntity player) {
        boolean newState = !isActive(player.getUuid());
        setActive(player,newState);
        return newState;
    }

    public static void scrollInventory(double scrollAmount, CallbackInfo ci){
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && CreatorModeManager.isActive(client.player.getUuid())) {
            int i = CreatorModeManager.getSelectedSlot(client.player.getUuid()) - (int)scrollAmount;
            int j = (i<0?i+9:i%9);
            CreatorModeManager.setSelectedSlot(client.player.getUuid(),j);
            ci.cancel();
        }
    }


    public static void clientKeyEvent(MinecraftClient client){
        ClientPlayerEntity player = client.player;
        if (player == null) return;
        UUID playerId = player.getUuid();

        //非创世权杖自动关闭
        if(player.getMainHandStack().getItem()!= ModItems.CREATION_SCEPTER
            && isActive(playerId)){
            CreatorModeManager.setActive(player,false);
            return;
        }
        //变身
        if (ModKeyBindings.TRANSFORM_KEYBINDING.wasPressed()
                && player.getMainHandStack().isOf(ModItems.CREATION_SCEPTER)) {
            boolean newState = CreatorModeManager.toggle(player);
        }

        //数字键选择
        if(CreatorModeManager.isActive(playerId)) {
            for (int i = 0; i < 9; i++) {
                if (client.options.hotbarKeys[i].wasPressed()) {
                    CreatorModeManager.setSelectedSlot(playerId, i);
                    break;
                }
            }
        }
        int slot = CreatorModeManager.getSelectedSlot(playerId);
        //右键释放技能
        if (client.options.useKey.wasPressed() && CreatorModeManager.isActive(playerId)) {
            // 与一般物品使用一样的右手挥动动画；ClientPlayerEntity#swingHand
            // 会自动发送 HandSwingC2SPacket 同步给服务端再广播其他玩家
            player.swingHand(Hand.MAIN_HAND);
            // 使用Payload发送功能执行请求
            ClientPlayNetworking.send(new CreatorFuncExePayload(slot));
            client.options.useKey.setPressed(false);
        }


    }


    public static void renderHUD(DrawContext context, InGameHud hud, UUID playerId) {
        if (!isActive(playerId)) return;

        MinecraftClient client = MinecraftClient.getInstance();
        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        // 在快捷栏位置绘制功能选择器
        int baseX = (screenWidth - 198) / 2;
        int baseY = screenHeight - 22;

        // 绘制背景
        int x = (screenWidth - 198) / 2;
        int y = screenHeight - 22;

        // 绘制背景（使用原版快捷栏背景）
        context.drawTexture(Identifier.of(BlockScepter.MOD_ID,"textures/gui/creator_ui.png"), x, y, 0, 0,
                198, 22, 198, 22);

        // 绘制所有功能图标
        for (int i = 0; i < 9; i++) {
            int slotX = baseX + 3 + i * 22;
            CreatorFunc function = CreatorFuncs.getFunction(i);
            if (function != null) {
                function.renderIcon(context, slotX, baseY + 3);
            }
        }

        // 绘制选中框
        int selectedSlot = SELECTED_SLOTS.getOrDefault(playerId, 0);
        context.drawTexture(Identifier.of(BlockScepter.MOD_ID,"textures/gui/selected_box.png"),
                baseX + selectedSlot * 22 - 1, baseY -1,
                0, 0, 24, 24,24,24);
    }



}