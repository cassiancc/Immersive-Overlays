package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.WindOverlay;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class FrozenLibCompat {
	//? if >=26.2 || fabric {
	public static WindOverlay.Wind getWind(Level level, Vec3 position) {
		//? if <26.2 {
		var movement = net.frozenblock.lib.wind.client.impl.ClientWindManager.getWindMovement(level, position);
		//?} else {
		/*var movement = net.frozenblock.lib.wind.WindManager.getOrCreate(level).getWindMovement(position);
		*///?}
		//~ if >1.21 'getNearest'->'getApproximateNearest'
		var windDirection = switch (Direction.getApproximateNearest(movement)) {
			case NORTH ->  WindOverlay.Wind.Direction.NORTH;
			case SOUTH ->  WindOverlay.Wind.Direction.SOUTH;
			case WEST -> WindOverlay.Wind.Direction.WEST;
			case EAST ->  WindOverlay.Wind.Direction.EAST;
			default -> WindOverlay.Wind.Direction.NO_WIND;
		};
		return new WindOverlay.Wind(windDirection, "wind_1");
	}
	//?}
}
