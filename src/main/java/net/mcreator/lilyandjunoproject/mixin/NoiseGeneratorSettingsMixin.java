package net.mcreator.lilyandjunoproject.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements LilyAndJunoProjectModBiomes.LilyAndJunoProjectModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> lily_and_juno_project_dimensionTypeReference;
	@Unique
	private HolderGetter<MaterialRule> lily_and_juno_project_materialRuleLookup;

	@WrapMethod(method = "materialRule")
	public Holder<MaterialRule> materialRule(Operation<Holder<MaterialRule>> original) {
		Holder<MaterialRule> retval = original.call();
		if (this.lily_and_juno_project_dimensionTypeReference != null) {
			retval = Holder.direct(LilyAndJunoProjectModBiomes.adaptMaterialRule(retval.value(), this.lily_and_juno_project_dimensionTypeReference, this.lily_and_juno_project_materialRuleLookup));
		}
		return retval;
	}

	@Override
	public void setlily_and_juno_projectReferences(Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules) {
		this.lily_and_juno_project_dimensionTypeReference = dimensionType;
		this.lily_and_juno_project_materialRuleLookup = materialRules;
	}
}