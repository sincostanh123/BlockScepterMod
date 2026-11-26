package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.item.ModItems;
import com.blockscepter.item.custom.ScepterItem;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;

import java.util.List;

public class PlayerHeadFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {}

    public static void tick(ServerPlayerEntity player){
        if(player.getMainHandStack().getItem() instanceof ScepterItem
            && player.getOffHandStack().isOf(Items.PLAYER_HEAD)
            && !HerobrineHeadFunc.isHerobrineHead(player.getOffHandStack())){
            List<Entity> entities = Util.getNearEntitiesInCube(player,4,entity -> entity instanceof LightningEntity);
            if(entities!=null){
//                player.setStackInHand(Hand.OFF_HAND, );
                Util.executeCommand(player,"item replace entity @s weapon.offhand with player_head[profile=\"MHF_Herobrine\"]");
            }
        }
    }
}
