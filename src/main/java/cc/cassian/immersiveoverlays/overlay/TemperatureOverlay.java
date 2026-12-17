package cc.cassian.immersiveoverlays.overlay;

import cc.cassian.asphodel.client.util.HudUtils;
import cc.cassian.immersiveoverlays.compat.*;
import cc.cassian.immersiveoverlays.config.ModConfig;
import cc.cassian.immersiveoverlays.helpers.ModHelpers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.biome.Biome;

public class TemperatureOverlay {
    public static boolean showTemperature = false;



    //~ if >1.21 'float'-> 'net.minecraft.client.DeltaTracker'
    public static void renderGameOverlayEvent(GuiGraphics guiGraphics, net.minecraft.client.DeltaTracker deltaTracker) {
        if (!showTemperature || !ModConfig.get().temperature_enable)
            return;
        var mc = Minecraft.getInstance();
        if (OverlayHelpers.shouldCancelRender(mc))
            return;

        if (mc.player == null) return;
        TemperaturePair temperature = getTemperature(mc.player, guiGraphics);

        int xOffset = 3;
        // The amount of offset needed to display the biome icons.
        int iconOffset = 0;
        if (ModConfig.get().temperature_icons) {
            iconOffset = 17;
        }
        int tooltipSize = 21;
        int yPlacement = ModConfig.get().temperature_vertical_position;
        int textYPlacement = yPlacement+2;

        int fontWidth = mc.font.width(temperature.name)+iconOffset;

        int windowWidth = mc.getWindow().getGuiScaledWidth();
        int xPlacement = OverlayHelpers.getPlacement(windowWidth, fontWidth, ModConfig.get().temperature_horizontal_position_left);
        // render background
        OverlayHelpers.renderBackground(guiGraphics, windowWidth, fontWidth, xPlacement, xOffset, yPlacement, tooltipSize, ModConfig.get().temperature_horizontal_position_left);
        // render text
        HudUtils.drawString(guiGraphics, mc.font, temperature.name(), xPlacement-xOffset+iconOffset, textYPlacement, temperature.color());
        // render sprite
        if (showTemperature && ModConfig.get().temperature_icons) {
            OverlayHelpers.blitSprite(guiGraphics, temperature.texture(), xPlacement-xOffset-1, textYPlacement-3);
        }
    }

    public static TemperaturePair getTemperature(LocalPlayer player, GuiGraphics guiGraphics) {
        if (ModCompat.TOUGH_AS_NAILS && ModConfig.get().compat_tough_as_nails_temperature) {
            if (ModHelpers.showDevInfo()) {
                HudUtils.drawString(guiGraphics, Minecraft.getInstance().font, Component.literal("Using Tough as Nails for Temperature!"), 0, 0, -1);
            }
            TemperaturePair temperaturePair = ToughAsNailsCompat.getTemperaturePair(player);
            if (temperaturePair != null)
                return temperaturePair;
        }
        if (ModCompat.HOMEOSTATIC && ModConfig.get().compat_homeostatic_temperature) {
            if (ModHelpers.showDevInfo()) {
                HudUtils.drawString(guiGraphics, Minecraft.getInstance().font, Component.literal("Using Homeostatic for Temperature!"), 0, 0, -1);
            }
            TemperaturePair temperaturePair = HomeostaticCompat.getTemperaturePair(player);
            if (temperaturePair != null)
                return temperaturePair;
        }
        //? if forge || neoforge {
        /*if (ModCompat.COLD_SWEAT && ModConfig.get().compat_cold_sweat_temperature) {
            if (ModHelpers.showDevInfo()) {
                HudUtils.drawString(guiGraphics, Minecraft.getInstance().font, Component.literal("Using Cold Sweat for Temperature!"), 0, 0, -1);
            }
            return ColdSweatCompat.getTemperaturePair(player);
        }
        *///?}
        //? if forge || neoforge {
        /*if (ModCompat.LEGENDARY_SURVIVAL_OVERHAUL && ModConfig.get().compat_legendary_survival_overhaul_temperature) {
            if (ModHelpers.showDevInfo()) {
                HudUtils.drawString(guiGraphics, Minecraft.getInstance().font, Component.literal("Using Legendary Survival Overhaul for Temperature!"), 0, 0, -1);
            }
            TemperaturePair temperaturePair = LegendarySurvivalOverhaulCompat.getTemperaturePair(player);
            if (temperaturePair != null)
                return temperaturePair;
        }
        *///?}
        //? if fabric || 1.21.1 {
        if (ModCompat.THERMOO && ModConfig.get().compat_thermoo_temperature) {
            if (ModHelpers.showDevInfo()) {
				HudUtils.drawString(guiGraphics, Minecraft.getInstance().font, Component.literal("Using Thermoo for Temperature!"), 0, 0, -1);
            }
            TemperaturePair temperaturePair = ThermooCompat.getTemperaturePair(player);
            if (temperaturePair != null)
                return temperaturePair;
        }
        //?}
        //? if (forge) || (neoforge && =1.21.1) {
        /*if (ModCompat.OREGANIZED && ModConfig.get().compat_oreganized_temperature) {
            int temperature =  OreganizedCompat.getAmbientTemperatureFromThermometer(player);
            if (ModHelpers.showDevInfo()) {
                HudUtils.drawString(guiGraphics, Minecraft.getInstance().font, Component.literal("Oreganized: " + temperature), 0, 0, -1);
            }
            return new TemperaturePair(Component.translatable("tooltip.oreganized.heat_"+temperature), OreganizedCompat.getTemperatureColourFromThermometer(temperature), "heat_"+temperature);
        }
        *///?}
        var level = player.level();
        return getBiomeTemperature(level.getBiome(player.blockPosition()));
    }

    public record TemperaturePair(Component name, Integer color, String texture) {

        public static final Component HEAT_STROKE = Component.translatable("gui.c.temperature.heat_stroke");
        public static final Component HOT = Component.translatable("gui.c.temperature.hot");
        public static final Component WARM = Component.translatable("gui.c.temperature.warm");
        public static final Component TEMPERATE = Component.translatable("gui.c.temperature.temperate");
        public static final Component COLD = Component.translatable("gui.c.temperature.cold");
        public static final Component FROSTBITE = Component.translatable("gui.c.temperature.frostbite");

        public static TemperaturePair HEAT_8 = new TemperaturePair(HEAT_STROKE, 15545147, "heat_8");
        public static TemperaturePair HEAT_7 = new TemperaturePair(HEAT_STROKE, 12539712, "heat_7");
        public static TemperaturePair HEAT_6 = new TemperaturePair(HEAT_STROKE, 16742400, "heat_6");
        public static TemperaturePair HEAT_5 = new TemperaturePair(HOT, 12545600, "heat_5");
        public static TemperaturePair HEAT_4 = new TemperaturePair(HOT, 16175917, "heat_4");
        public static TemperaturePair HEAT_3 = new TemperaturePair(WARM, 16311388, "heat_3");
        public static TemperaturePair HEAT_2 = new TemperaturePair(TEMPERATE, -1, "heat_2");
        public static TemperaturePair HEAT_1 = new TemperaturePair(COLD, 7906009, "heat_1");
        public static TemperaturePair HEAT_0 = new TemperaturePair(FROSTBITE, 4169980, "heat_0");

        public static TemperatureOverlay.TemperaturePair getTemperaturePair(float scale) {
            TemperatureOverlay.TemperaturePair pair;

            if (scale >= .9) {
                pair = HEAT_8;
            } else if (scale > .75) {
                pair = HEAT_7;
            }  else if (scale > .5) {
                pair = HEAT_6;
            }  else if (scale > .4) {
                pair = HEAT_5;
            }  else if (scale > .3) {
                pair = HEAT_4;
            }  else if (scale > .1) {
                pair = HEAT_3;
            }  else if (scale > -.2) {
                pair = HEAT_2;
            }  else if (scale > -0.3) {
                pair = HEAT_1;
            }  else {
                pair = HEAT_0;
            }
            return pair;
        }

		public TemperaturePair withText(Component translatable) {
			return new TemperaturePair(translatable, color, texture);
		}

        public TemperatureOverlay.TemperaturePair appendTemperature(double temperature, String unit) {
            return withText(name().copy().append(" (%.2f°%s)".formatted(temperature, unit)));
        }

        public TemperatureOverlay.TemperaturePair appendTemperature(double temperature, boolean fahrenheit) {
            return appendTemperature(temperature, fahrenheit ? "F" : "C");
        }
    }

    public static TemperaturePair getBiomeTemperature(Holder<Biome> biome) {
        if (ModCompat.FABRIC_API)
            return FabricCompat.getBiomeTemperatureFromTag(biome);
        return getBiomeTemperature(biome.value().getBaseTemperature());
    }

    public static TemperaturePair getBiomeTemperature(float temperature) {
        if (temperature >= 2) {
            return TemperaturePair.HEAT_4;
        } else if (temperature <= 0.2) {
            return TemperaturePair.HEAT_1;
        } else return TemperaturePair.HEAT_2;
    }
}
