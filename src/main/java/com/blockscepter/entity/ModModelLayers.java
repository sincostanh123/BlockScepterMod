package com.blockscepter.entity;

import com.blockscepter.BlockScepter;
import com.blockscepter.Util;
import com.blockscepter.entity.model.BlackHoleModel;
import com.blockscepter.entity.model.GiantSwordModel;
import com.blockscepter.entity.model.TestEntityModel;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayers {
//    public static final EntityModelLayer BLACK_HOLE = register("black_hole", BlackHoleModel::getTexturedModelData);
    public static final EntityModelLayer GiANT_SWORD = register("giant_sword", GiantSwordModel::getTexturedModelData);
    public static final EntityModelLayer TEST_ENTITY = register("block", TestEntityModel::getTexturedModelData);

    public static EntityModelLayer register(String name, EntityModelLayerRegistry.TexturedModelDataProvider provider){
        EntityModelLayer modelLayer = new EntityModelLayer(Util.idOf(name),"main");
        EntityModelLayerRegistry.registerModelLayer(modelLayer, provider);
        return modelLayer;
    }

    public static void registerAll(){
        BlockScepter.LOGGER.info("Mod Entity Model Layers Registered.");
    }

}
