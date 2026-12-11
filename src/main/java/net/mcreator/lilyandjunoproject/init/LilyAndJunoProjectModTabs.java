/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.lilyandjunoproject.LilyAndJunoProjectMod;

@EventBusSubscriber
public class LilyAndJunoProjectModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LilyAndJunoProjectMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_LOG.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_WOOD.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.STRIPPED_TROLL_WOOD_LOG.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.STRIPPED_TROLL_WOOD_WOOD.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_PLANKS.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_STAIRS.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_SLAB.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_FENCE.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_FENCE_GATE.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_DOOR.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_TRAPDOOR.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_PRESSURE_PLATE.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_BUTTON.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_ORE_ORE.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_ORE_BLOCK.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_LEAVES.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_SIGN.get().asItem());
			tabData.accept(LilyAndJunoProjectModBlocks.TROLL_WOOD_HANGING_SIGN.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(LilyAndJunoProjectModItems.TROLL_WOOD_BOAT.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_WOOD_CHEST_BOAT.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_PICKAXE.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_AXE.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_SHOVEL.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_HOE.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_INGOT.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_SWORD.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_ARMOR_HELMET.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_ARMOR_CHESTPLATE.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_ARMOR_LEGGINGS.get());
			tabData.accept(LilyAndJunoProjectModItems.TROLL_ORE_ARMOR_BOOTS.get());
		}
	}
}