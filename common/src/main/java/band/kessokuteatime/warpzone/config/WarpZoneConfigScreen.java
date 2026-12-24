package band.kessokuteatime.warpzone.config;

import band.kessokuteatime.warpzone.WarpZone;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class WarpZoneConfigScreen {
	private WarpZoneConfigScreen() {}

	public static Screen create(Screen parent) {
		WarpZoneConfig config = WarpZone.config();
		ConfigBuilder builder = ConfigBuilder.create()
			.setParentScreen(parent)
			.setTitle(Component.translatable("text.autoconfig.warpzone.title"));
		ConfigEntryBuilder entries = builder.entryBuilder();
		AtomicInteger multiplier = new AtomicInteger(config.fovMultiplierPercent());
		AtomicReference<List<String>> excluded = new AtomicReference<>(new ArrayList<>(config.excludedScreens()));
		builder.getOrCreateCategory(Component.translatable("text.autoconfig.warpzone.category.general"))
			.addEntry(entries.startIntSlider(Component.translatable("text.autoconfig.warpzone.option.fovMultiplier"), multiplier.get(), 50, 125)
				.setDefaultValue(83).setSaveConsumer(multiplier::set).build())
			.addEntry(entries.startStrList(Component.translatable("text.autoconfig.warpzone.option.excluded"), excluded.get())
				.setDefaultValue(List.of("ChatScreen", "DeathScreen")).setSaveConsumer(excluded::set).build());
		builder.setSavingRunnable(() -> config.update(multiplier.get(), excluded.get()));
		return builder.build();
	}
}
