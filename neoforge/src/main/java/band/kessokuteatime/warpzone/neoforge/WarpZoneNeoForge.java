package band.kessokuteatime.warpzone.neoforge;

import band.kessokuteatime.warpzone.WarpZone;
import band.kessokuteatime.warpzone.config.WarpZoneConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = WarpZone.ID, dist = Dist.CLIENT)
public final class WarpZoneNeoForge {
	public WarpZoneNeoForge(ModContainer container) {
		WarpZone.init(FMLPaths.CONFIGDIR.get());
		container.registerExtensionPoint(IConfigScreenFactory.class, (ignored, parent) -> WarpZoneConfigScreen.create(parent));
	}
}
