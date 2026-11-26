package com.blockscepter.command;

import com.blockscepter.scepter.ScepterFunc.functions.TotemOfUndyingFunc;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

public class BlessCommand {
    public static final SimpleCommandExceptionType GET_FAILED_EXCEPTION =
            new SimpleCommandExceptionType(Text.translatable("commands.bless.get.failed"));

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher){

        dispatcher.register(
                CommandManager.literal("bless")
                        .requires(source ->source.hasPermissionLevel(2))
                        .then(
                                CommandManager.argument("target", EntityArgumentType.player())
                                        .then(
                                                CommandManager.literal("set")
                                                        .then(
                                                                CommandManager.argument("duration", LongArgumentType.longArg(0))
                                                                        .executes(context -> executeSet(
                                                                                context.getSource(),
                                                                                EntityArgumentType.getPlayer(context,"target"),
                                                                                LongArgumentType.getLong(context,"duration")
                                                                        ))
                                                        )
                                        )
                                        .then(
                                                CommandManager.literal("remove")
                                                        .executes(context ->
                                                                executeRemove(
                                                                    context.getSource(),
                                                                    EntityArgumentType.getPlayer(context,"target")
                                                                )
                                                        )
                                        )
                                        .then(
                                                CommandManager.literal("get")
                                                        .executes(context -> executeGet(
                                                                context.getSource(),
                                                                EntityArgumentType.getPlayer(context,"target")
                                                        ))
                                        )
                        )
        );

    }

    public static int executeSet(ServerCommandSource source, PlayerEntity player, Long duration){
        TotemOfUndyingFunc.BlessedPlayerManager.setPlayer(player,duration*20);
        source.sendFeedback(()->Text.translatable("commands.bless.set.success",player.getName(),duration),true);
        return 1;
    }

    public static int executeRemove(ServerCommandSource source, PlayerEntity player){
        TotemOfUndyingFunc.BlessedPlayerManager.removePlayer(player);
        source.sendFeedback(()->Text.translatable("commands.bless.remove.success",player.getName()),true);
        return 1;
    }

    public static int executeGet(ServerCommandSource source, PlayerEntity player) throws CommandSyntaxException {
        int result;
        long duration = TotemOfUndyingFunc.BlessedPlayerManager.getPlayer(player);
        if(duration>=0){
            source.sendFeedback(()->Text.translatable("commands.bless.get.success",player.getName(),duration*0.05),true);
            result=1;
        } else {
            result=0;
            throw GET_FAILED_EXCEPTION.create();
        }
        return result;
    }
}
