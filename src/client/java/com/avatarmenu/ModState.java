package com.avatarmenu;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;

/** Toggle state, saved to config/avatarmenu.properties. */
public final class ModState {
	public static boolean korblox, headless, animations;
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("avatarmenu.properties");

	private ModState() {}

	public static void load() {
		Properties p = new Properties();
		try (InputStream in = Files.newInputStream(FILE)) {
			p.load(in);
		} catch (IOException e) {
			return;
		}
		korblox = Boolean.parseBoolean(p.getProperty("korblox", "false"));
		headless = Boolean.parseBoolean(p.getProperty("headless", "false"));
		animations = Boolean.parseBoolean(p.getProperty("animations", "false"));
	}

	public static void save() {
		Properties p = new Properties();
		p.setProperty("korblox", Boolean.toString(korblox));
		p.setProperty("headless", Boolean.toString(headless));
		p.setProperty("animations", Boolean.toString(animations));
		try (OutputStream out = Files.newOutputStream(FILE)) {
			p.store(out, "Avatar Menu");
		} catch (IOException ignored) {
		}
	}
}
