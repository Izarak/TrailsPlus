package me.izarak.trailsPlus.events;

import me.izarak.trailsPlus.TrailsPlus;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;

public class SlayEffectEvents implements Listener {

    final TrailsPlus main;

    public SlayEffectEvents(TrailsPlus main) {
        this.main = main;
    }

    @EventHandler (priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDamaged(EntityDamageByEntityEvent e) {
        Player attacker;
        if (e.getDamager() instanceof Projectile projectile) {
            if (projectile.getShooter() instanceof Player) {
                attacker = (Player) projectile.getShooter();
            } else
                return;
        } else if (e.getDamager() instanceof Player)
            attacker = (Player) e.getDamager();
        else
            return;
        if (!(e.getEntity() instanceof LivingEntity entity))
            return;
        if (entity.getHealth() - e.getFinalDamage() > 0)
            return;
        main.getSlayEffects(attacker.getUniqueId()).forEach(effect -> effect.getAction().onEntityDamaged(main, e));
    }

    @EventHandler (priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerDeath(EntityDamageByEntityEvent e) {
        if (!(e.getEntity() instanceof Player player))
            return;
        if (player.getHealth() - e.getFinalDamage() > 0)
            return;
        main.getDeathEffects(player.getUniqueId()).forEach(effect -> effect.getAction().onEntityDamaged(main, e));
    }

}
