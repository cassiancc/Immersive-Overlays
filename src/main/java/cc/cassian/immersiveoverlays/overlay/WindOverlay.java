package cc.cassian.immersiveoverlays.overlay;

import cc.cassian.asphodel.client.util.HudUtils;
//? forge {
/*import cc.cassian.immersiveoverlays.compat.BreezyCompat;
*///?}
import cc.cassian.immersiveoverlays.compat.FrozenLibCompat;
import cc.cassian.immersiveoverlays.compat.ModCompat;
import cc.cassian.immersiveoverlays.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

public class WindOverlay {
    public static boolean showWind = false;



    //~ if >1.21 'float'-> 'net.minecraft.client.DeltaTracker'
    public static void renderGameOverlayEvent(GuiGraphics guiGraphics, net.minecraft.client.DeltaTracker deltaTracker) {
        if (!shouldWind()) return;
        var mc = Minecraft.getInstance();
        if (OverlayHelpers.shouldCancelRender(mc))
            return;

        if (mc.player == null) return;
        Wind wind = getWind(mc.player);
        if (wind == null) return;

        int iconOffset = 0;
        if (ModConfig.get().wind_icons) {
            iconOffset = 17;
        }
        int xOffset = 3;
        int tooltipSize = 21;
        int yPlacement = ModConfig.get().wind_vertical_position;
        int textYPlacement = yPlacement+2;

        int fontWidth = mc.font.width(wind.direction.component()) + iconOffset;

        int windowWidth = mc.getWindow().getGuiScaledWidth();
        int xPlacement = OverlayHelpers.getPlacement(windowWidth, fontWidth, ModConfig.get().wind_horizontal_position_left);
        // render background
        OverlayHelpers.renderBackground(guiGraphics, windowWidth, fontWidth, xPlacement, xOffset, yPlacement, tooltipSize, ModConfig.get().wind_horizontal_position_left);
        // render text
        HudUtils.drawString(guiGraphics, mc.font, wind.direction.component(), xPlacement-xOffset+iconOffset, textYPlacement, ModConfig.get().wind_colour);
        // render sprite
        if (showWind && ModConfig.get().wind_icons) {
            OverlayHelpers.blitSprite(guiGraphics, wind.texture(), xPlacement-xOffset-1, textYPlacement-3);
        }
    }

    public static Wind getWind(LocalPlayer player) {
        //? if >=26.2 || fabric {
        if (ModCompat.FROZEN_LIB && ModConfig.get().compat_frozenlib) {
            return FrozenLibCompat.getWind(player.level(), player.position());
        }
        //?}
        //? forge {
        /*if (ModCompat.BREEZY && ModConfig.get().compat_breezy) {
            return new Wind(BreezyCompat.getWindDirection(player), BreezyCompat.getSprite(player));
        }
        *///?}
        return Wind.UNKNOWN;
    }

    public static boolean shouldWind() {
        if (ModConfig.get().wind_enable && showWind) {
            return ModCompat.FROZEN_LIB || ModCompat.BREEZY;
        }
        return false;
    }

    public record Wind(Direction direction, String texture) {
        public static Wind UNKNOWN = new Wind(Direction.NO_WIND, "unknown");

        public enum Direction {
                NO_WIND,
                EAST,
                SOUTHEAST,
                SOUTH,
                SOUTHWEST,
                WEST,
                NORTHWEST,
                NORTH,
                NORTHEAST;

                Component component() {
                    return Component.translatable("gui.c.direction." + this.toString().toLowerCase());
                }
        };

    }
}
