package cc.cassian.immersiveoverlays.overlay;

import cc.cassian.asphodel.client.util.ClientUtil;
import cc.cassian.asphodel.client.util.HudUtils;
import cc.cassian.immersiveoverlays.ModClient;
import cc.cassian.immersiveoverlays.compat.*;
import cc.cassian.immersiveoverlays.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
//? if >26 {
/*import net.minecraft.world.timeline.Timelines;
*///?}
import org.apache.commons.lang3.text.WordUtils;

import java.util.Locale;

public class ClockOverlay {
    public static boolean showTime = false;
    public static boolean showWeather = false;
    public static boolean showSeason = false;
    public static boolean showDayCount = false;
    private static Integer timeInDay = null;


    //~ if >1.21 'float'-> 'net.minecraft.client.DeltaTracker'
    public static void renderGameOverlayEvent(GuiGraphics guiGraphics, net.minecraft.client.DeltaTracker deltaTracker) {
        if (!isVisible() || !ModConfig.get().clock_enable)
            return;
        var mc = Minecraft.getInstance();
        if (OverlayHelpers.shouldCancelRender(mc))
            return;
        if (mc.level == null || mc.player == null) return;

        String time = "Hi! ";
        boolean showTimeOrDayCount = showTime || showDayCount;
        boolean showReducedMoonInfo = MoonOverlay.showMoon(mc) && ModConfig.get().moon_reduced_info;
        boolean showFirstLine = showTimeOrDayCount || showReducedMoonInfo;

        if (showTimeOrDayCount) {
            if (OverlayHelpers.timePassesNaturally(mc.level)) {
                time = getTime(ClientUtil.getOverworldTime(), getTimeInDay(mc.level));
                if (time.length() == 4) {
                    time = " " + time;
                }
            } else {
                time = "";
            }
        }

        int xOffset = 3;
        // The amount of offset needed to display the barometer icons, if visible.
        int iconXOffset = 0;
        int tooltipSize = 16;
        int yPlacement = ModConfig.get().clock_vertical_position;
        if (OverlayHelpers.playerHasPotions(mc.player, ModConfig.get().clock_horizontal_position_left)) {
            yPlacement += OverlayHelpers.moveBy(mc.player);
        }
        int iconYPlacement = yPlacement;
        int textYPlacement = yPlacement;
        if (showWeather || showReducedMoonInfo) {
            if (showFirstLine) {
                iconXOffset = 20;
            }
            tooltipSize = 21;
            textYPlacement += 2;
        }
        if (shouldShowSeasons()) {
            if (showFirstLine) {
                tooltipSize = 36;
            } else {
                tooltipSize = 21;
                textYPlacement += 2;
            }
            iconXOffset = 20;
        }

        int fontWidth = mc.font.width(time)+iconXOffset;
        Season season = Season.UNKNOWN;

        if (shouldShowSeasons()) {
            season = ClockOverlay.getSeason(mc.level, mc.player.blockPosition());
            fontWidth = Integer.max(mc.font.width(time), mc.font.width(season.name))+iconXOffset;
        }

        int windowWidth = mc.getWindow().getGuiScaledWidth();
        int xPlacement = OverlayHelpers.getPlacement(windowWidth, fontWidth, ModConfig.get().clock_horizontal_position_left);
        OverlayHelpers.renderBackground(guiGraphics, windowWidth, fontWidth, xPlacement, xOffset, yPlacement, tooltipSize, ModConfig.get().clock_horizontal_position_left);
        if (showTimeOrDayCount) {
            // render text
            HudUtils.drawString(guiGraphics, mc.font, time, xPlacement-xOffset+iconXOffset, textYPlacement, ModConfig.get().clock_text_colour);
        }
        if (showWeather || showReducedMoonInfo) {
            var weather = getWeather(mc.player);
            if (showReducedMoonInfo) {
                MoonOverlay.blitSprite(guiGraphics, MoonOverlay.getPhase(mc.level), xPlacement, xOffset, yPlacement);
            } else if (showWeather) {
                OverlayHelpers.blitSprite(guiGraphics, weather, xPlacement-xOffset-1, iconYPlacement-1);
            }
        }
        if (ClockOverlay.shouldShowSeasons()) {
            int seasonTextYPlacement = textYPlacement;
            if (showFirstLine) {
                seasonTextYPlacement+=15;
            }
            HudUtils.drawString(guiGraphics, mc.font, season.name, xPlacement-xOffset+iconXOffset, seasonTextYPlacement, ModConfig.get().clock_text_colour);
            HudUtils.blitSprite(guiGraphics, season.sprite, xPlacement-xOffset-1, seasonTextYPlacement-4);
        }
    }

    public static String getWeather(Player player) {
		Level level = player.level();
        var biome = level.getBiome(player.blockPosition()).value();
        var time = ClientUtil.getOverworldTime() % getTimeInDay(level) / getTimeInDay(level);
        //? if >1.21.2 {
        /*var precipitation = biome.getPrecipitationAt(player.blockPosition(), level.getSeaLevel());
        var snows = biome.coldEnoughToSnow(player.blockPosition(), level.getSeaLevel());
        *///?} else {
        var precipitation = biome.getPrecipitationAt(player.blockPosition());
        var snows = biome.coldEnoughToSnow(player.blockPosition());
         //?}
        if (!OverlayHelpers.timePassesNaturally(level)) {
            return "nether"; // Netherlike
        } else if (level.isThundering()) {
            if (snows) return "snow"; // Snowing
            if (precipitation.equals(Biome.Precipitation.NONE)) return "sandstorm"; // Sandstorming
            return "storm"; // Thundering
        } else if (level.isRaining()) {
            if (snows) return "snow"; // Snowing
            if (precipitation.equals(Biome.Precipitation.NONE)) return "sandstorm"; // Sandstorming
            return "rain"; // Raining
        }
        else if (time >= 0.52 && time <= 0.56) return "moonrise"; // Sunset
        else if (time >= 0.56 && time <= 0.95) return "moon"; // Night
        else if (time >= 0.95 || time <= 0.01) return "sunrise"; // Morning
        return "sun"; // Sunny
    }

    // This code was originally authored by MehVadVukaar for Supplementaries.
    // It is adapted here for our clock overlay as authorized by the
    // Supplementaries Team License, as Immersive Overlays is not designed
    // to compete with Supplementaries.
    public static String getTime(float dayTime, int timeInDay) {
        StringBuilder currentTime = new StringBuilder();
        boolean showCurrentTime = ModConfig.get().clock_current_time && ClockOverlay.showTime;
        if ((ModConfig.get().clock_day_count && ClockOverlay.showTime) || showDayCount) {
            int day = (int) (dayTime/ timeInDay);
           currentTime.append(I18n.get("gui.c.day", day));
           if (showCurrentTime) {
               currentTime.append(", ");
           }
        }
        if (showCurrentTime) {
            int hourLength = timeInDay / 24;
            int time = (int)(dayTime + (float) timeInDay /4) % timeInDay;
            int m = (int)((float)time % hourLength / hourLength * 60.0F);
            int hour = time / hourLength;
            String a = "";
            if (!(Boolean) ModConfig.get().clock_24_hour) {
                a = time < timeInDay/2 ? " AM" : " PM";
                hour %= 12;
                if (hour == 0) {
                    hour = 12;
                }
            }
            currentTime.append(hour).append(":").append(m < 10 ? "0" : "").append(m).append(a);
        }
        return currentTime.toString();
    }

    private static int getTimeInDay(Level level) {
        //? if >26 {
        /*if (timeInDay == null) timeInDay = level.registryAccess().get(Timelines.OVERWORLD_DAY).map(clock->clock.value().periodTicks().orElse(24000)).orElse(24000);
        return timeInDay;
        *///?} else
        return 24000;
    }

    public static boolean shouldShowSeasons() {
        if (ModConfig.get().clock_seasons && showSeason) {
            return ModCompat.SERENE_SEASONS || ModCompat.SIMPLE_SEASONS || ModCompat.FABRIC_SEASONS || ModCompat.TERRAFIRMACRAFT || ModCompat.ECLIPTIC_SEASONS || ModCompat.HOMEOSTATIC_SEASONS;
        }
        return false;
    }

    public static Season getSeason(ClientLevel level, BlockPos pos) {
        Season season = Season.UNKNOWN;
        if (ModConfig.get().clock_seasons && showSeason) {
            if (ModCompat.SERENE_SEASONS && ModConfig.get().compat_serene_seasons) {
                season = SereneSeasonsCompat.getSeason(level, pos);
            }
            if (ModCompat.FABRIC_SEASONS && ModConfig.get().compat_fabric_seasons) {
                season = FabricSeasonsCompat.getSeason(level);
            }
            if (ModCompat.SIMPLE_SEASONS && ModConfig.get().compat_simple_seasons) {
                season = new Season(SimpleSeasonsCompat.getSeason(level));
            }
            //? if >1.21 {
            if (ModCompat.HOMEOSTATIC_SEASONS && ModConfig.get().compat_homeostatic_seasons) {
                season = HomeostaticSeasonsCompat.getSeason(level);
            }
            //?}
            //? if forge || neoforge {
            /*if (ModCompat.TERRAFIRMACRAFT && ModConfig.get().compat_tfc_seasons) {
                var tfcCompat = TerrafirmacraftCompat.getSeason(level);
                if (tfcCompat != null) season = new Season(tfcCompat);
            }
            *///?}
            //? if (forge || neoforge || (fabric && >26)) {
             /*if (ModCompat.ECLIPTIC_SEASONS && ModConfig.get().compat_ecliptic_seasons) {
                season = EclipticSeasonsCompat.getSeason(level, pos);
            }
            *///?}
        }
        return season;
    }

    public static boolean isVisible() {
        return ClockOverlay.showTime || ClockOverlay.showWeather || ClockOverlay.showDayCount || shouldShowSeasons() || (ModConfig.get().moon_reduced_info && MoonOverlay.showMoon(Minecraft.getInstance()));
    }

	public static void clearCache() {
		timeInDay = null;
	}

    public record Season(ResourceLocation sprite, Component name) {

        public Season(String sprite, Component name) {
            this(getSprite(sprite.toLowerCase(Locale.ROOT)), name);
        }

        public Season(String sprite) {
            this(sprite, createSeasonText(sprite.toLowerCase(Locale.ROOT)));
        }

        public static Component createSeasonText(String sprite) {
            return Component.translatableWithFallback("gui.c.season."+sprite, WordUtils.capitalizeFully(sprite.replace("_", " ")));
        }

        public static ResourceLocation getSprite(String season) {
            var spriteText = season.replace("early_", "").replace("mid_", "").replace("late_", "").replace("autumn", "fall");
            return ModClient.locate("textures/gui/sprites/"+spriteText+".png");
        }

        public static final Season UNKNOWN = new Season("unknown");
    }
}
