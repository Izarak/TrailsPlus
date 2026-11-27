package me.izarak.trailsPlus;

import org.bukkit.NamespacedKey;

public class PluginKeys {

    private final NamespacedKey ignoreDamage;

    public PluginKeys(TrailsPlus main) {
        ignoreDamage = new NamespacedKey(main, "trails_plus_extra_projectile");
    }

    public NamespacedKey getIgnoreDamage() {
        return ignoreDamage;
    }
}
