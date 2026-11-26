package com.blockscepter.command;

import com.blockscepter.Util;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

import javax.swing.*;
import java.util.Collection;

public class CountCommand {

    public static void register(
            CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment)
    {
        dispatcher.register(
                CommandManager.literal("count")
                        .requires(source -> source.hasPermissionLevel(0))
                        .then(
                                CommandManager.argument("targets",EntityArgumentType.entities())
                                        .executes(context -> {
                                            Collection<? extends Entity> targets = EntityArgumentType.getEntities(context,"targets");
                                            int count = targets.size();
                                            context.getSource().sendMessage(Text.translatable("commands.count.success",count));
                                            return count;
                                        })
                        )
        );
    }

}
