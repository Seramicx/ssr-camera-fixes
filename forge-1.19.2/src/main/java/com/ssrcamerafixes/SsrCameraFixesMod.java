package com.ssrcamerafixes;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import com.mojang.logging.LogUtils;
import com.ssrcamerafixes.compat.EpicFightHelper;
import com.ssrcamerafixes.handler.AimingFaceCameraHandler;
import com.ssrcamerafixes.handler.ChargedCrossbowDecoupleHandler;
import com.ssrcamerafixes.handler.AttackFaceCameraHandler;
import com.ssrcamerafixes.handler.PhantomAscentFaceCameraHandler;
import com.ssrcamerafixes.handler.SprintRotateHandler;
import com.ssrcamerafixes.handler.WalkStopFaceCameraHandler;
import com.ssrcamerafixes.handler.WallClimbBodyLockHandler;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import com.ssrcamerafixes.command.ConfigCommands;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import com.ssrcamerafixes.compat.TaczHelper;
import com.ssrcamerafixes.handler.RestoreShoulderSurfingHandler;
import com.ssrcamerafixes.handler.UniversalAimHandler;

@Mod(SsrCameraFixesMod.MODID)
public class SsrCameraFixesMod {
    public static final String MODID = "ssrcamerafixes";
    private static final Logger LOGGER = LogUtils.getLogger();


    public SsrCameraFixesMod() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, SsrCameraFixesConfig.CLIENT_CONFIG, "ssrcamerafixes-client.toml");

        if (FMLEnvironment.dist == Dist.CLIENT) {
            MinecraftForge.EVENT_BUS.register(this);
            MinecraftForge.EVENT_BUS.register(WallClimbBodyLockHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(SprintRotateHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(WalkStopFaceCameraHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(AimingFaceCameraHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(AttackFaceCameraHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(UniversalAimHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(RestoreShoulderSurfingHandler.INSTANCE);
            if (TaczHelper.isLoaded()) TaczHelper.registerShootListener();
            MinecraftForge.EVENT_BUS.register(ChargedCrossbowDecoupleHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(PhantomAscentFaceCameraHandler.INSTANCE);
            MinecraftForge.EVENT_BUS.register(EpicFightHelper.INSTANCE);

            com.ssrcamerafixes.compat.BetterMountSteeringHelper.registerCameraSource();
        }

        LOGGER.info("Shoulder Surfing Reloaded: Camera Fixes & Additions (1.19.2) loaded.");
    }

    @SubscribeEvent
    public void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(ConfigCommands.INSTANCE.build());
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) ConfigCommands.INSTANCE.clientTick();
    }
}
