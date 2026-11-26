package com.blockscepter.command;

import com.blockscepter.BlockScepter;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

public class ModCommands {
    public static void register(){
        CommandRegistrationCallback.EVENT.register(CountCommand::register);
        CommandRegistrationCallback.EVENT.register(DistanceCommand::register);
        CommandRegistrationCallback.EVENT.register(ShieldCommand::register);
        CommandRegistrationCallback.EVENT.register(RenameCommand::register);

        BlockScepter.LOGGER.info("Mod Commands Registered.");
    }
}
