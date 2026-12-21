package com.avatarmenu.render;

import com.avatarmenu.AvatarMenuClient;
import com.avatarmenu.ModState;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

/** Draws the horns / Korblox leg on top of YOUR player only. */
public class AvatarOverlayLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
	private static final Identifier TEX = Identifier.fromNamespaceAndPath(AvatarMenuClient.MOD_ID, "textures/entity/avatar_overlay.png");
	private static final Identifier GLOW = Identifier.fromNamespaceAndPath(AvatarMenuClient.MOD_ID, "textures/entity/avatar_overlay_glow.png");
	private static final int FULL_BRIGHT = 0xF000F0;

	private final AvatarOverlayModel model = new AvatarOverlayModel(AvatarOverlayModel.createLayer().bakeRoot());

	public AvatarOverlayLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
		super(parent);
	}

	public static boolean isLocal(AvatarRenderState state) {
		LocalPlayer p = Minecraft.getInstance().player;
		return p != null && state.id == p.getId();
	}

	@Override
	public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light, AvatarRenderState state, float yRot, float xRot) {
		if (!isLocal(state) || (!ModState.headless && !ModState.korblox)) return;

		// normal lit pass
		collector.order(1).submitModel(model, state, poseStack, RenderTypes.armorCutoutNoCull(TEX), light,
				OverlayTexture.NO_OVERLAY, 0, null);

		// glowing pass (fullbright, pulsing)
		int v = (int) (170 + 85 * Math.sin(state.ageInTicks * 0.12));
		int tint = 0xFF000000 | (v << 16) | (v << 8) | v;
		collector.order(2).submitModel(model, state, poseStack, RenderTypes.armorCutoutNoCull(GLOW), FULL_BRIGHT,
				OverlayTexture.NO_OVERLAY, tint, null, 0, null);
	}
}
