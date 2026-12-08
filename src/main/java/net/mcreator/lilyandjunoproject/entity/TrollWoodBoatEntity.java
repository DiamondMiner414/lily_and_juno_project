package net.mcreator.lilyandjunoproject.entity;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.EntityType;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModItems;

public class TrollWoodBoatEntity extends Boat {
	public TrollWoodBoatEntity(EntityType<TrollWoodBoatEntity> type, Level world) {
		super(type, world, LilyAndJunoProjectModItems.TROLL_WOOD_BOAT);
	}
}