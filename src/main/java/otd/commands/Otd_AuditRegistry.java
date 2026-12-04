package otd.commands;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

import otd.Main;
import otd.util.RegistryAudit;

public class Otd_AuditRegistry implements TabExecutor {
	@Override
	public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
		return new ArrayList<>();
	}

	@Override
	public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
		if (!sender.hasPermission("oh_the_dungeons.audit")) {
			sender.sendMessage("[OTD] Missing permission: oh_the_dungeons.audit");
			return true;
		}

		RegistryAudit.Result result = RegistryAudit.scanForgeSandbox(Main.instance);
		sender.sendMessage("[OTD] Registry audit: " + result.summary());
		Bukkit.getLogger().log(Level.INFO, "[OTD] Registry audit: {0}", result.summary());

		List<String> unknown = result.unknownSample(20);
		if (!unknown.isEmpty()) {
			Bukkit.getLogger().log(Level.WARNING, "[OTD] Unknown minecraft IDs sample: {0}",
					String.join(", ", unknown));
			sender.sendMessage("[OTD] Unknown minecraft IDs sample logged (" + unknown.size() + " shown).");
		}
		return true;
	}
}
