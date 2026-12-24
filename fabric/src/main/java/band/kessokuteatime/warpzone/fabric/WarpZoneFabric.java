package band.kessokuteatime.warpzone.fabric;

import band.kessokuteatime.warpzone.WarpZone;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class WarpZoneFabric implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		WarpZone.init(FabricLoader.getInstance().getConfigDir());
	}
}
