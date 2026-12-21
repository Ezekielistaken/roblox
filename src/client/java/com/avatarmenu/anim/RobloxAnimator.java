package com.avatarmenu.anim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;

/** Roblox-style poses: wide stiff walk swing, jump/fall "arms up/out", ladder climb. */
public final class RobloxAnimator {
	private static long lastNs;
	private static float air, fall, climb, climbPhase;

	private RobloxAnimator() {}

	public static void apply(HumanoidModel<?> m, AvatarRenderState s) {
		LocalPlayer p = Minecraft.getInstance().player;
		if (p == null) return;
		if (p.isPassenger() || p.isFallFlying() || p.isSwimming() || p.isSleeping() || p.isDeadOrDying() || p.isCrouching()) return;

		updateBlends(p);

		boolean armsFree = !p.isUsingItem() && !p.swinging;
		float amp = Math.min(1f, s.walkAnimationSpeed);
		float ph = s.walkAnimationPos * 0.6662f * 1.15f;
		float swing = Mth.cos(ph) * 1.15f * amp;

		// ground walk / run
		float walkW = (1f - air) * (1f - climb) * Mth.clamp(amp * 4f, 0f, 1f);
		m.rightLeg.xRot = Mth.lerp(walkW, m.rightLeg.xRot, swing);
		m.leftLeg.xRot = Mth.lerp(walkW, m.leftLeg.xRot, -swing);
		if (armsFree) {
			m.rightArm.xRot = Mth.lerp(walkW, m.rightArm.xRot, -swing * 0.95f);
			m.leftArm.xRot = Mth.lerp(walkW, m.leftArm.xRot, swing * 0.95f);
			m.rightArm.zRot += walkW * 0.07f;
			m.leftArm.zRot -= walkW * 0.07f;
		}

		// jump / fall: arms up, then flung out wide while falling; legs apart
		float airW = air * (1f - climb);
		if (armsFree) {
			float pitch = Mth.lerp(fall, -2.5f, -0.5f);
			float roll = Mth.lerp(fall, 0.35f, 1.3f);
			m.rightArm.xRot = Mth.lerp(airW, m.rightArm.xRot, pitch);
			m.leftArm.xRot = Mth.lerp(airW, m.leftArm.xRot, pitch);
			m.rightArm.zRot = Mth.lerp(airW, m.rightArm.zRot, roll);
			m.leftArm.zRot = Mth.lerp(airW, m.leftArm.zRot, -roll);
		}
		m.rightLeg.xRot = Mth.lerp(airW, m.rightLeg.xRot, 0.35f);
		m.leftLeg.xRot = Mth.lerp(airW, m.leftLeg.xRot, -0.25f);
		m.rightLeg.zRot = Mth.lerp(airW, m.rightLeg.zRot, 0.14f);
		m.leftLeg.zRot = Mth.lerp(airW, m.leftLeg.zRot, -0.14f);

		// ladder / vine climb: arms reach overhead alternately
		if (climb > 0.01f) {
			float sn = Mth.sin(climbPhase);
			if (armsFree) {
				m.rightArm.xRot = Mth.lerp(climb, m.rightArm.xRot, -2.5f + sn * 0.5f);
				m.leftArm.xRot = Mth.lerp(climb, m.leftArm.xRot, -2.5f - sn * 0.5f);
				m.rightArm.zRot = Mth.lerp(climb, m.rightArm.zRot, 0.15f);
				m.leftArm.zRot = Mth.lerp(climb, m.leftArm.zRot, -0.15f);
			}
			m.rightLeg.xRot = Mth.lerp(climb, m.rightLeg.xRot, -sn * 0.7f);
			m.leftLeg.xRot = Mth.lerp(climb, m.leftLeg.xRot, sn * 0.7f);
		}
	}

	/** Smooths the pose blends once per rendered frame (setupAnim is called several times per frame). */
	private static void updateBlends(LocalPlayer p) {
		long now = System.nanoTime();
		float dt = (now - lastNs) / 1.0e9f;
		if (dt <= 0.001f) return;
		dt = Math.min(dt, 0.1f);
		lastNs = now;

		boolean climbing = p.onClimbable() && !p.onGround();
		boolean inAir = !p.onGround() && !p.isInWater() && !p.onClimbable() && !p.getAbilities().flying;
		float vy = (float) p.getDeltaMovement().y;
		float k = 1f - (float) Math.exp(-dt * 14f);
		air += ((inAir ? 1f : 0f) - air) * k;
		climb += ((climbing ? 1f : 0f) - climb) * k;
		fall += ((vy < -0.1f ? 1f : 0f) - fall) * k;
		if (climbing) climbPhase += vy * 20f * dt * 5f;
	}
}
