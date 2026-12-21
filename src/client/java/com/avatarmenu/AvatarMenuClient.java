package com.avatarmenu;

import org.lwjgl.glfw.GLFW;

import com.avatarmenu.effects.HornEffects;
import com.avatarmenu.render.AvatarOverlayLayer;
import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.resources.Identifier;

public class AvatarMenuClient implements ClientModInitializer {
	public static final String MOD_ID = "avatarmenu";
	public static KeyMapping OPEN_KEY;

	@Override
	@SuppressWarnings({"rawtypes", "unchecked"})
	public void onInitializeClient() {
		ModState.load();

		KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));
		OPEN_KEY = KeyBindingHelper.registerKeyBinding(
				new KeyMapping("key.avatarmenu.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (OPEN_KEY.consumeClick()) {
				if (client.screen == null && client.player != null) {
					client.setScreen(new AvatarMenuScreen());
				}
			}
			HornEffects.tick(client);
		});

		LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
			if (renderer instanceof AvatarRenderer) {
				helper.register(new AvatarOverlayLayer((AvatarRenderer) renderer));
			}
		});
	}
}
