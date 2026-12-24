package band.kessokuteatime.warpzone.config;

import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.Set;

public final class WarpZoneConfig {
	private static final String VANILLA_SCREEN_PACKAGE = "net.minecraft.client.gui.screens.";
	private final Path path;
	private int fovMultiplier;
	private final Set<String> excludedScreens;

	private WarpZoneConfig(Path path, int fovMultiplier, Set<String> excludedScreens) {
		this.path = path;
		this.fovMultiplier = Math.clamp(fovMultiplier, 50, 125);
		this.excludedScreens = excludedScreens;
	}

	public static WarpZoneConfig load(Path path) {
		Properties properties = new Properties();
		if (Files.isRegularFile(path)) {
			try (Reader reader = Files.newBufferedReader(path)) { properties.load(reader); }
			catch (IOException exception) { throw new IllegalStateException("Unable to read Warp Zone config", exception); }
		}
		int multiplier;
		try { multiplier = Integer.parseInt(properties.getProperty("fovMultiplier", "83")); }
		catch (NumberFormatException ignored) { multiplier = 83; }
		String defaults = ChatScreen.class.getSimpleName() + "," + DeathScreen.class.getSimpleName();
		Set<String> excluded = new LinkedHashSet<>(Arrays.stream(properties.getProperty("excludedScreens", defaults).split(","))
			.map(String::trim).filter(value -> !value.isEmpty()).toList());
		WarpZoneConfig config = new WarpZoneConfig(path, multiplier, excluded);
		if (!Files.isRegularFile(path)) config.save();
		return config;
	}

	public double fovMultiplier() { return fovMultiplier / 100.0; }
	public int fovMultiplierPercent() { return fovMultiplier; }
	public Set<String> excludedScreens() { return Set.copyOf(excludedScreens); }

	public boolean isExcludedScreen(Class<? extends Screen> type) {
		String name = type.getName();
		return excludedScreens.stream().anyMatch(excluded ->
			name.equals(excluded) || (name.startsWith(VANILLA_SCREEN_PACKAGE) && type.getSimpleName().equals(excluded)));
	}

	public void update(int multiplier, Iterable<String> excluded) {
		fovMultiplier = Math.clamp(multiplier, 50, 125);
		excludedScreens.clear();
		excluded.forEach(value -> { if (!value.isBlank()) excludedScreens.add(value.trim()); });
		save();
	}

	private void save() {
		Properties properties = new Properties();
		properties.setProperty("fovMultiplier", Integer.toString(fovMultiplier));
		properties.setProperty("excludedScreens", String.join(",", excludedScreens));
		try {
			Files.createDirectories(path.getParent());
			try (Writer writer = Files.newBufferedWriter(path)) { properties.store(writer, "Warp Zone"); }
		} catch (IOException exception) { throw new IllegalStateException("Unable to save Warp Zone config", exception); }
	}
}
