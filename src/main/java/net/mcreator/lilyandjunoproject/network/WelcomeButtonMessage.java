package net.mcreator.lilyandjunoproject.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.mcreator.lilyandjunoproject.procedures.WelcomePopupBeginButtonProcedure;
import net.mcreator.lilyandjunoproject.LilyAndJunoProjectMod;

@EventBusSubscriber
public record WelcomeButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {
	public static final Type<WelcomeButtonMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(LilyAndJunoProjectMod.MODID, "welcome_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, WelcomeButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, WelcomeButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new WelcomeButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));

	@Override
	public Type<WelcomeButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final WelcomeButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(x), SectionPos.blockToSectionCoord(z)))
			return;
		if (buttonID == 0) {

			WelcomePopupBeginButtonProcedure.execute(world, entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		LilyAndJunoProjectMod.addNetworkMessage(WelcomeButtonMessage.TYPE, WelcomeButtonMessage.STREAM_CODEC, WelcomeButtonMessage::handleData);
	}
}