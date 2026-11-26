package com.blockscepter.entity.model;

import com.blockscepter.entity.type.GiantSwordEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;

public class GiantSwordModel<T extends GiantSwordEntity> extends SinglePartEntityModel<T> {

    private final ModelPart sword;

    public GiantSwordModel(ModelPart root) {
        this.sword = root.getChild("sword");
    }

    public static TexturedModelData getTexturedModelData(){
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();
        modelPartData.addChild("sword", ModelPartBuilder.create().uv(0, 32).cuboid(-8.0F, 32.0F, 32.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 32.0F, 48.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 48.0F, 32.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 48.0F, 48.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 48.0F, 64.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 64.0F, 64.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 64.0F, 48.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 64.0F, 80.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 80.0F, 80.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 80.0F, 64.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 80.0F, 96.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 96.0F, 96.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 96.0F, 80.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 96.0F, 112.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 112.0F, 112.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 112.0F, 96.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 16.0F, 32.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 16.0F, 16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 32.0F, -16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 32.0F, 16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 16.0F, 0.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, 0.0F, 16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 0.0F, 0.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, -16.0F, 0.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, -16.0F, -16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, -16.0F, -32.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, -32.0F, -32.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, -32.0F, -16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 0.0F, -16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 0.0F, 32.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, -16.0F, 48.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 32).cuboid(-8.0F, -16.0F, 32.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 48.0F, -16.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F))
                .uv(0, 0).cuboid(-8.0F, 32.0F, 0.0F, 16.0F, 16.0F, 16.0F, new Dilation(0.0F)),
                ModelTransform.of(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));
        return TexturedModelData.of(modelData, 64, 64);
    }



    @Override
    public ModelPart getPart() {
        return this.sword;
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float modelPitch = animationProgress * (headPitch - entity.prevPitch) + entity.prevPitch;
        float modelYaw = animationProgress * (headYaw - entity.prevYaw) + entity.prevYaw;
        this.sword.pitch = (modelPitch+45) * (float) (Math.PI / 180.0);
        this.sword.yaw = - modelYaw * (float) (Math.PI / 180.0);
    }
    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color){
        sword.render(matrices,vertices,light,overlay,color);
    }
}
