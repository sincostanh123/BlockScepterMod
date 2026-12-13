package com.blockscepter.scepter.ScepterFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.scepter.ScepterFunc.ScepterFunc;
import com.blockscepter.sound.ModSoundEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

//对应数据包 scepter_use/jukebox：切换 BGM 播放（第一次播放，第二次停止）
public class JukeboxFunc extends ScepterFunc {
    private static final Set<UUID> ACTIVE_PLAYERS = new HashSet<>();

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        UUID uuid = player.getUuid();
        if(!ACTIVE_PLAYERS.contains(uuid)){
            ACTIVE_PLAYERS.add(uuid);
            world.playSound(null,player.getX(),player.getY(),player.getZ(),
                    ModSoundEvents.ITEM_BLOCKSCEPTER_BGM, SoundCategory.PLAYERS,1,1);
            Util.tell(player,"正在播放：Pigstep --ScottBuckley Remixed");
        }else {
            ACTIVE_PLAYERS.remove(uuid);
            if(player instanceof ServerPlayerEntity serverPlayer){
                //对应数据包 stopsound @s * item.blockscepter.bgm
                serverPlayer.networkHandler.sendPacket(new StopSoundS2CPacket(
                        ModSoundEvents.ITEM_BLOCKSCEPTER_BGM.getId(),null));
            }
            Util.tell(player,"停止播放");
        }
    }
}
