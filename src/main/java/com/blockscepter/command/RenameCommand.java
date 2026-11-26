package com.blockscepter.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

import java.util.Collection;

public class RenameCommand {
    public static void register(
            CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment
    ) {
        dispatcher.register(
                CommandManager.literal("rename")
                        .then(
                                CommandManager.argument("targets", EntityArgumentType.entities())
                                        .then(
                                                CommandManager.argument("name", StringArgumentType.string())
                                                        .executes(context -> {
                                                            Collection<? extends Entity> targets = EntityArgumentType.getEntities(context,"targets");
                                                            String name = StringArgumentType.getString(context,"name");
                                                            int counter = 0;
                                                            for(Entity entity : targets){
                                                                entity.setCustomName(Text.literal(name));
                                                                counter++;
                                                            }
                                                            context.getSource().sendMessage(Text.translatable("commands.rename.success",counter,name));
                                                            return counter;
                                                        })
                                                        .then(
                                                                CommandManager.argument("visible", BoolArgumentType.bool())
                                                                        .executes(context -> {
                                                                            Collection<? extends Entity> targets = EntityArgumentType.getEntities(context,"targets");
                                                                            String name = StringArgumentType.getString(context,"name");
                                                                            int counter = 0;
                                                                            for(Entity entity : targets){
                                                                                entity.setCustomName(Text.literal(name));
                                                                                entity.setCustomNameVisible(BoolArgumentType.getBool(context,"visible"));
                                                                                counter++;
                                                                            }
                                                                            context.getSource().sendMessage(Text.translatable("commands.rename.success",counter,name));
                                                                            return counter;
                                                                        })
                                                        )
                                        )
                        )
        );
    }
}
