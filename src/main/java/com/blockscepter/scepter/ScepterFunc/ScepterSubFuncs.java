package com.blockscepter.scepter.ScepterFunc;

import com.blockscepter.BlockScepter;
import com.blockscepter.client.ModKeyBindings;
import com.blockscepter.item.custom.ScepterItem;
import com.blockscepter.network.payloads.ScepterSubFuncExePayload;
import com.blockscepter.scepter.ScepterFunc.functions.*;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

import java.util.HashMap;
import java.util.Map;

public class ScepterSubFuncs {
    public static final Map<String,ScepterFunc> SCEPTER_SUB_FUNCS = new HashMap<>();

    public static void register(){
        registerFunc(Items.TNT,new TntSubFunc());
        registerFunc(Items.BREWING_STAND,new BrewingStandSubFunc());
        registerFunc(Items.LIGHTNING_ROD,new LightningRodSubFunc());
        registerFunc(Items.CAMPFIRE,new CampfireSubFunc());
        registerFunc(Items.ENDER_PEARL,new EnderPearlSubFunc());
        registerFunc(Items.BEDROCK,new BedrockSubFunc());
        registerFunc(Items.WIND_CHARGE,new WindChargeSubFunc());
        //对应数据包 scepter_drop/ice（#blockscepter:ice）
        registerFunc(Items.ICE,new IceSubFunc());
        registerFunc(Items.BLUE_ICE,new IceSubFunc());
        registerFunc(Items.PACKED_ICE,new IceSubFunc());
        //对应数据包 scepter_drop/snow_block（#blockscepter:snow）
        registerFunc(Items.SNOW_BLOCK,new SnowBlockSubFunc());
        registerFunc(Items.POWDER_SNOW_BUCKET,new SnowBlockSubFunc());
        registerFunc(Items.SNOW,new SnowBlockSubFunc());
        //对应数据包 scepter_drop/note_block

        BlockScepter.LOGGER.info("Scepter Sub Funcs Registered.");
        BlockScepter.LOGGER.info(ScepterSubFuncs.getStringList());
    }

    public static ScepterFunc getFunc(String id){
        return SCEPTER_SUB_FUNCS.getOrDefault(id,new VoidFunc());
    }

    private static void registerFunc(Item item,ScepterFunc function){
        SCEPTER_SUB_FUNCS.put(item.toString(),function);
    }

    public static String getStringList(){
        StringBuilder stringBuilder= new StringBuilder();
        stringBuilder.append("\n");
        for(String item : SCEPTER_SUB_FUNCS.keySet()){

            stringBuilder.append("\"").append(item).append("\"").append(" : ")
                    .append("\"").append(SCEPTER_SUB_FUNCS.get(item).toString()).append("\"")
                    .append("\n");
        }
        return stringBuilder.toString();

    }

    public static void clientKeyEvent(MinecraftClient client){
        ClientPlayerEntity player = client.player;
        if(player==null)return;
        //上传副功能网络包
        if(player.getMainHandStack().getItem() instanceof ScepterItem
                && !player.getOffHandStack().isEmpty()
                && !player.getItemCooldownManager().isCoolingDown(player.getMainHandStack().getItem())
                && ModKeyBindings.SCEPTER_SUB_FUNC_KEYBINDING.isPressed() ) {
            ClientPlayNetworking.send(new ScepterSubFuncExePayload(player.getOffHandStack().getItem()));
            ModKeyBindings.SCEPTER_SUB_FUNC_KEYBINDING.setPressed(false);
            player.swingHand(Hand.MAIN_HAND);
        }
        //冷却时屏蔽副手使用
        if(player.getMainHandStack().getItem() instanceof ScepterItem
                && player.getItemCooldownManager().isCoolingDown(player.getMainHandStack().getItem())
                && client.options.useKey.wasPressed()){
            client.options.useKey.setPressed(false);
        }
    }
}
