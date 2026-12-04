package otd.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.bukkit.plugin.java.JavaPlugin;

public final class RegistryAudit {

	private static final Pattern MINECRAFT_ID = Pattern.compile("minecraft:[a-z0-9_]+");
	private static final Set<String> IGNORED_IDS = Set.of("minecraft:empty");

	private RegistryAudit() {
	}

	public static Result scanForgeSandbox(JavaPlugin plugin) {
		Path base = plugin.getDataFolder().toPath().resolve("forge_sandbox");
		return scanPaths(base);
	}

	public static Result scanPaths(Path... roots) {
		Result result = new Result();
		for (Path root : roots) {
			if (root == null || !Files.exists(root)) {
				continue;
			}
			scanRoot(root, result);
		}
		return result;
	}

	private static void scanRoot(Path root, Result result) {
		try {
			Files.walk(root).filter(Files::isRegularFile).filter(RegistryAudit::isSupportedFile).forEach(path -> {
				result.filesScanned++;
				scanFile(path, result);
			});
		} catch (IOException ex) {
			Logging.logError("[OTD] Registry audit failed on path: " + root + " (" + ex.getMessage() + ")");
		}
	}

	private static boolean isSupportedFile(Path path) {
		String name = path.getFileName().toString().toLowerCase();
		return name.endsWith(".json") || name.endsWith(".cfg");
	}

	private static void scanFile(Path path, Result result) {
		String content;
		try {
			content = Files.readString(path, StandardCharsets.UTF_8);
		} catch (IOException ex) {
			Logging.logError("[OTD] Unable to read file during registry audit: " + path + " (" + ex.getMessage() + ")");
			return;
		}

		Matcher matcher = MINECRAFT_ID.matcher(content);
		while (matcher.find()) {
			String id = matcher.group();
			if (IGNORED_IDS.contains(id)) {
				continue;
			}

			if (BukkitCompat.findMaterial(id) != null) {
				result.materialIds++;
				continue;
			}
			if (BukkitCompat.findEntityType(id) != null) {
				result.entityIds++;
				continue;
			}
			if (BukkitCompat.isPotionType(id)) {
				result.potionIds++;
				continue;
			}
			result.unknownIds.add(id);
		}
	}

	public static final class Result {
		private int filesScanned;
		private int materialIds;
		private int entityIds;
		private int potionIds;
		private final Set<String> unknownIds = new LinkedHashSet<>();

		public int getFilesScanned() {
			return filesScanned;
		}

		public int getMaterialIds() {
			return materialIds;
		}

		public int getEntityIds() {
			return entityIds;
		}

		public int getPotionIds() {
			return potionIds;
		}

		public Set<String> getUnknownIds() {
			return unknownIds;
		}

		public String summary() {
			return "files=" + filesScanned + ", materials=" + materialIds + ", entities=" + entityIds + ", potions="
					+ potionIds + ", unknown=" + unknownIds.size();
		}

		public List<String> unknownSample(int max) {
			List<String> sample = new ArrayList<>();
			for (String id : unknownIds) {
				sample.add(id);
				if (sample.size() >= max) {
					break;
				}
			}
			return sample;
		}
	}
}
