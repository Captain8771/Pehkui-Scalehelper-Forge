package dev.solstice.scalehelper;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.FloatArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import virtuoel.pehkui.api.ScaleData;
import virtuoel.pehkui.api.ScaleType;
import virtuoel.pehkui.api.ScaleTypes;

public class Events {

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("sh")
                        .executes(context -> {
                            ServerPlayer invoker = context.getSource().getPlayerOrException();
                            invoker.sendSystemMessage(Component.literal("ScaleHelper exists :3"));
                            return 1;
                        })
                        .then(Commands.literal("scale")
                                .executes(context -> {
                                    ServerPlayer invoker = context.getSource().getPlayerOrException();
                                    float scale = ScaleTypes.MODEL_HEIGHT.getScaleData(invoker).getScale();
                                    invoker.sendSystemMessage(Component.literal("Your current scale is " + scale));
                                    return Command.SINGLE_SUCCESS;
                                })
                                .then(
                                        Commands.argument("scale", FloatArgumentType.floatArg())
                                                .executes(context -> {
                                                    ServerPlayer invoker = context.getSource().getPlayerOrException();
                                                    float s = context.getArgument("scale", Float.class);
                                                    if (Config.min > s || Config.max < s) {
                                                        invoker.sendSystemMessage(Component.literal("Scale must be between " + Config.min + " and " + Config.max + " (inclusive)!"));
                                                        return 0;
                                                    }
                                                    for (ScaleType type : Scalehelper.MODEL_SCALE) {
                                                        ScaleData data = type.getScaleData(invoker);
                                                        data.setScale(s);
                                                        data.setPersistence(true);
                                                    }
                                                    for (ScaleType type : Scalehelper.HITBOX_SCALE) {
                                                        ScaleData data = type.getScaleData(invoker);
                                                        data.setScale(s);
                                                        data.setPersistence(true);
                                                    }
                                                    return Command.SINGLE_SUCCESS;
                                                })
                                )
                        )

                        .then(Commands.literal("hitboxscale")
                                .executes(context -> {
                                    ServerPlayer invoker = context.getSource().getPlayerOrException();
                                    float scale = ScaleTypes.HITBOX_HEIGHT.getScaleData(invoker).getScale();
                                    invoker.sendSystemMessage(Component.literal("Your current hitbox scale is " + scale));
                                    return Command.SINGLE_SUCCESS;
                                })
                                .then(
                                        Commands.argument("scale", FloatArgumentType.floatArg())
                                                .executes(context -> {
                                                    ServerPlayer invoker = context.getSource().getPlayerOrException();
                                                    float s = context.getArgument("scale", Float.class);
                                                    if (Config.min > s || Config.max < s) {
                                                        invoker.sendSystemMessage(Component.literal("Scale must be between " + Config.min + " and " + Config.max + " (inclusive)!"));
                                                        return 0;
                                                    }
                                                    for (ScaleType type : Scalehelper.MODEL_SCALE) {
                                                        ScaleData data = type.getScaleData(invoker);
                                                        data.setScale(1f);
                                                        data.setPersistence(true);
                                                    }
                                                    for (ScaleType type : Scalehelper.HITBOX_SCALE) {
                                                        ScaleData data = type.getScaleData(invoker);
                                                        data.setScale(s);
                                                        data.setPersistence(true);
                                                    }
                                                    return Command.SINGLE_SUCCESS;
                                                })
                                )
                        )
        );
    }
}
