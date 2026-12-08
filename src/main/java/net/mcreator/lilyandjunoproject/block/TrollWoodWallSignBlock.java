package net.mcreator.lilyandjunoproject.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.SoundType;

import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModWoodTypes;
import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModBlocks;

public class TrollWoodWallSignBlock extends WallSignBlock {
	public TrollWoodWallSignBlock(BlockBehaviour.Properties properties) {
		super(LilyAndJunoProjectModWoodTypes.TROLL_WOOD_SIGN_WOOD_TYPE, properties.sound(SoundType.WOOD).strength(1f).noCollision().ignitedByLava().instrument(NoteBlockInstrument.BASS).forceSolidOn()
				.overrideLootTable(LilyAndJunoProjectModBlocks.TROLL_WOOD_SIGN.get().getLootTable()).overrideDescription(LilyAndJunoProjectModBlocks.TROLL_WOOD_SIGN.get().getDescriptionId()));
	}
}