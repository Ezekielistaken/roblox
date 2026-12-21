package com.avatarmenu;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

public class AvatarMenuScreen extends Screen {
	private static final int PW = 240, PH = 150;
	private Button korblox, headless, animations;

	public AvatarMenuScreen() {
		super(Component.literal("Avatar Menu"));
	}

	@Override
	protected void init() {
		int px = (this.width - PW) / 2, py = (this.height - PH) / 2;
		// the two middle buttons
		korblox = addRenderableWidget(Button.builder(label("Korblox", ModState.korblox), b -> {
			ModState.korblox = !ModState.korblox;
			ModState.save();
			refresh();
		}).pos(px + 16, py + 52).size(100, 24).build());
		headless = addRenderableWidget(Button.builder(label("Headless", ModState.headless), b -> {
			ModState.headless = !ModState.headless;
			ModState.save();
			refresh();
		}).pos(px + 124, py + 52).size(100, 24).build());
		// animations button
		animations = addRenderableWidget(Button.builder(label("Animations", ModState.animations), b -> {
			ModState.animations = !ModState.animations;
			ModState.save();
			refresh();
		}).pos(px + 16, py + 90).size(208, 24).build());
	}

	private void refresh() {
		korblox.setMessage(label("Korblox", ModState.korblox));
		headless.setMessage(label("Headless", ModState.headless));
		animations.setMessage(label("Animations", ModState.animations));
	}

	private static Component label(String name, boolean on) {
		return Component.literal(name + ": ").append(
				on ? Component.literal("ON").withStyle(ChatFormatting.GREEN)
				   : Component.literal("OFF").withStyle(ChatFormatting.RED));
	}

	@Override
	public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
		int px = (this.width - PW) / 2, py = (this.height - PH) / 2;
		g.fill(px + 3, py + 3, px + PW + 3, py + PH + 3, 0x66000000);       // shadow
		g.fill(px - 2, py - 2, px + PW + 2, py + PH + 2, 0xFFB5853A);       // brass border
		g.fill(px, py, px + PW, py + PH, 0xF0121428);                       // midnight panel
		g.fill(px + 12, py + 28, px + PW - 12, py + 29, 0xFFB5853A);        // divider
		center(g, Component.literal("Avatar Menu"), px + PW / 2, py + 11, 0xFFE8C170);
		center(g, Component.literal("Right Shift to close"), px + PW / 2, py + PH - 16, 0xFF8890A8);
		super.render(g, mouseX, mouseY, delta);
	}

	private void center(GuiGraphics g, Component text, int cx, int y, int color) {
		g.drawString(this.font, text, cx - this.font.width(text) / 2, y, color);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		InputConstants.Key bound = KeyBindingHelper.getBoundKeyOf(AvatarMenuClient.OPEN_KEY);
		if (event.key() == bound.getValue()) {
			this.onClose();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}
}
