package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.TemperatureOverlay;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

import static cc.cassian.immersiveoverlays.overlay.TemperatureOverlay.TemperaturePair.*;
//? if neoforge || forge {
/*import com.momosoftworks.coldsweat.client.gui.Overlays;
import com.momosoftworks.coldsweat.config.ConfigSettings;
import com.momosoftworks.coldsweat.config.spec.ClientSettingsConfig;
*///?}

public class ColdSweatCompat {

    @SuppressWarnings("unused")
    // Used on Forge when Cold Sweat is present.
    public static TemperatureOverlay.TemperaturePair getTemperaturePair(LocalPlayer player) {
        long temperature = Math.round(getAmbientTemperature(player));
        double comparableTemperature;
        TemperatureOverlay.TemperaturePair sprite;
        int colour;
        if (isCelsius()) {
            comparableTemperature = (temperature * 1.8) + 32;
        } else {
            comparableTemperature = temperature;
        }
        if (comparableTemperature >= 121) {
            sprite = HEAT_8;
        } else if (comparableTemperature > 115) {
            sprite = HEAT_7;
        }  else if (comparableTemperature > 110) {
            sprite = HEAT_6;
        }  else if (comparableTemperature > 100) {
            sprite = HEAT_5;
        }  else if (comparableTemperature > 90) {
            sprite = HEAT_4;
        }  else if (comparableTemperature > 78) {
            sprite = HEAT_3;
        }  else if (comparableTemperature > 65) {
            sprite = HEAT_2;
        }  else if (comparableTemperature > 30) {
            sprite = HEAT_1;
        }  else {
            sprite = HEAT_0;
        }
        return sprite.appendTemperature(temperature, !isCelsius());
    }

    public static double getAmbientTemperature(LocalPlayer player) {
        //? if forge || neoforge {
        /*return Overlays.WORLD_TEMP;
        *///?} else {
        return 0;
        //?}
    }

    public static boolean isCelsius() {
        //? if forge || neoforge {
        /*return ClientSettingsConfig.USE_CELSIUS.get();
        *///?} else {
        return false;
         //?}
    }
}
