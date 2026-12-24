package band.kessokuteatime.warpzone.mixin;

import band.kessokuteatime.warpzone.WarpZone;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
	@Inject(method = "setScreen", at = @At("RETURN"))
	private void warpzone$screenChanged(Screen screen, CallbackInfo ci) {
		WarpZone.screenChanged(((Gui) (Object) this).screen());
	}
}
