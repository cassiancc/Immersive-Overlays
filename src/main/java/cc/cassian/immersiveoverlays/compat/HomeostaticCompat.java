package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.TemperatureOverlay;
import homeostatic.config.ConfigHandler;
import homeostatic.platform.Services;
import homeostatic.util.TempHelper;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;


public class HomeostaticCompat {

    public static @Nullable TemperatureOverlay.TemperaturePair getTemperaturePair(LocalPlayer player) {
        var data = Services.PLATFORM.getTemperatureData(player);
        if (data.isPresent()) {
            var scale = data.get().getLocalTemperature();
			var pair = switch (TempHelper.getBodyTemperatureRangeStep(scale).getA()) {
				case EXTREME_HEAT -> TemperatureOverlay.TemperaturePair.HEAT_7;
				case HOT -> TemperatureOverlay.TemperaturePair.HEAT_4;
				case PARITY_HIGH -> TemperatureOverlay.TemperaturePair.HEAT_3;
				case PARITY -> TemperatureOverlay.TemperaturePair.HEAT_2;
				case PARITY_LOW -> TemperatureOverlay.TemperaturePair.HEAT_1;
				case COLD, EXTREME_COLD -> TemperatureOverlay.TemperaturePair.HEAT_0;
			};
			boolean fahrenheit = ConfigHandler.Client.useFahrenheit();
			return pair.appendTemperature(TempHelper.convertMcTemp(scale, fahrenheit), fahrenheit);
        }
		return null;

    }
}
