package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.ClockOverlay;
import homeostaticseasons.api.HomeostaticSeasonsAPI;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;

public class HomeostaticSeasonsCompat {
	//? if >=1.21 {
	public static ClockOverlay.Season getSeason(ClientLevel level) {
		var season = HomeostaticSeasonsAPI.getCurrentSeason(level);
		if (season == null) {return ClockOverlay.Season.UNKNOWN;}
		return new ClockOverlay.Season(season.toString(), Component.translatable(season.getTranslationKey()));
	}
	//?}
}
