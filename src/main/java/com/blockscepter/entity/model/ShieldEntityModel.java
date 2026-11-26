package com.blockscepter.entity.model;

import com.blockscepter.entity.type.ShieldEntity;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;

public class ShieldEntityModel<T extends ShieldEntity> extends SinglePartEntityModel<T> {
    @Override
    public ModelPart getPart() {
        return null;
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {

    }
}
