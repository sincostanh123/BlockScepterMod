package com.blockscepter.command;

import com.blockscepter.Util;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.Vec3ArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

import java.security.Permission;

public class DistanceCommand {
    public static void register(
            CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment)
    {
        dispatcher.register(
                CommandManager.literal("distance")
                        .requires(source->source.hasPermissionLevel(0))
                        .then(
                                CommandManager.argument("fromEntity", EntityArgumentType.entity())
                                        .then(
                                                CommandManager.argument("toEntity",EntityArgumentType.entity())
                                                        .executes(context -> {
                                                            Entity from = EntityArgumentType.getEntity(context,"fromEntity");
                                                            Entity to = EntityArgumentType.getEntity(context,"toEntity");
                                                            double distance = from.distanceTo(to);
                                                            context.getSource().sendMessage(Text.translatable("commands.distance.success",distance));
                                                            return 1;
                                                        })
                                        )
                                        .then(
                                                CommandManager.argument("toPos", Vec3ArgumentType.vec3())
                                                        .executes(context -> {
                                                            Entity from = EntityArgumentType.getEntity(context,"fromEntity");
                                                            Vec3d to = Vec3ArgumentType.getVec3(context,"toPos");
                                                            double distance = from.getPos().distanceTo(to);
                                                            context.getSource().sendMessage(Text.translatable("commands.distance.success",distance));
                                                            return 1;
                                                        })
                                        )
                        )
                        .then(
                                CommandManager.argument("fromPos", Vec3ArgumentType.vec3())
                                        .then(
                                                CommandManager.argument("toEntity",EntityArgumentType.entity())
                                                        .executes(context -> {
                                                            Vec3d from = Vec3ArgumentType.getVec3(context,"fromPos");
                                                            Entity to = EntityArgumentType.getEntity(context,"toEntity");
                                                            double distance = from.distanceTo(to.getPos());
                                                            context.getSource().sendMessage(Text.translatable("commands.distance.success",distance));
                                                            return 1;
                                                        })
                                        )
                                        .then(
                                                CommandManager.argument("toPos", Vec3ArgumentType.vec3())
                                                        .executes(context -> {
                                                            Vec3d from = Vec3ArgumentType.getVec3(context,"fromPos");
                                                            Vec3d to = Vec3ArgumentType.getVec3(context,"toPos");
                                                            double distance = from.distanceTo(to);
                                                            context.getSource().sendMessage(Text.translatable("commands.distance.success",distance));
                                                            return 1;
                                                        })
                                        )
                        )
        );
    }
}
