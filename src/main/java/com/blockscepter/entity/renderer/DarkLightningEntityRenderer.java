package com.blockscepter.entity.renderer;

import com.blockscepter.entity.type.DarkLightningEntity;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class DarkLightningEntityRenderer extends EntityRenderer<DarkLightningEntity> {
    public DarkLightningEntityRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    @Override
    public Identifier getTexture(DarkLightningEntity entity) {
        return null;
    }
}
