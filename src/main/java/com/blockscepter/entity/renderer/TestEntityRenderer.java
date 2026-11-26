package com.blockscepter.entity.renderer;

import com.blockscepter.BlockScepter;
import com.blockscepter.entity.ModModelLayers;
import com.blockscepter.entity.model.TestEntityModel;
import com.blockscepter.entity.type.TestEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class TestEntityRenderer extends EntityRenderer<TestEntity> {
    private static final Identifier TEXTURE = Identifier.of(BlockScepter.MOD_ID,"textures/entity/test_entity.png");
    private TestEntityModel model;
    public TestEntityRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        model = new TestEntityModel(ctx.getPart(ModModelLayers.TEST_ENTITY));
    }

    public void render(TestEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light){


        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(this.model.getLayer(this.getTexture(entity)));
        this.model.setAngles(entity,0,0,0, -entity.getYaw(), entity.getPitch());
        this.model.render(matrices,vertexConsumer,light, OverlayTexture.DEFAULT_UV);
        super.render(entity,yaw,tickDelta,matrices,vertexConsumers,light);
    }

    @Override
    public Identifier getTexture(TestEntity entity) {
        return TEXTURE;
    }
}
