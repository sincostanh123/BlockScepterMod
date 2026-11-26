package com.blockscepter.entity.renderer;

import com.blockscepter.entity.ModModelLayers;
import com.blockscepter.entity.model.GiantSwordModel;
import com.blockscepter.entity.type.GiantSwordEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import com.blockscepter.Util;

public class GiantSwordRenderer extends EntityRenderer<GiantSwordEntity> {
    private static final Identifier TEXTURE = Util.idOf("textures/entity/giant_sword.png");
    private GiantSwordModel<GiantSwordEntity> model;

    public GiantSwordRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
        model = new GiantSwordModel<>(ctx.getPart(ModModelLayers.GiANT_SWORD));
    }

    @Override
    public void render(GiantSwordEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light){

        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(this.model.getLayer(this.getTexture(entity)));
        this.model.setAngles(entity,0,0,tickDelta, entity.getYaw(), entity.getPitch());
        this.model.render(matrices,vertexConsumer,light, OverlayTexture.DEFAULT_UV);
        super.render(entity,yaw,tickDelta,matrices,vertexConsumers,light);
    }

    @Override
    public Identifier getTexture(GiantSwordEntity entity) {
        return TEXTURE;
    }

}
