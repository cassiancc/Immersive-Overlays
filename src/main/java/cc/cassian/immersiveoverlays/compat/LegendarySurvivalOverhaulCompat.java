package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.TemperatureOverlay;
import org.jetbrains.annotations.Nullable;
//? if (forge) || (neoforge && =1.21.1) {
/*import sfiomn.legendarysurvivaloverhaul.api.temperature.TemperatureEnum;
import sfiomn.legendarysurvivaloverhaul.api.temperature.TemperatureUtil;
*///?}
import net.minecraft.client.player.LocalPlayer;

import static cc.cassian.immersiveoverlays.overlay.TemperatureOverlay.TemperaturePair.*;

public class LegendarySurvivalOverhaulCompat {

    public static @Nullable String getAmbientTemperature(LocalPlayer player) {
        //? if (forge) || (neoforge && =1.21.1) {
        /*TemperatureEnum temperatureEnum = TemperatureUtil.getTemperatureEnum(TemperatureUtil.getPlayerTargetTemperature(player));
        return temperatureEnum.name();
        *///?} else {
        return null;
         //?}
    }

    public static TemperatureOverlay.TemperaturePair getTemperaturePair(LocalPlayer player) {
        String temperature = getAmbientTemperature(player);
        if (temperature == null) {return null;}
		return switch (temperature) {
			case "FROSTBITE" -> HEAT_0;
			case "COLD" -> HEAT_1;
			case "HOT" -> HEAT_4;
			case "HEAT_STROKE" -> HEAT_6;
			default -> HEAT_2;
		};
    }
}
