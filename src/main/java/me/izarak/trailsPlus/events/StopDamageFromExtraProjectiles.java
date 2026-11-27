package me.izarak.trailsPlus.events;

import me.izarak.trailsPlus.TrailsPlus;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class StopDamageFromExtraProjectiles implements Listener {

    final TrailsPlus main;

    public StopDamageFromExtraProjectiles(TrailsPlus main) {
        this.main = main;
    }

    @EventHandler (priority = EventPriority.LOWEST)
    public void onExtraProjectileHit(ProjectileHitEvent e) {
        PersistentDataContainer pdc = e.getEntity().getPersistentDataContainer();
        if (!pdc.has(main.getPluginKeys().getIgnoreDamage(), PersistentDataType.BOOLEAN))
            return;
        e.setCancelled(pdc.get(main.getPluginKeys().getIgnoreDamage(), PersistentDataType.BOOLEAN));
    }

}
