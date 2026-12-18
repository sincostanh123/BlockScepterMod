package com.blockscepter.scepter.CreatorFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AttackMarkerEntity;
import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ThornyBushFunc extends CreatorFunc {
    public ThornyBushFunc(Identifier iconTexture) {
        super(iconTexture);
    }

    @Override
    public void execute(PlayerEntity player) {
        if(player.getWorld().isClient)return;
        ServerWorld world = (ServerWorld) player.getWorld();

    }

    @Override
    public void renderIcon(DrawContext context, int x, int y) {

    }
    public void setBall(Vec3d center, double r, BlockState block, World world){
        BlockPos centerPos = BlockPos.ofFloored(center);
        int intR = MathHelper.ceil(r);
        for(BlockPos pos : BlockPos.iterate(centerPos.add(-intR,-intR,-intR),centerPos.add(intR,intR,intR))){
            if(Util.isBlockTouchBall(pos,center,r)){
                world.setBlockState(pos,block);
            }
        }
    }
}
