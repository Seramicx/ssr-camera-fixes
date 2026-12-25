package com.ssrcamerafixes.fabric1211;

import com.mojang.logging.LogUtils;
import com.ssrcamerafixes.SsrCameraFixesConfig;
import com.ssrcamerafixes.compat.WizardsHelper;
import com.ssrcamerafixes.fabric1211.handler.AimingFaceCameraHandler;
import com.ssrcamerafixes.fabric1211.handler.AttackFaceCameraHandler;
import com.ssrcamerafixes.fabric1211.handler.SprintRotateHandler;
import com.ssrcamerafixes.fabric1211.handler.WalkStopFaceCameraHandler;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import com.ssrcamerafixes.command.ConfigCommands;
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.client.ConfigScreenFactoryRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import com.ssrcamerafixes.compat.PerspectiveRestore;
import com.ssrcamerafixes.fabric1211.handler.UniversalAimHandler;
import com.ssrcamerafixes.fabric1211.mixin.AccessorKeyMappingClicks;

public class SsrCameraFixesFabricMod implements ClientModInitializer {

    public static final String MODID = "ssrcamerafixes";
    private static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitializeClient() {
        NeoForgeConfigRegistry.INSTANCE.register(
                MODID, ModConfig.Type.CLIENT,
                SsrCameraFixesConfig.CLIENT_CONFIG,
                "ssrcamerafixes-client.toml");
        ConfigScreenFactoryRegistry.INSTANCE.register(MODID, ConfigurationScreen::new);

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            PerspectiveRestore.INSTANCE.tickStart(client, k -> ((AccessorKeyMappingClicks) k).ssrcamerafixes$getClickCount() > 0);
            AttackFaceCameraHandler.INSTANCE.onClientTickStart(client);
            UniversalAimHandler.INSTANCE.onClientTickStart(client);
            AimingFaceCameraHandler.onClientTickStart(client);
            AimingFaceCameraHandler.onMountedTickStart(client);
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            PerspectiveRestore.INSTANCE.tickEnd(client);
            AttackFaceCameraHandler.INSTANCE.onClientTickEnd(client);
            SprintRotateHandler.INSTANCE.onClientTickEnd(client);
            WalkStopFaceCameraHandler.INSTANCE.onClientTickEnd(client);
            WizardsHelper.INSTANCE.tickLatch();
            ConfigCommands.INSTANCE.clientTick();
        });
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) ->
                dispatcher.register(ConfigCommands.INSTANCE.<FabricClientCommandSource>build()));

        com.ssrcamerafixes.compat.BetterMountSteeringHelper.registerCameraSource();

        LOGGER.info("Shoulder Surfing Reloaded: Camera Fixes & Additions (Fabric 1.21.1) loaded.");
    }
}
