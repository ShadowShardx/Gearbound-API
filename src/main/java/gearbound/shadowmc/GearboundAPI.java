 package gearbound.shadowmc;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;

import net.minecraft.commands.Commands;
import net.minecraft.data.info.CommandsReport;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.status.ServerStatus;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerEquipment;
import org.apache.logging.log4j.core.jmx.Server;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

import static net.minecraft.commands.Commands.executeCommandInContext;
import static net.minecraft.commands.Commands.literal;
import static net.minecraft.commands.arguments.EntityArgument.getPlayer;
import static net.minecraft.commands.arguments.EntityArgument.player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;


public class GearboundAPI implements ModInitializer {
	public static final String MOD_ID = "gearbound-api";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Gearbound API - an open source project by Shadow_Shards");
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("Published Apr 19th   ||    mc.gearboundsmp.org"),false);
                                context.getSource().sendSuccess(() -> Component.literal("Owner: LogicJo         ||    Running on Fabric 1.21.11"),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound.api")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("The Gearbound API is a mod created by Shadow_Shards only for the Gearbound SMP."),false);
                                context.getSource().sendSuccess(() -> Component.literal("All Rights served"),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound.net")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("Nothing here yet. This command will be added in a future update."),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound.version")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("The Server is currently running Minecraft version 1.21.11     |      Modloader: Fabric."),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("personal.playerdata")
                            .executes(context -> {

                                context.getSource().sendSuccess(() -> Component.literal("Nothing here yet. This command will be added in a future update."),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound.players")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("The Server is currently running Minecraft version 1.21.11     |      Modloader: Fabric."),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound.ping")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("Average Ping: 52ms"),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound.smp")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("Nothing here yet. This command will be added in a future update."),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("gearbound.console")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("No permission"),false);

                                return 1;
                            })

            );

        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {

            dispatcher.register(
                    literal("spamevent")
                            .executes(context -> {
                                context.getSource().sendSuccess(() -> Component.literal("This command is used by admins to kick players off the server when they are spamming chat. No Permission"),false);


                                return 1;
                            })

            );

        });
	}
}

