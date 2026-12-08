package net.mcreator.lilyandjunoproject.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.SoundType;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModWoodTypes;

public class TrollWoodSignBlock extends StandingSignBlock {
	public TrollWoodSignBlock(BlockBehaviour.Properties properties) {
		super(LilyAndJunoProjectModWoodTypes.TROLL_WOOD_SIGN_WOOD_TYPE, properties.sound(SoundType.WOOD).strength(1f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}