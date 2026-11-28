package jeed.toolbox.mixin;

import jeed.toolbox.ToolboxOptions;
import jeed.toolbox.ToolboxWorldAchievements;
import net.minecraft.client.gui.ScreenSelectWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenSelectWorld.class)
public abstract class ScreenSelectWorldMixin {

	@Shadow
	private boolean deleting;

	@Shadow
	protected abstract String getSaveFileName(int i);

	@Shadow
	private int selectedWorld;

	@Inject(
		method = "deleteWorld",
		at = @At("HEAD")
	)
	private void deleteWorldAchievements(boolean flag, int i, CallbackInfo ci) {
		if (this.deleting && ToolboxOptions.worldAchievements.value && ToolboxOptions.deleteWorldAchievements.value) {
			String worldDir = this.getSaveFileName(this.selectedWorld);
			ToolboxWorldAchievements.deleteWorldAchievements(worldDir);
		}
	}
}
