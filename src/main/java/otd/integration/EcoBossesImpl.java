package otd.integration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import forge_sandbox.team.cqr.cqrepoured.boss.CastleKing;
import forge_sandbox.twilightforest.structures.lichtower.boss.Lich;

public class EcoBossesImpl {
	private static boolean ready = false;

	public static boolean isEcoBossesReady() {
		return ready;
	}

	public static void enable() {
		try {
			if (Class.forName("com.willfp.ecobosses.EcoBossesPlugin") != null) {
				Bukkit.getLogger().info("Loading EcoBosses support ...");
				EcoBossesImpl.inst = new EcoBossesOTDImpl();
				ready = true;
			}
		} catch (RuntimeException e) {
			Bukkit.getLogger().warning("[OTD] Failed to enable EcoBosses support: " + e.getMessage());
			ready = false;
		} catch (ClassNotFoundException e) {
			ready = false;
		}
	}

	public static EcoBossesOTDImpl inst = null;

	public static boolean lichBossReady() {
		if (inst != null) {
			return inst.isMobExist(OTD_LICH);
		}
		return false;
	}

	public static void spawnLich(Location loc) {
		if (inst != null) {
			Entity e = inst.spawnMob(OTD_LICH, loc);
			if (e != null)
				Lich.setBossTag(e);
		}
	}

	public static boolean kingCastleBossReady() {
		if (inst != null) {
			return inst.isMobExist(OTD_CASTLE_KING);
		}
		return false;
	}

	public static void spawnCastleKing(Location loc) {
		if (inst != null) {
			Entity e = inst.spawnMob(OTD_CASTLE_KING, loc);
			if (e != null)
				CastleKing.setBossTag(e);
		}
	}

	public static void spawnSmallBoss(Location loc, Random rand) {
		if (inst != null) {
			List<String> mobs = new ArrayList<>();
			for (String mob : inst.getMobNames()) {
				if (mob.startsWith(OTD_SMALL_BOSS)) {
					mobs.add(mob);
				}
			}
			if (mobs.isEmpty())
				return;
			String mob = mobs.get(rand.nextInt(mobs.size()));
			inst.spawnMob(mob, loc);
		}
	}

	public static interface BossOTD {
		public Set<String> getMobNames();

		public Entity spawnMob(String type, Location loc);

		public boolean isMobExist(String type);
	}

	public final static String OTD_LICH = "otd_lich_boss";
	public final static String OTD_CASTLE_KING = "otd_castle_king";
	public final static String OTD_SMALL_BOSS = "otd_small_boss_";

	public static class EcoBossesOTDImpl implements BossOTD {
		private final Class<?> bossesClass;

		public EcoBossesOTDImpl() {
			try {
				bossesClass = Class.forName("com.willfp.ecobosses.bosses.Bosses");
			} catch (ClassNotFoundException e) {
				throw new IllegalStateException("EcoBosses API not found", e);
			}
		}

		public Set<String> getMobNames() {
			Set<String> res = new HashSet<>();
			for (Object boss : values()) {
				try {
					String id = (String) boss.getClass().getMethod("getID").invoke(boss);
					res.add(id);
				} catch (ReflectiveOperationException e) {
					Bukkit.getLogger().warning("[OTD] Failed to read EcoBoss ID: " + e.getMessage());
				}
			}
			return res;
		}

		public Entity spawnMob(String type, Location loc) {
			Object boss = getById(type);
			if (boss != null) {
				try {
					Object livingEcoBoss = boss.getClass().getMethod("spawn", Location.class).invoke(boss, loc);
					if (livingEcoBoss == null) {
						return null;
					}
					Object entity = livingEcoBoss.getClass().getMethod("getEntity").invoke(livingEcoBoss);
					return entity instanceof Entity ? (Entity) entity : null;
				} catch (ReflectiveOperationException e) {
					Bukkit.getLogger().warning("[OTD] Failed to spawn EcoBoss '" + type + "': " + e.getMessage());
				}
			}
			return null;
		}

		public boolean isMobExist(String type) {
			return getById(type) != null;
		}

		private Object[] values() {
			try {
				Object value = bossesClass.getMethod("values").invoke(null);
				if (value instanceof Object[]) {
					return (Object[]) value;
				}
			} catch (ReflectiveOperationException e) {
				Bukkit.getLogger().warning("[OTD] Failed to enumerate EcoBosses: " + e.getMessage());
			}
			return new Object[0];
		}

		private Object getById(String type) {
			try {
				return bossesClass.getMethod("getByID", String.class).invoke(null, type);
			} catch (ReflectiveOperationException e) {
				Bukkit.getLogger().warning("[OTD] Failed EcoBoss lookup '" + type + "': " + e.getMessage());
				return null;
			}
		}
	}
}
