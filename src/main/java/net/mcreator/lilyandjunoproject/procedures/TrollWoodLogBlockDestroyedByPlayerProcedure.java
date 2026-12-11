package net.mcreator.lilyandjunoproject.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

public class TrollWoodLogBlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world instanceof Level _level && !_level.isClientSide())
			_level.explode(null, x, y, z, 400, Level.ExplosionInteraction.NONE);
		if (entity instanceof ServerPlayer _player)
			_player.sendSystemMessage(Component.literal("Lmao u suck"), false);
	}
}