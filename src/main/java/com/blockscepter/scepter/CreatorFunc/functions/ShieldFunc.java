package com.blockscepter.scepter.CreatorFunc.functions;

import com.blockscepter.entity.type.ShieldEntity;
import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

public class ShieldFunc extends CreatorFunc {
    public ShieldFunc(Identifier iconTexture) {
        super(iconTexture);
    }

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        if(!ShieldEntity.hasShield(player)){
            ShieldEntity.spawn(world,player,2,3600);
        } else {
            ShieldEntity.getShields(player).forEach(Entity::discard);
        }
    }

    @Override
    public void renderIcon(DrawContext context, int x, int y) {
        if(iconTexture == null) return;
        context.drawTexture(iconTexture,x,y,0,0,16,16,16,16);
    }
}
