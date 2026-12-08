package net.mcreator.lilyandjunoproject.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.SoundType;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModWoodTypes;
import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModBlocks;

public class TrollWoodWallHangingSignBlock extends WallHangingSignBlock {
	public TrollWoodWallHangingSignBlock(BlockBehaviour.Properties properties) {
		super(LilyAndJunoProjectModWoodTypes.TROLL_WOOD_HANGING_SIGN_WOOD_TYPE, properties.sound(SoundType.HANGING_SIGN).strength(1f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn()
				.overrideLootTable(LilyAndJunoProjectModBlocks.TROLL_WOOD_HANGING_SIGN.get().getLootTable()).overrideDescription(LilyAndJunoProjectModBlocks.TROLL_WOOD_HANGING_SIGN.get().getDescriptionId()));
	}
}