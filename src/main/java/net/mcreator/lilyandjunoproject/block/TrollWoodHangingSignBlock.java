package net.mcreator.lilyandjunoproject.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.CeilingHangingSignBlock;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModWoodTypes;

public class TrollWoodHangingSignBlock extends CeilingHangingSignBlock {
	public TrollWoodHangingSignBlock(BlockBehaviour.Properties properties) {
		super(LilyAndJunoProjectModWoodTypes.TROLL_WOOD_HANGING_SIGN_WOOD_TYPE, properties.sound(SoundType.HANGING_SIGN).strength(1f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn());
	}
}