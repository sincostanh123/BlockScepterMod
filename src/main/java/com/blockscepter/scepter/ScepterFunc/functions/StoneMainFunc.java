package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.CrashAction;
import com.blockscepter.entity.type.attack_marker.PassAction;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;

public class StoneMainFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;

    }

    @Override
    public int getCd(){return 10;}
}
