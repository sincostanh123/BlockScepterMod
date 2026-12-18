package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;

//对应数据包 scepter_use/piston：把准星对准的实体朝玩家方向击退 5 格
public class PistonFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        double range = player.getAttributeValue(EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE);
        //1.21.1 的 Entity.raycast 只检测方块（对准实体也返回 BlockHitResult），
        //要用含实体检测的 Util.raycastEntity 才能拿到准星对准的实体；过滤掉物品实体（同数据包 @e[type=!item]）
        Entity target = Util.getTargetEntity(player, range, 0, entity -> !(entity instanceof ItemEntity));
        if(target != null){
            target.addVelocity(player.getRotationVector().multiply(5));
        }
        Util.playSound(player, SoundEvents.BLOCK_PISTON_EXTEND);
    }
}
