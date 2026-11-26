package com.blockscepter.scepter.CreatorFunc;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;

public abstract class CreatorFunc {

    protected final Identifier iconTexture;

    public CreatorFunc(Identifier iconTexture) {
        this.iconTexture = iconTexture;
    }

    public abstract void execute(PlayerEntity player);

    public abstract void renderIcon(DrawContext context,int x,int y);


}
