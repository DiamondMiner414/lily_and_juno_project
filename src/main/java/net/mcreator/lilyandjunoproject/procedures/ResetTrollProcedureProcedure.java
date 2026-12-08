package net.mcreator.lilyandjunoproject.procedures;

import net.neoforged.neoforge.event.CommandEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModAttributes;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ResetTrollProcedureProcedure {
	@SubscribeEvent
	public static void onCommand(CommandEvent event) {
		Entity entity = event.getParseResults().getContext().getSource().getEntity();
		if (entity != null) {
			execute(event, entity);
		}
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(LilyAndJunoProjectModAttributes.POPUP_SEEN))
			_livingEntity0.getAttribute(LilyAndJunoProjectModAttributes.POPUP_SEEN).setBaseValue(0);
	}
}