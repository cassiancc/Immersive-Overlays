package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.TemperatureOverlay;
//? if ((<26.1 && fabric) || 1.21.1)
import com.github.thedeathlycow.thermoo.api.temperature.TemperatureAware;
//? if >=26.1 && fabric
//import com.github.thedeathlycow.thermoo.api.core.v2.TemperatureAware;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public class ThermooCompat {

    public static @Nullable TemperatureOverlay.TemperaturePair getTemperaturePair(LocalPlayer player) {
        //? if (fabric || 1.21.1) {
        var temperatureAware = (TemperatureAware) player;
        if (temperatureAware != null) {
            var scale = temperatureAware.thermoo$getTemperatureScale();
            int temperature = (int) (scale*100);
            TemperatureOverlay.TemperaturePair pair = TemperatureOverlay.TemperaturePair.getTemperaturePair(scale);
            return pair.withText(Component.translatable("gui.immersiveoverlays.temperature_percentage", pair.name(),  Component.literal(String.valueOf(temperature))));
        }
        //?}
        return null;

    }
}
