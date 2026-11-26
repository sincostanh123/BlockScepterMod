package com.blockscepter.scepter.CreatorFunc.functions;

import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import com.blockscepter.entity.ModEntityTypes;
import com.blockscepter.entity.type.BlackHoleEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class BlackHoleFunction extends CreatorFunc {

    public BlackHoleFunction(Identifier iconTexture) {
        super(iconTexture);
    }

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;

        World world = player.getWorld();
        BlackHoleEntity summonedBlackHole = ModEntityTypes.BLACK_HOLE.spawn((ServerWorld) world,player.getBlockPos(), SpawnReason.EVENT);
        if (summonedBlackHole != null) {
            summonedBlackHole.setRadius(2);
        }

    }

    @Override
    public void renderIcon(DrawContext context, int x, int y){
        if(iconTexture == null) return;
        context.drawTexture(iconTexture,x,y,0,0,16,16,16,16);
    }
}
