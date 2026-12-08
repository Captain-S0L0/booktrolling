package com.terriblefriends.booktrolling;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.text.Text;
import net.minecraft.util.Colors;

public class ClientCommands {

    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(
                    ClientCommandManager.literal("booktrolling")
                            .then(ClientCommandManager.literal("config")
                                    .then(ClientCommandManager.literal("branding")
                                            .then(ClientCommandManager.argument("value", StringArgumentType.string())
                                                    .executes((context) -> {
                                                        String value = StringArgumentType.getString(context, "value");
                                                        Config.get().branding = value;
                                                        Config.save();
                                                        context.getSource().sendFeedback(Text.literal("Set branding to " + value).withColor(Colors.GREEN));
                                                        return 0;
                                                    })))
                                    .then(ClientCommandManager.literal("reload")
                                            .executes((context) -> {
                                                Config.load();
                                                Config.save();
                                                context.getSource().sendFeedback(Text.literal("Successfully reloaded the config!").withColor(Colors.GREEN));

                                                return 0;
                                            })))

            );
        });
    }
}
