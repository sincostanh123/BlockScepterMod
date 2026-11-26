package com.blockscepter.entity.model;

import com.blockscepter.entity.type.TestEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;

public class TestEntityModel extends EntityModel<TestEntity> {
    private final ModelPart block;
    public TestEntityModel(ModelPart root) {
        this.block = root.getChild("block");
    }
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("block", ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-8.0F, 0F, -8.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F));
        return TexturedModelData.of(modelData, 64, 32);
    }
    @Override
    public void setAngles(TestEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float headYaw, float headPitch) {
        this.block.pitch = (headPitch) * (float) (Math.PI / 180.0);
        this.block.yaw = headYaw * (float) (Math.PI / 180.0);
    }
    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color){
        block.render(matrices,vertices,light,overlay,color);
    }
}
