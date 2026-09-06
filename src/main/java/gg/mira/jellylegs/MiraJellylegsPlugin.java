package gg.mira.jellylegs;

import com.mira.core.api.MiraCore;
import com.mira.core.api.MiraCoreProvider;
import org.bukkit.command.*;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.util.*;

public final class MiraJellylegsPlugin extends JavaPlugin implements Listener, CommandExecutor {
    private final Set<UUID> enabled = new HashSet<>();
    private File dataFile;
    private MiraCore core;

    @Override
    public void onEnable() {
        core = MiraCoreProvider.require();
        dataFile = new File(getDataFolder(), "players.yml");
        load();
        getServer().getPluginManager().registerEvents(this, this);

        PluginCommand command = getCommand("jellylegs");
        if (command == null) throw new IllegalStateException("jellylegs command missing");
        command.setExecutor(this);
        core.modules().register(this, "MiraJellylegs");
    }

    @Override
    public void onDisable() {
        save();
        if (core != null) core.modules().unregister(this);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            core.messages().send(sender, "&cPlayers only.");
            return true;
        }
        UUID id = player.getUniqueId();
        boolean nowEnabled;
        if (enabled.remove(id)) {
            nowEnabled = false;
        } else {
            enabled.add(id);
            nowEnabled = true;
        }
        save();
        core.messages().send(player, nowEnabled
                ? "&aJelly Legs enabled. &7You will not take fall damage anywhere."
                : "&7Jelly Legs disabled. &fNormal fall damage restored.");
        return true;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.FALL) return;
        if (enabled.contains(player.getUniqueId())) event.setCancelled(true);
    }

    private void load() {
        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(dataFile);
        for (String raw : yaml.getStringList("enabled")) {
            try { enabled.add(UUID.fromString(raw)); }
            catch (IllegalArgumentException ignored) { }
        }
    }

    private void save() {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("enabled", enabled.stream().map(UUID::toString).sorted().toList());
        try {
            getDataFolder().mkdirs();
            yaml.save(dataFile);
        } catch (IOException ex) {
            getLogger().severe("Could not save players.yml: " + ex.getMessage());
        }
    }
}
