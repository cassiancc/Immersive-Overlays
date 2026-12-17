package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.config.ModConfig;
import cc.cassian.immersiveoverlays.overlay.TemperatureOverlay;
import net.fabricmc.fabric.api.tag.client.v1.ClientTags;
//? if >1.21 {
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
//?} else {
/*import net.fabricmc.fabric.api.tag.convention.v1.ConventionalBiomeTags;
*///?}
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.biome.Biome;

import static cc.cassian.immersiveoverlays.overlay.TemperatureOverlay.TemperaturePair.*;

public class FabricCompat {
    /**
     * As this is a clientside mod, Fabric API's client tag API is required to read tag information.
     * This can be substituted for the Forgified Fabric API.
     */
    public static TemperatureOverlay.TemperaturePair getBiomeTemperatureFromTag(Holder<Biome> biomeHolder) {
        if (ClientTags.isInWithLocalFallback(
                //? if >1.21
                ConventionalBiomeTags.IS_HOT
                //? if <1.21
                //ConventionalBiomeTags.CLIMATE_HOT
                ,biomeHolder)) {
            return HEAT_4;
        } else if (ClientTags.isInWithLocalFallback(
                //? if >1.21
                ConventionalBiomeTags.IS_COLD
                //? if <1.21
                //ConventionalBiomeTags.CLIMATE_COLD
                , biomeHolder)) {
            return HEAT_1;
        } else return HEAT_2;
    }
}
