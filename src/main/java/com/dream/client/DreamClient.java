package com.dream.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

@Mod(modid = DreamClient.MODID, name = DreamClient.NAME, version = DreamClient.VERSION, acceptedMinecraftVersions = "[1.8.9]")
public class DreamClient {
    public static final String MODID = "dreamclient";
    public static final String NAME = "Dream Advanced Client";
    public static final String VERSION = "1.0";

    public static final Logger LOGGER = LogManager.getLogger(MODID);
    private static final Minecraft MC = Minecraft.getMinecraft();
    private boolean guiOpen = false;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        LOGGER.info("Initializing Dream Advanced Client for 1.8.9 Forge...");
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Dream Advanced Client loaded successfully!");
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        if (Keyboard.isCreated() && Keyboard.isKeyDown(Keyboard.KEY_RSHIFT)) {
            if (!guiOpen) {
                guiOpen = true;
                if (MC.currentScreen == null) {
                    MC.displayGuiScreen(new ClientGui());
                }
            }
        } else {
            guiOpen = false;
        }
    }

    public static class ClientGui extends GuiScreen {
        @Override
        public void drawScreen(int mouseX, int mouseY, float partialTicks) {
            drawDefaultBackground();
            drawCenteredString(fontRendererObj, "Dream Advanced Client", width / 2, 20, 0xFFFFFFFF);
            drawCenteredString(fontRendererObj, "Right Shift: close menu", width / 2, 40, 0xFFAAAAAA);
            super.drawScreen(mouseX, mouseY, partialTicks);
        }

        @Override
        protected void keyTyped(char typedChar, int keyCode) {
            if (keyCode == Keyboard.KEY_RSHIFT || keyCode == Keyboard.KEY_ESCAPE) {
                MC.displayGuiScreen(null);
            }
        }

        @Override
        public boolean doesGuiPauseGame() {
            return false;
        }
    }
}
