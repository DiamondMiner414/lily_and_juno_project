/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.core.dispenser.BoatDispenseItemBehavior;

@EventBusSubscriber
public class LilyAndJunoProjectModDispenseBehaviors {
	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			DispenserBlock.registerBehavior(LilyAndJunoProjectModItems.TROLL_WOOD_BOAT.get(), new BoatDispenseItemBehavior(LilyAndJunoProjectModEntities.TROLL_WOOD_BOAT.get()));
			DispenserBlock.registerBehavior(LilyAndJunoProjectModItems.TROLL_WOOD_CHEST_BOAT.get(), new BoatDispenseItemBehavior(LilyAndJunoProjectModEntities.TROLL_WOOD_CHEST_BOAT.get()));
		});
	}
}