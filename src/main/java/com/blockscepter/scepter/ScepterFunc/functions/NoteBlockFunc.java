package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

//对应数据包 scepter_drop/note_block：音符粒子激光（7 魔法伤害）
public class NoteBlockFunc extends ScepterFunc {
    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        world.playSound(null,player.getX(),player.getY(),player.getZ(),
                SoundEvents.BLOCK_NOTE_BLOCK_BANJO, SoundCategory.PLAYERS,0.5f,1);
        AttackMarkerEntity.spawn(player,1,3,20, AttackMarkerTypes.NOTE_LASER);
    }

    @Override
    public int getCd(){return 10;}
}
