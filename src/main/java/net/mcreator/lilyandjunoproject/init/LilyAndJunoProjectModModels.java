/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.resources.Identifier;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.model.geom.ModelLayerLocation;

@EventBusSubscriber(Dist.CLIENT)
public class LilyAndJunoProjectModModels {
	public static final ModelLayerLocation TROLL_WOOD_BOAT_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("lily_and_juno_project:boat/troll_wood_boat"), "main");
	public static final ModelLayerLocation TROLL_WOOD_CHEST_BOAT_LAYER_LOCATION = new ModelLayerLocation(Identifier.parse("lily_and_juno_project:chest_boat/troll_wood_chest_boat"), "main");

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(TROLL_WOOD_BOAT_LAYER_LOCATION, BoatModel::createBoatModel);
		event.registerLayerDefinition(TROLL_WOOD_CHEST_BOAT_LAYER_LOCATION, BoatModel::createChestBoatModel);
	}
}