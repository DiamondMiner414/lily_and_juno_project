package net.mcreator.lilyandjunoproject.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class TrollOreSwordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 10, 2f, 0, 1, TagKey.create(Registries.ITEM, Identifier.parse("lily_and_juno_project:troll_ore_sword_repair_items")));

	public TrollOreSwordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 0f, -4f));
	}
}