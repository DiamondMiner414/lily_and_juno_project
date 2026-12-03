/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.lilyandjunoproject.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.lilyandjunoproject.LilyAndJunoProjectMod;

@EventBusSubscriber
public class LilyAndJunoProjectModAttributes {
	public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, LilyAndJunoProjectMod.MODID);
	public static final DeferredHolder<Attribute, Attribute> POPUP_SEEN = REGISTRY.register("popup_seen",
			() -> new RangedAttribute("attribute.lily_and_juno_project.popup_seen", 0d, 0d, 1d).setSyncable(true).setSentiment(Attribute.Sentiment.NEGATIVE));

	@SubscribeEvent
	public static void addAttributes(EntityAttributeModificationEvent event) {
		event.add(EntityTypes.PLAYER, POPUP_SEEN);
	}
}