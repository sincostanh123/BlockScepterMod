package com.blockscepter.entity.renderer;

import com.blockscepter.Util;
import com.blockscepter.entity.type.AreaAttacker;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class AreaAttackerRenderer extends EntityRenderer<AreaAttacker> {
    public AreaAttackerRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    public void render(AreaAttacker entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light){}

    @Override
    public Identifier getTexture(AreaAttacker entity) {
        return Util.USELESS_ID;
    }
}
