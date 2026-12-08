/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.lilyandjunoproject.entity.TrollWoodChestBoatEntity;
import net.mcreator.lilyandjunoproject.entity.TrollWoodBoatEntity;
import net.mcreator.lilyandjunoproject.LilyAndJunoProjectMod;

public class LilyAndJunoProjectModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, LilyAndJunoProjectMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<TrollWoodBoatEntity>> TROLL_WOOD_BOAT = register("troll_wood_boat",
			EntityType.Builder.<TrollWoodBoatEntity>of(TrollWoodBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<TrollWoodChestBoatEntity>> TROLL_WOOD_CHEST_BOAT = register("troll_wood_chest_boat",
			EntityType.Builder.<TrollWoodChestBoatEntity>of(TrollWoodChestBoatEntity::new, MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(LilyAndJunoProjectMod.MODID, registryname))));
	}
}