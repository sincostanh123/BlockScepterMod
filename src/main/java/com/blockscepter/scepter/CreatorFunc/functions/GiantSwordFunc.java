package com.blockscepter.scepter.CreatorFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.ModEntityTypes;
import com.blockscepter.entity.type.GiantSwordEntity;
import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public class GiantSwordFunc extends CreatorFunc {
    public GiantSwordFunc(Identifier iconTexture) {
        super(iconTexture);
    }

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();
        GiantSwordEntity giantSword = ModEntityTypes.GIANT_SWORD.create(world);
        if (giantSword != null) {
            giantSword.setPosition(Util.absVecFromRelativeVec(player.getEyePos(),player.getRotationVector(),new Vec3d(-0.5,3,5)));
            giantSword.setPresetRotation(player.getRotationVector().rotateY((float) Math.PI/180 * 15));
            giantSword.setUser(player);
            world.spawnEntity(giantSword);
        }
    }

    @Override
    public void renderIcon(DrawContext context, int x, int y){
        if(this.iconTexture == null) return;
        context.drawTexture(this.iconTexture,x,y,0,0,16,16,16,16);
    }
}
