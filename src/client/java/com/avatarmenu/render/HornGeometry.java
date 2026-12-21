package com.avatarmenu.render;

/** Shared horn shape numbers (model pixels) used by the model and the particle effects. */
public final class HornGeometry {
	public static final float BASE_X = 3.0f;
	public static final float BASE_Y = -8.5f;   // model Y is "down", so negative = above the neck
	public static final float SEG_LEN = 2.0f;
	/** Roll added at each segment; curves out, then back in at the tip. */
	public static final float[] ROLL_STEP = {0.65f, 0.25f, -0.20f, -0.45f, -0.55f, -0.50f};

	private HornGeometry() {}

	/** @return {sideways px from center, px above the neck} of one horn tip */
	public static float[] tip() {
		float angle = 0, x = BASE_X, up = -BASE_Y;
		for (float step : ROLL_STEP) {
			angle += step;
			x += (float) Math.sin(angle) * SEG_LEN;
			up += (float) Math.cos(angle) * SEG_LEN;
		}
		return new float[] {x, up};
	}
}
