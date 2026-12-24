package band.kessokuteatime.warpzone.fabric;

import band.kessokuteatime.warpzone.config.WarpZoneConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public final class WarpZoneModMenu implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return WarpZoneConfigScreen::create;
	}
}
