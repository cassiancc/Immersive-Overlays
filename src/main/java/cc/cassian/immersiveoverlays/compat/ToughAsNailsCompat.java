package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.TemperatureOverlay;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import toughasnails.api.temperature.TemperatureHelper;
import toughasnails.api.temperature.TemperatureLevel;

import static cc.cassian.immersiveoverlays.overlay.TemperatureOverlay.TemperaturePair.*;

public class ToughAsNailsCompat {
    public static String getAmbientTemperature(LocalPlayer player) {
        TemperatureLevel temperature = TemperatureHelper.getTemperatureAtPos(player.level(), player.blockPosition());
        return temperature.name();
    }

	public static TemperatureOverlay.TemperaturePair getTemperaturePair(LocalPlayer player) {
        if (TemperatureHelper.isTemperatureEnabled()) {
            String temperature = ToughAsNailsCompat.getAmbientTemperature(player);
            return switch (temperature) {
                case "ICY" -> HEAT_0.withText(Component.translatable("gui.c.temperature.icy"));
                case "COLD" -> HEAT_1;
                case "WARM" -> HEAT_4;
                case "HOT" -> HEAT_6;
                default -> HEAT_2;
            };
        }
        return null;
	}
}
