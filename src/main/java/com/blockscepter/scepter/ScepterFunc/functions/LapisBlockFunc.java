package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.Util;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.player.PlayerEntity;

//对应数据包 scepter_use/lapis_block：青金石激光，命中方块后范围魔法伤害并给出红色粒子
public class LapisBlockFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        Util.playSound(player, ModSoundEvents.ITEM_BLOCKSCEPTER_LASER);
        AttackMarkerEntity.spawn(player,1,4,30, AttackMarkerTypes.LAPIS_LASER);
    }

    @Override
    public int getCd(){return 12;}
}
