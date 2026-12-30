package com.aiplayer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v1.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.LiteralText;

public class AiPlayerMod implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, dedicated) ->
            dispatcher.register(CommandManager.literal("aiplayer")
                .executes(context -> {
                    context.getSource().sendFeedback(
                        new LiteralText("AI Survival Player 1.16.5 is ready"), false);
                    return 1;
                }))
        );
    }
}
