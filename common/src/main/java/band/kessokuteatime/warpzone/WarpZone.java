package band.kessokuteatime.warpzone;

import band.kessokuteatime.warpzone.config.WarpZoneConfig;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public final class WarpZone {
	public static final String ID = "warpzone";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);
	private static final double RESPONSE = 1.0 / 1.85;
	private static WarpZoneConfig config;
	private static double fov = 1.0;
	private static double target = 1.0;
	private static long lastUpdate = Util.getNanos();

	private WarpZone() {}

	public static void init(Path configDirectory) {
		config = WarpZoneConfig.load(configDirectory.resolve(ID + ".properties"));
		fov = target = 1.0;
		lastUpdate = Util.getNanos();
	}

	private static void advance() {
		long now = Util.getNanos();
		double ticks = Math.clamp((now - lastUpdate) / 50_000_000.0, 0.0, 5.0);
		lastUpdate = now;
		fov += (target - fov) * (1.0 - Math.pow(1.0 - RESPONSE, ticks));
	}

	public static void screenChanged(Screen screen) {
		advance();
		target = screen != null && !config.isExcludedScreen(screen.getClass()) ? config.fovMultiplier() : 1.0;
	}

	public static float fov() {
		advance();
		return (float) fov;
	}
	public static WarpZoneConfig config() { return config; }
}
