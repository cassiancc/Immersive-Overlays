package cc.cassian.immersiveoverlays.compat;

import cc.cassian.immersiveoverlays.overlay.WindOverlay;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import static cc.cassian.immersiveoverlays.overlay.WindOverlay.Wind.Direction.*;

public class FrozenLibCompat {
	//? if >=26.2 || fabric {
	public static WindOverlay.Wind getWind(Level level, Vec3 position) {
		//? if >=26.2 {
		/*var movement = net.frozenblock.lib.wind.WindManager.getOrCreate(level).getWindMovement(position);
		Direction direction = Direction.getApproximateNearest(movement.x, movement.y, movement.z);
		*///?} else if =26.1 {
		/*var movement = net.frozenblock.lib.wind.client.impl.ClientWindManager.getWindMovement(level, position);
		Direction direction = Direction.getApproximateNearest(movement);
		*///?} else if >1.21 {
		var movement = net.frozenblock.lib.wind.client.impl.ClientWindManager.getWindMovement(level, position);
		Direction direction = Direction.getNearest(movement);
		//?} else {
		/*var movement = net.frozenblock.lib.wind.api.ClientWindManager.getWindMovement(level, position);
		Direction direction = Direction.getNearest(movement.x, movement.y, movement.z);
		*///?}
		var windDirection = switch (direction) {
			case NORTH ->  WindOverlay.Wind.Direction.NORTH;
			case SOUTH ->  WindOverlay.Wind.Direction.SOUTH;
			case WEST -> WEST;
			case EAST ->  WindOverlay.Wind.Direction.EAST;
			default -> WindOverlay.Wind.Direction.NO_WIND;
		};
		return new WindOverlay.Wind(windDirection, "wind_1");
	}
	//?}
}
