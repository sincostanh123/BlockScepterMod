package com.blockscepter.command;

import com.blockscepter.Util;
import com.blockscepter.entity.ModEntityTypes;
import com.blockscepter.entity.type.ShieldEntity;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

import java.util.Collection;
import java.util.List;

public class ShieldCommand {

    public static void register(
            CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment
    ) {
        dispatcher.register(
                CommandManager.literal("shield")
                        .then(
                                CommandManager.literal("add")
                                        .then(
                                                CommandManager.argument("targets", EntityArgumentType.entities())
                                                        .then(
                                                                CommandManager.argument("radius",FloatArgumentType.floatArg(0,20))
                                                                        .then(
                                                                                CommandManager.argument("lifeTime",IntegerArgumentType.integer(1))
                                                                                        .executes(context -> {
                                                                                            Collection<? extends Entity> targets = EntityArgumentType.getEntities(context,"targets");
                                                                                            float radius = FloatArgumentType.getFloat(context,"radius");
                                                                                            int tick = IntegerArgumentType.getInteger(context,"lifeTime");
                                                                                            int counter = 0;
                                                                                            for(Entity entity : targets){
                                                                                                if(entity.getType() == ModEntityTypes.SHIELD_ENTITY)continue;
                                                                                                ShieldEntity.spawn(context.getSource().getWorld(),entity,radius,tick);
                                                                                                counter++;
                                                                                            }
                                                                                            context.getSource().sendMessage(Text.translatable("commands.shield.add.success",counter,tick));
                                                                                            return counter;
                                                                                        })
                                                                        )
                                                        )
                                        )
                        )
                        .then(
                                CommandManager.literal("remove")
                                        .then(
                                                CommandManager.argument("targets", EntityArgumentType.entities())
                                                        .executes(context -> {
                                                            Collection<? extends Entity> targets = EntityArgumentType.getEntities(context,"targets");
                                                            int counter = 0;
                                                            for(Entity entity : targets){
                                                                if(entity.getType() == ModEntityTypes.SHIELD_ENTITY)continue;
                                                                List<Entity> shields = Util.getNearEntitiesInCube(entity,2,entity1 -> entity1 instanceof ShieldEntity shield && shield.getOwnerID().equals(entity.getUuid()));
                                                                if(!shields.isEmpty()){
                                                                    for(Entity entity1 : shields){
                                                                        entity1.discard();
                                                                    }
                                                                    counter++;
                                                                }
                                                            }
                                                            context.getSource().sendMessage(Text.translatable("commands.shield.remove.success",counter));
                                                            return counter;
                                                        })
                                        )
                        )

        );
    }

}
