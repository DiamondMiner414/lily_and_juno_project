package net.mcreator.lilyandjunoproject.client.gui;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.lilyandjunoproject.world.inventory.WelcomeMenu;
import net.mcreator.lilyandjunoproject.network.WelcomeButtonMessage;
import net.mcreator.lilyandjunoproject.init.LilyAndJunoProjectModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class WelcomeScreen extends AbstractContainerScreen<WelcomeMenu> implements LilyAndJunoProjectModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_lets_go;
	private static final Identifier BACKGROUND = Identifier.parse("lily_and_juno_project:textures/screens/welcome.png");

	public WelcomeScreen(WelcomeMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 176, 166);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public boolean isPauseScreen() {
		return true;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.lily_and_juno_project.welcome.label_welcome_to_our_mod"), 39, 21, -14474461, false);
		guiGraphics.text(this.font, Component.translatable("gui.lily_and_juno_project.welcome.label_we_hope_youll_have_fun"), 28, 45, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.lily_and_juno_project.welcome.label_empty"), 82, 67, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_lets_go = Button.builder(Component.translatable("gui.lily_and_juno_project.welcome.button_lets_go"), e -> {
			int x = WelcomeScreen.this.x;
			int y = WelcomeScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new WelcomeButtonMessage(0, x, y, z));
				WelcomeButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 51, this.topPos + 119, 70, 20).build();
		this.addRenderableWidget(button_lets_go);
	}
}