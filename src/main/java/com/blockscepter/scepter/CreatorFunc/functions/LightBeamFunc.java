package com.blockscepter.scepter.CreatorFunc.functions;

import com.blockscepter.Util;
import com.blockscepter.entity.type.LightBeamEntity;
import com.blockscepter.scepter.CreatorFunc.CreatorFunc;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

/**
 * 定向光束功能。
 * 从玩家主手沿视线方向射出光束。
 */
public class LightBeamFunc extends CreatorFunc {

    /** 光束长度（方块） */
    private static final float BEAM_LENGTH = 30.0F;
    /** 光束半径 */
    private static final float BEAM_RADIUS = 1.5F;

    public LightBeamFunc(Identifier iconTexture) {
        super(iconTexture);
    }

    @Override
    public void execute(PlayerEntity player) {
        if (player.getWorld().isClient) return;
        ServerWorld world = (ServerWorld) player.getWorld();

        // 主手发射点：玩家视线前方略偏右，模拟手持权杖发射
        Vec3d spawnPos = Util.absVecFromRelativeVec(
                player.getEyePos(),
                player.getRotationVector(),
                new Vec3d(-0.3, -0.15, 0.8)
        );

        float yaw = player.getYaw();
        float pitch = player.getPitch();

        LightBeamEntity beam = LightBeamEntity.spawn(world, spawnPos, BEAM_RADIUS, yaw, pitch, BEAM_LENGTH, player);
    }

    @Override
    public void renderIcon(DrawContext context, int x, int y) {
        if (this.iconTexture == null) return;
        context.drawTexture(this.iconTexture, x, y, 0, 0, 16, 16, 16, 16);
    }
}
