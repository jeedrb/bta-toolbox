package jeed.toolbox.mixin;

import jeed.toolbox.ToolboxOptions;
import jeed.toolbox.ToolboxWorldAchievements;
import net.minecraft.client.gui.Screen;
import net.minecraft.client.gui.paged.Page;
import net.minecraft.client.gui.paged.PageRegistry;
import net.minecraft.client.gui.paged.ScreenPaged;
import net.minecraft.client.gui.server.ScreenSelectServer;
import net.minecraft.client.gui.server.ServerEntry;
import net.minecraft.client.gui.server.ServerManager;
import net.minecraft.core.net.ServerAddress;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenSelectServer.class)
public class ScreenSelectServerMixin extends ScreenPaged {

	@Shadow
	@Final
	@NotNull
	public static Page PAGE_HISTORY;

	public ScreenSelectServerMixin(@Nullable Screen parent, @NotNull PageRegistry pageRegistry, @Nullable Page selectedPage, @NotNull String titleTranslationKey, @NotNull String @NotNull [] buttonTranslationKeys) {
		super(parent, pageRegistry, selectedPage, titleTranslationKey, buttonTranslationKeys);
	}

	@Inject(
		method = "deleteEntry",
		at = @At("HEAD")
	)
	private void deleteWorldAchievements(ServerEntry entry, CallbackInfo ci) {
		if (this.selectedPage == PAGE_HISTORY && ToolboxOptions.worldAchievements.value && ToolboxOptions.deleteWorldAchievements.value) { // if BOTH options are enabled
			System.out.println("bye " + entry.getServerAddress().toString().replace(":", "_"));
			ToolboxWorldAchievements.deleteWorldAchievements(entry.getServerAddress().toString().replace(":", "_"));
		}
	}
}
