package com.blockscepter.sound;

import com.blockscepter.BlockScepter;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class ModSoundEvents {
    public static final SoundEvent ITEM_BLOCKSCEPTER_HIT = register("item.blockscepter.hit");
    public static final SoundEvent ITEM_BLOCKSCEPTER_FILL = register("item.blockscepter.fill");
    public static final SoundEvent ITEM_BLOCKSCEPTER_FIRE = register("item.blockscepter.fire");
    public static final SoundEvent ITEM_BLOCKSCEPTER_LASER = register("item.blockscepter.laser");
    public static final SoundEvent ITEM_BLOCKSCEPTER_BGM = register("item.blockscepter.bgm");


    private static SoundEvent register(String id) {
        Identifier ID = Identifier.of(BlockScepter.MOD_ID,id);
        return Registry.register(Registries.SOUND_EVENT, ID, SoundEvent.of(ID));
    }

    public static void registerSound(){
        BlockScepter.LOGGER.info("Mod Sound Events Registered.");
    }
}
