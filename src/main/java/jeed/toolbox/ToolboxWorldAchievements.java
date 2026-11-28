package jeed.toolbox;

import net.minecraft.client.Minecraft;
import net.minecraft.client.option.GameSettings;
import net.minecraft.core.achievement.stat.StatsCounter;
import net.minecraft.core.world.World;
import net.minecraft.core.world.save.LevelStorage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ToolboxWorldAchievements {

	// load world achievements
	public static void doWorldAchievements() {

		Minecraft mc = Minecraft.getMinecraft();
		World world = mc.currentWorld;
		LevelStorage storage = world.getLevelStorage();
		String uuid = mc.thePlayer.uuid.toString();
		String saveDir = "null";

		if (mc.isMultiplayerWorld()) { // multiplayer
    		saveDir = GameSettings.LAST_SERVER.value + "_stats_" + uuid + "_unsent.dat";
		} else { // singleplayer
			saveDir = storage.getDataFile("").getParentFile().getParentFile().getName() + "_stats_" + uuid + "_unsent.dat";
		}

		mc.statsCounter.wipe("I want to delete all the saved stats"); // wipe out all the loaded stats
		System.out.println("Wiping stats from memory");

		// create directories and files
		try {
			Path dirPath = Paths.get("stats/" + uuid);
			Files.createDirectories(dirPath);

			Path originalStats = Paths.get("stats/stats_" + uuid + "_unsent.dat");
			Path worldStats = Paths.get("stats/" + uuid + "/" + saveDir);


			if (Files.exists(worldStats)) {
				Files.copy(worldStats, originalStats, StandardCopyOption.REPLACE_EXISTING); // copy over the saved worldStats if it exists
				mc.statsCounter = new StatsCounter(mc.session, mc.getMinecraftDir()); // load a fresh StatsCounter into memory

				System.out.println("Found and loaded stats file " + worldStats);
			} else {
				System.out.println("No stats file found, starting fresh");
			}

			mc.statsCounter.saveStats(); // save current stats from memory to file
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// deleting stats files
	public static void deleteWorldAchievements(String worldDir) {
		Minecraft mc = Minecraft.getMinecraft();
		String uuid = mc.session.uuid.toString();
		String saveDir = worldDir + "_stats_" + uuid + "_unsent.dat";

		try {
			Path worldStats = Paths.get("stats/" + uuid + "/" + saveDir);

			if (Files.exists(worldStats)) {
				Files.deleteIfExists(worldStats);
				System.out.println("Deleted stats file " + worldStats);
			} else {
				System.out.println("No stats file to delete");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
