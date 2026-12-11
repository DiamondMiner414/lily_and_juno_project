/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.*;
import net.minecraft.core.Direction;

import net.mcreator.lilyandjunoproject.item.*;
import net.mcreator.lilyandjunoproject.LilyAndJunoProjectMod;

import java.util.function.Function;

public class LilyAndJunoProjectModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(LilyAndJunoProjectMod.MODID);
	public static final DeferredItem<Item> TROLL_WOOD_LOG;
	public static final DeferredItem<Item> TROLL_WOOD_WOOD;
	public static final DeferredItem<Item> STRIPPED_TROLL_WOOD_LOG;
	public static final DeferredItem<Item> STRIPPED_TROLL_WOOD_WOOD;
	public static final DeferredItem<Item> TROLL_WOOD_PLANKS;
	public static final DeferredItem<Item> TROLL_WOOD_LEAVES;
	public static final DeferredItem<Item> TROLL_WOOD_STAIRS;
	public static final DeferredItem<Item> TROLL_WOOD_SLAB;
	public static final DeferredItem<Item> TROLL_WOOD_FENCE;
	public static final DeferredItem<Item> TROLL_WOOD_FENCE_GATE;
	public static final DeferredItem<Item> TROLL_WOOD_DOOR;
	public static final DeferredItem<Item> TROLL_WOOD_TRAPDOOR;
	public static final DeferredItem<Item> TROLL_WOOD_PRESSURE_PLATE;
	public static final DeferredItem<Item> TROLL_WOOD_BUTTON;
	public static final DeferredItem<Item> TROLL_WOOD_SIGN;
	public static final DeferredItem<Item> TROLL_WOOD_HANGING_SIGN;
	public static final DeferredItem<Item> TROLL_WOOD_BOAT;
	public static final DeferredItem<Item> TROLL_WOOD_CHEST_BOAT;
	public static final DeferredItem<Item> TROLL_ORE_INGOT;
	public static final DeferredItem<Item> TROLL_ORE_ORE;
	public static final DeferredItem<Item> TROLL_ORE_BLOCK;
	public static final DeferredItem<Item> TROLL_ORE_PICKAXE;
	public static final DeferredItem<Item> TROLL_ORE_AXE;
	public static final DeferredItem<Item> TROLL_ORE_SWORD;
	public static final DeferredItem<Item> TROLL_ORE_SHOVEL;
	public static final DeferredItem<Item> TROLL_ORE_HOE;
	public static final DeferredItem<Item> TROLL_ORE_ARMOR_HELMET;
	public static final DeferredItem<Item> TROLL_ORE_ARMOR_CHESTPLATE;
	public static final DeferredItem<Item> TROLL_ORE_ARMOR_LEGGINGS;
	public static final DeferredItem<Item> TROLL_ORE_ARMOR_BOOTS;
	static {
		TROLL_WOOD_LOG = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_LOG);
		TROLL_WOOD_WOOD = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_WOOD);
		STRIPPED_TROLL_WOOD_LOG = block(LilyAndJunoProjectModBlocks.STRIPPED_TROLL_WOOD_LOG);
		STRIPPED_TROLL_WOOD_WOOD = block(LilyAndJunoProjectModBlocks.STRIPPED_TROLL_WOOD_WOOD);
		TROLL_WOOD_PLANKS = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_PLANKS);
		TROLL_WOOD_LEAVES = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_LEAVES);
		TROLL_WOOD_STAIRS = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_STAIRS, new Item.Properties().stacksTo(63).fireResistant());
		TROLL_WOOD_SLAB = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_SLAB);
		TROLL_WOOD_FENCE = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_FENCE);
		TROLL_WOOD_FENCE_GATE = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_FENCE_GATE);
		TROLL_WOOD_DOOR = doubleBlock(LilyAndJunoProjectModBlocks.TROLL_WOOD_DOOR);
		TROLL_WOOD_TRAPDOOR = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_TRAPDOOR);
		TROLL_WOOD_PRESSURE_PLATE = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_PRESSURE_PLATE);
		TROLL_WOOD_BUTTON = block(LilyAndJunoProjectModBlocks.TROLL_WOOD_BUTTON);
		TROLL_WOOD_SIGN = signBlock(LilyAndJunoProjectModBlocks.TROLL_WOOD_SIGN, LilyAndJunoProjectModBlocks.TROLL_WOOD_WALL_SIGN, new Item.Properties().stacksTo(16));
		TROLL_WOOD_HANGING_SIGN = hangingSignBlock(LilyAndJunoProjectModBlocks.TROLL_WOOD_HANGING_SIGN, LilyAndJunoProjectModBlocks.TROLL_WOOD_WALL_HANGING_SIGN, new Item.Properties().stacksTo(16));
		TROLL_WOOD_BOAT = register("troll_wood_boat", properties -> new BoatItem(LilyAndJunoProjectModEntities.TROLL_WOOD_BOAT.get(), properties.stacksTo(1)));
		TROLL_WOOD_CHEST_BOAT = register("troll_wood_chest_boat", properties -> new BoatItem(LilyAndJunoProjectModEntities.TROLL_WOOD_CHEST_BOAT.get(), properties.stacksTo(1)));
		TROLL_ORE_INGOT = register("troll_ore_ingot", TrollOreIngotItem::new);
		TROLL_ORE_ORE = block(LilyAndJunoProjectModBlocks.TROLL_ORE_ORE);
		TROLL_ORE_BLOCK = block(LilyAndJunoProjectModBlocks.TROLL_ORE_BLOCK);
		TROLL_ORE_PICKAXE = register("troll_ore_pickaxe", TrollOrePickaxeItem::new);
		TROLL_ORE_AXE = register("troll_ore_axe", TrollOreAxeItem::new);
		TROLL_ORE_SWORD = register("troll_ore_sword", TrollOreSwordItem::new);
		TROLL_ORE_SHOVEL = register("troll_ore_shovel", TrollOreShovelItem::new);
		TROLL_ORE_HOE = register("troll_ore_hoe", TrollOreHoeItem::new);
		TROLL_ORE_ARMOR_HELMET = register("troll_ore_armor_helmet", TrollOreArmorItem.Helmet::new);
		TROLL_ORE_ARMOR_CHESTPLATE = register("troll_ore_armor_chestplate", TrollOreArmorItem.Chestplate::new);
		TROLL_ORE_ARMOR_LEGGINGS = register("troll_ore_armor_leggings", TrollOreArmorItem.Leggings::new);
		TROLL_ORE_ARMOR_BOOTS = register("troll_ore_armor_boots", TrollOreArmorItem.Boots::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}

	private static DeferredItem<Item> doubleBlock(DeferredHolder<Block, Block> block) {
		return doubleBlock(block, new Item.Properties());
	}

	private static DeferredItem<Item> doubleBlock(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new DoubleHighBlockItem(block.get(), prop), () -> properties);
	}

	private static DeferredItem<Item> signBlock(DeferredHolder<Block, Block> block, DeferredHolder<Block, Block> wallBlock) {
		return signBlock(block, wallBlock, new Item.Properties());
	}

	private static DeferredItem<Item> signBlock(DeferredHolder<Block, Block> block, DeferredHolder<Block, Block> wallBlock, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new StandingAndWallBlockItem(block.get(), wallBlock.get(), Direction.DOWN, prop), () -> properties);
	}

	private static DeferredItem<Item> hangingSignBlock(DeferredHolder<Block, Block> block, DeferredHolder<Block, Block> wallBlock) {
		return hangingSignBlock(block, wallBlock, new Item.Properties());
	}

	private static DeferredItem<Item> hangingSignBlock(DeferredHolder<Block, Block> block, DeferredHolder<Block, Block> wallBlock, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new HangingSignItem(block.get(), wallBlock.get(), prop), () -> properties);
	}
}