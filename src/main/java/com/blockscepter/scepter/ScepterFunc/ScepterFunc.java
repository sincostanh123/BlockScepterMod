package com.blockscepter.scepter.ScepterFunc;

import net.minecraft.entity.player.PlayerEntity;

public abstract class ScepterFunc {
    public static final int cd = 0;

    public abstract void execute(PlayerEntity player);

    public int getCd(){return 0;}

    public String toString(){
        String string = this.getClass().toString();
        String[] words = string.split("\\.");
        return words[words.length-1];
    }
}
