package com.blockscepter;

import com.blockscepter.client.ClientEvents;
import com.blockscepter.client.ModKeyBindings;
import com.blockscepter.entity.ModEntityRenderers;
import com.blockscepter.entity.ModModelLayers;
import com.blockscepter.network.handlers.ClientPayloadHandlers;
import net.fabricmc.api.ClientModInitializer;

public class BlockScepterClient implements ClientModInitializer {


    @Override
    public void onInitializeClient() {
        BlockScepter.LOGGER.info("Initializing Mod in Client.");
        ModKeyBindings.register();
        ClientEvents.register();
        ClientPayloadHandlers.register();
        ModModelLayers.registerAll();
        ModEntityRenderers.register();

        BlockScepter.LOGGER.info("BlockScepter Mod Initialized.");
    }
}
