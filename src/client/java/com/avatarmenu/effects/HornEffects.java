package com.avatarmenu.effects;

import com.avatarmenu.ModState;
import com.avatarmenu.render.HornGeometry;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.particles.ParticleTypes;

/** Steam puffs + midnight sparkles from the horn tips (third person only). */
public final class HornEffects {
	private HornEffects() {}

	public static void tick(Minecraft mc) {
		LocalPlayer p = mc.player;
		ClientLevel level = mc.level;
		if (!ModState.headless || p == null || level == null) return;
		if (mc.options.getCameraType().isFirstPerson()) return;
		if (p.isSwimming() || p.isFallFlying() || p.isSleeping() || p.isSpectator()) return;

		float[] tip = HornGeometry.tip();
		int t = p.tickCount;
		for (int side = -1; side <= 1; side += 2) {
			if (t % 4 == 0) {
				double[] pos = world(p, side * tip[0], tip[1]);
				level.addParticle(ParticleTypes.CLOUD, pos[0], pos[1], pos[2], 0, 0.03, 0);
			}
			if (t % 2 == 0 && level.random.nextFloat() < 0.5f) {
				double[] pos = world(p, side * tip[0], tip[1]);
				level.addParticle(ParticleTypes.END_ROD, pos[0], pos[1], pos[2],
						(level.random.nextDouble() - 0.5) * 0.02, 0.02, (level.random.nextDouble() - 0.5) * 0.02);
			}
		}
		if (t % 3 == 0) { // purple crown shimmer
			double[] pos = world(p, (level.random.nextFloat() - 0.5f) * 9f, 9f);
			level.addParticle(ParticleTypes.PORTAL, pos[0], pos[1], pos[2], 0, 0.1, 0);
		}
	}

	/** Converts head-local model pixels (sideways, up) to a world position. */
	private static double[] world(LocalPlayer p, float sidePx, float upPx) {
		double s = 0.9375 / 16.0;
		double yaw = Math.toRadians(p.getYHeadRot());
		double pitch = Math.toRadians(p.getXRot());
		double lat = sidePx * s, up = upPx * s;
		double fwd = up * Math.sin(pitch);
		double upY = up * Math.cos(pitch);
		double neck = p.isCrouching() ? 1.15 : 1.406;
		double x = p.getX() + lat * Math.cos(yaw) + fwd * -Math.sin(yaw);
		double z = p.getZ() + lat * Math.sin(yaw) + fwd * Math.cos(yaw);
		return new double[] {x, p.getY() + neck + upY, z};
	}
}
