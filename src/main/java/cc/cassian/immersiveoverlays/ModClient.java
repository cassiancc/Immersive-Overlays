package cc.cassian.immersiveoverlays;


import cc.cassian.asphodel.client.events.ClientEventDispatcher;
import cc.cassian.asphodel.client.fabric.ClientVersionedUtil;
import cc.cassian.immersiveoverlays.config.ModConfig;

import cc.cassian.immersiveoverlays.overlay.*;
import cc.cassian.asphodel.util.CommonUtils;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
//? neoforge {
/*import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
*///?} else forge {
/*import net.minecraftforge.client.event.RenderGuiOverlayEvent;
*///?}
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModClient {
    public static final String MOD_ID = "immersiveoverlays";
    public static final String MOD_NAME = "Immersive Overlays";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);
    public static final int CONFIG_VERSION = 5;
    public static boolean DEBUG = false;
    public static ClientEventDispatcher EVENTS = new ClientEventDispatcher(ModClient.MOD_ID);
    //? if >1.21.8 {
    /*public static final KeyMapping.Category CATEGORY = EVENTS.registerKeyMappingCategory(locate("keybinds")); // The category translation key used to categorize in the Controls screen
    *///?} else {
    public static final String CATEGORY = "key.category.immersiveoverlays.keybinds";
     //?}

    //~ if >26.2 'KEYSYM'->'KEYBOARD' {
    // A key mapping with keyboard as the default
    public static final KeyMapping overlayToggle = new KeyMapping(
            "key.immersiveoverlays.toggle", // The translation key of the name shown in the Controls screen
            InputConstants.Type.KEYSYM, // This key mapping is for Keyboards by default
            InputConstants.UNKNOWN.getValue(), // The default keycode
            CATEGORY
    );
    public static final KeyMapping overlaySettings = new KeyMapping(
            "key.immersiveoverlays.settings", // The translation key of the name shown in the Controls screen
            InputConstants.Type.KEYSYM, // This key mapping is for Keyboards by default
            InputConstants.UNKNOWN.getValue(), // The default keycode
            CATEGORY
    );
    //~}

    public static void init() {
        ModConfig.load();
        EVENTS.registerOverlay(ModClient.locate("biome"), BiomeOverlay::renderGameOverlayEvent);
        EVENTS.registerOverlay(ModClient.locate("clock"), ClockOverlay::renderGameOverlayEvent);
        EVENTS.registerOverlay(ModClient.locate("moon"), MoonOverlay::renderGameOverlayEvent);
        EVENTS.registerOverlay(ModClient.locate("compass"), CompassOverlay::renderGameOverlayEvent);
        EVENTS.registerOverlay(ModClient.locate("speed"), SpeedOverlay::renderGameOverlayEvent);
        EVENTS.registerOverlay(ModClient.locate("temperature"), TemperatureOverlay::renderGameOverlayEvent);
        EVENTS.registerOverlay(ModClient.locate("wind"), WindOverlay::renderGameOverlayEvent);
        EVENTS.registerKeyMapping(ModClient.overlayToggle);
        EVENTS.registerKeyMapping(ModClient.overlaySettings);
    }

    public static ResourceLocation locate(String path) {
        return CommonUtils.id(MOD_ID, path);
    }
}
