package otd.util;

import java.util.Locale;
import java.util.logging.Level;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.potion.PotionType;

public final class BukkitCompat {

	private BukkitCompat() {
	}

	public static Material findMaterial(String raw) {
		if (raw == null || raw.trim().isEmpty()) {
			return null;
		}

		String normalized = normalize(raw);
		Material material = Material.matchMaterial(normalized);
		if (material != null) {
			return material;
		}

		int namespaceSep = normalized.indexOf(':');
		if (namespaceSep >= 0 && namespaceSep + 1 < normalized.length()) {
			return Material.matchMaterial(normalized.substring(namespaceSep + 1));
		}

		return null;
	}

	public static Material parseMaterial(String raw, Material fallback, String context) {
		Material material = findMaterial(raw);
		if (material != null) {
			return material;
		}

		Logging.log(Level.WARNING,
				"[OTD] Unknown material '" + raw + "' (" + context + "), fallback: " + fallback.name());
		return fallback;
	}

	public static EntityType findEntityType(String raw) {
		if (raw == null || raw.trim().isEmpty()) {
			return null;
		}

		String lowercase = raw.trim().toLowerCase(Locale.ROOT);
		int lowercaseNamespaceSep = lowercase.indexOf(':');
		if (lowercaseNamespaceSep >= 0 && lowercaseNamespaceSep + 1 < lowercase.length()) {
			lowercase = lowercase.substring(lowercaseNamespaceSep + 1);
		}
		EntityType named = EntityType.fromName(lowercase);
		if (named != null) {
			return named;
		}

		String normalized = normalize(raw);
		int namespaceSep = normalized.indexOf(':');
		if (namespaceSep >= 0 && namespaceSep + 1 < normalized.length()) {
			normalized = normalized.substring(namespaceSep + 1);
		}
		try {
			return EntityType.valueOf(normalized);
		} catch (IllegalArgumentException ex) {
			for (EntityType type : EntityType.values()) {
				org.bukkit.NamespacedKey typeKey;
				try {
					typeKey = type.getKey();
				} catch (IllegalArgumentException ignored) {
					continue;
				}
				if (typeKey == null) {
					continue;
				}
				String key = typeKey.getKey().toUpperCase(Locale.ROOT).replace('-', '_');
				if (normalized.equals(key)) {
					return type;
				}
			}
		}

		return null;
	}

	public static EntityType parseEntityType(String raw, EntityType fallback, String context) {
		EntityType type = findEntityType(raw);
		if (type != null) {
			return type;
		}

		Logging.log(Level.WARNING,
				"[OTD] Unknown entity type '" + raw + "' (" + context + "), fallback: " + fallback.name());
		return fallback;
	}

	public static boolean isPotionType(String raw) {
		if (raw == null || raw.trim().isEmpty()) {
			return false;
		}

		String normalized = normalize(raw);
		int namespaceSep = normalized.indexOf(':');
		if (namespaceSep >= 0 && namespaceSep + 1 < normalized.length()) {
			normalized = normalized.substring(namespaceSep + 1);
		}

		for (PotionType potion : PotionType.values()) {
			if (potion.name().equals(normalized)) {
				return true;
			}
		}
		return false;
	}

	private static String normalize(String value) {
		String normalized = value.trim().toUpperCase(Locale.ROOT);
		normalized = normalized.replace(' ', '_').replace('-', '_');
		return normalized;
	}
}
