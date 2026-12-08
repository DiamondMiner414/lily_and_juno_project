/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.BoatRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class LilyAndJunoProjectModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(LilyAndJunoProjectModEntities.TROLL_WOOD_BOAT.get(), context -> new BoatRenderer(context, LilyAndJunoProjectModModels.TROLL_WOOD_BOAT_LAYER_LOCATION));
		event.registerEntityRenderer(LilyAndJunoProjectModEntities.TROLL_WOOD_CHEST_BOAT.get(), context -> new BoatRenderer(context, LilyAndJunoProjectModModels.TROLL_WOOD_CHEST_BOAT_LAYER_LOCATION));
	}
}