/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.Block;

import net.mcreator.lilyandjunoproject.block.*;
import net.mcreator.lilyandjunoproject.LilyAndJunoProjectMod;

import java.util.function.Function;

@EventBusSubscriber
public class LilyAndJunoProjectModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(LilyAndJunoProjectMod.MODID);
	public static final DeferredBlock<Block> TROLL_WOOD_LOG;
	public static final DeferredBlock<Block> TROLL_WOOD_WOOD;
	public static final DeferredBlock<Block> STRIPPED_TROLL_WOOD_LOG;
	public static final DeferredBlock<Block> STRIPPED_TROLL_WOOD_WOOD;
	public static final DeferredBlock<Block> TROLL_WOOD_PLANKS;
	public static final DeferredBlock<Block> TROLL_WOOD_LEAVES;
	public static final DeferredBlock<Block> TROLL_WOOD_STAIRS;
	public static final DeferredBlock<Block> TROLL_WOOD_SLAB;
	public static final DeferredBlock<Block> TROLL_WOOD_FENCE;
	public static final DeferredBlock<Block> TROLL_WOOD_FENCE_GATE;
	public static final DeferredBlock<Block> TROLL_WOOD_DOOR;
	public static final DeferredBlock<Block> TROLL_WOOD_TRAPDOOR;
	public static final DeferredBlock<Block> TROLL_WOOD_PRESSURE_PLATE;
	public static final DeferredBlock<Block> TROLL_WOOD_BUTTON;
	public static final DeferredBlock<Block> TROLL_WOOD_SIGN;
	public static final DeferredBlock<Block> TROLL_WOOD_WALL_SIGN;
	public static final DeferredBlock<Block> TROLL_WOOD_HANGING_SIGN;
	public static final DeferredBlock<Block> TROLL_WOOD_WALL_HANGING_SIGN;
	public static final DeferredBlock<Block> TROLL_ORE_ORE;
	public static final DeferredBlock<Block> TROLL_ORE_BLOCK;
	static {
		TROLL_WOOD_LOG = register("troll_wood_log", TrollWoodLogBlock::new);
		TROLL_WOOD_WOOD = register("troll_wood_wood", TrollWoodWoodBlock::new);
		STRIPPED_TROLL_WOOD_LOG = register("stripped_troll_wood_log", StrippedTrollWoodLogBlock::new);
		STRIPPED_TROLL_WOOD_WOOD = register("stripped_troll_wood_wood", StrippedTrollWoodWoodBlock::new);
		TROLL_WOOD_PLANKS = register("troll_wood_planks", TrollWoodPlanksBlock::new);
		TROLL_WOOD_LEAVES = register("troll_wood_leaves", TrollWoodLeavesBlock::new);
		TROLL_WOOD_STAIRS = register("troll_wood_stairs", TrollWoodStairsBlock::new);
		TROLL_WOOD_SLAB = register("troll_wood_slab", TrollWoodSlabBlock::new);
		TROLL_WOOD_FENCE = register("troll_wood_fence", TrollWoodFenceBlock::new);
		TROLL_WOOD_FENCE_GATE = register("troll_wood_fence_gate", TrollWoodFenceGateBlock::new);
		TROLL_WOOD_DOOR = register("troll_wood_door", TrollWoodDoorBlock::new);
		TROLL_WOOD_TRAPDOOR = register("troll_wood_trapdoor", TrollWoodTrapdoorBlock::new);
		TROLL_WOOD_PRESSURE_PLATE = register("troll_wood_pressure_plate", TrollWoodPressurePlateBlock::new);
		TROLL_WOOD_BUTTON = register("troll_wood_button", TrollWoodButtonBlock::new);
		TROLL_WOOD_SIGN = register("troll_wood_sign", TrollWoodSignBlock::new);
		TROLL_WOOD_WALL_SIGN = register("troll_wood_wall_sign", TrollWoodWallSignBlock::new);
		TROLL_WOOD_HANGING_SIGN = register("troll_wood_hanging_sign", TrollWoodHangingSignBlock::new);
		TROLL_WOOD_WALL_HANGING_SIGN = register("troll_wood_wall_hanging_sign", TrollWoodWallHangingSignBlock::new);
		TROLL_ORE_ORE = register("troll_ore_ore", TrollOreOreBlock::new);
		TROLL_ORE_BLOCK = register("troll_ore_block", TrollOreBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}

	@SubscribeEvent
	public static void registerSigns(BlockEntityTypeAddBlocksEvent event) {
		event.modify(BlockEntityTypes.SIGN, TROLL_WOOD_SIGN.get(), TROLL_WOOD_WALL_SIGN.get());
		event.modify(BlockEntityTypes.HANGING_SIGN, TROLL_WOOD_HANGING_SIGN.get(), TROLL_WOOD_WALL_HANGING_SIGN.get());
	}
}