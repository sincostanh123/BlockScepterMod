package com.blockscepter;

import com.blockscepter.command.ModCommands;
import com.blockscepter.effect.ModStatusEffects;
import com.blockscepter.entity.type.attack_marker.AttackMarkerTypes;
import com.blockscepter.scepter.CreatorFunc.CreatorFuncs;
import com.blockscepter.entity.ModEntityTypes;
import com.blockscepter.item.ModItemGroups;
import com.blockscepter.item.ModItems;
import com.blockscepter.network.handlers.ServerPayloadHandlers;
import com.blockscepter.network.PayloadRegistry;
import com.blockscepter.scepter.ScepterFunc.ScepterMainFuncs;
import com.blockscepter.scepter.ScepterFunc.ScepterSubFuncs;
import com.blockscepter.server.ServerEvents;
import com.blockscepter.sound.ModSoundEvents;
import com.blockscepter.tags.ModBlockTags;
import com.blockscepter.tags.ModItemTags;
import net.fabricmc.api.ModInitializer;

import net.minecraft.block.Block;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.Registries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

public class BlockScepter implements ModInitializer {
	public static final String MOD_ID = "blockscepter";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);



	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Initializing BlockScepter Mod.");
		Util.registerConstants();
		ModItems.registerModItems();
		ModItemGroups.registerModItemGroup();
		ModItemTags.registerModItemTags();
		ModBlockTags.registerModBlockTags();
		ModSoundEvents.registerSound();
		ModEntityTypes.registerModEntityTypes();
		ModEntityTypes.registerModEntityAttributes();
		ModStatusEffects.init();
		AttackMarkerTypes.registerAttackerTypes();
		ScepterMainFuncs.register();
		ScepterSubFuncs.register();
		CreatorFuncs.register();
		ModCommands.register();
		PayloadRegistry.register();
		ServerPayloadHandlers.register();
		ServerEvents.register();

	}


}