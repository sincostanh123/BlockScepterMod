package com.blockscepter.entity.renderer;

import com.blockscepter.entity.type.AttackMarkerEntity;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class AttackMarkerRenderer extends EntityRenderer<AttackMarkerEntity> {
    private final BlockRenderManager blockRenderManager;

    public AttackMarkerRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        this.blockRenderManager = ctx.getBlockRenderManager();
    }

    @Override
    public void render(AttackMarkerEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light){

        if(entity.getBlockState()!=null){
            BlockState blockState = entity.getBlockState();
            if (blockState.getRenderType() == BlockRenderType.MODEL) {
                World world = entity.getWorld();
                if (blockState != world.getBlockState(entity.getBlockPos()) && blockState.getRenderType() != BlockRenderType.INVISIBLE) {
                    matrices.push();
                    BlockPos blockPos = entity.getBlockPos();
                    Vec3d offset = entity.getPos().subtract(entity.getBlockX(),entity.getBlockY(),entity.getBlockZ());
                    matrices.translate(-offset.x,-offset.y,-offset.z);
                    this.blockRenderManager
                            .getModelRenderer()
                            .render(
                                    world,
                                    this.blockRenderManager.getModel(blockState),
                                    blockState,
                                    blockPos,
                                    matrices,
                                    vertexConsumers.getBuffer(RenderLayers.getMovingBlockLayer(blockState)),
                                    false,
                                    Random.create(),
                                    blockState.getRenderingSeed(entity.getBlockPos()),
                                    OverlayTexture.DEFAULT_UV
                            );
                    matrices.pop();
                    super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
                }
            }
        }
    }

    @Override
    public Identifier getTexture(AttackMarkerEntity entity) {
        return Identifier.of("textures/block/stone.png");
    }
}
