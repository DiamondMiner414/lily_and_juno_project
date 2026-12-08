package net.mcreator.lilyandjunoproject.entity;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.entity.EntityType;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModItems;

public class TrollWoodChestBoatEntity extends ChestBoat {
	public TrollWoodChestBoatEntity(EntityType<TrollWoodChestBoatEntity> type, Level world) {
		super(type, world, LilyAndJunoProjectModItems.TROLL_WOOD_CHEST_BOAT);
	}
}