package com.blockscepter.entity.renderer;

import com.blockscepter.entity.type.WeaponAttackerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public class WeaponMarkerRenderer extends EntityRenderer<WeaponAttackerEntity> {
    private final ItemRenderer itemRenderer;

    public WeaponMarkerRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        this.itemRenderer = ctx.getItemRenderer();
    }

    @Override
    public void render(WeaponAttackerEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light){
        matrices.push();
        ItemStack itemStack = entity.getItemStack();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-entity.getYaw()));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(entity.getPitch()+90));
        itemRenderer.renderItem(itemStack,ModelTransformationMode.THIRD_PERSON_RIGHT_HAND,light,
                OverlayTexture.DEFAULT_UV, matrices,vertexConsumers,entity.getWorld(),0);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(WeaponAttackerEntity entity) {
        return Identifier.of("textures/block/stone.png");
    }

}
