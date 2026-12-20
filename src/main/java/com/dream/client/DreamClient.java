package com.dream.client;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = DreamClient.MODID, name = DreamClient.NAME, version = DreamClient.VERSION)
public class DreamClient {
    public static final String MODID = "dreamclient";
    public static final String NAME = "Dream Advanced Client";
    public static final String VERSION = "1.0";

    public static final Logger LOGGER = LogManager.getLogger(MODID);

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        LOGGER.info("Initializing Dream Advanced Client for 1.8.9 Forge...");
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        LOGGER.info("Dream Advanced Client loaded successfully!");
    }
}
