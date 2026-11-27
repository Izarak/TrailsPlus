package me.izarak.trailsPlus.trails.projectile;

import me.izarak.trailsPlus.TrailsPlus;
import me.izarak.trailsPlus.trails.IProjectileTrailAction;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Snowball;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.concurrent.ThreadLocalRandom;

public class JackoLanternExplosion implements IProjectileTrailAction {

    ItemStack item = new ItemStack(Material.JACK_O_LANTERN);

    public JackoLanternExplosion() {
        ItemMeta meta = item.getItemMeta();
        meta.setItemModel(NamespacedKey.minecraft("jack_o_lantern_snowball_block"));
        item.setItemMeta(meta);
    }

    final double particleRadius = .75;

    final Particle.DustOptions blackDustOptions = new Particle.DustOptions(Color.BLACK, 1f),
            orangeDustOptions = new Particle.DustOptions(Color.ORANGE, 1f);

    @Override
    public void onProjectileHit(TrailsPlus main, ProjectileHitEvent e) {
        Projectile projectile = e.getEntity();

        projectile.getWorld().spawnParticle(Particle.DUST, projectile.getLocation(), 20, particleRadius, particleRadius, particleRadius, 1, orangeDustOptions);
        projectile.getWorld().spawnParticle(Particle.DUST, projectile.getLocation(), 20, particleRadius, particleRadius, particleRadius, 1, blackDustOptions);

        for (int i = 0; i < 15; i++) {
            Snowball pumpkin = projectile.getWorld().spawn(projectile.getLocation(), Snowball.class, snowball -> {
                Vector velocity = Vector.getRandom();
                if (ThreadLocalRandom.current().nextBoolean())
                    velocity.setX(-velocity.getX());
                if (ThreadLocalRandom.current().nextBoolean())
                    velocity.setY(-velocity.getY());
                if (ThreadLocalRandom.current().nextBoolean())
                    velocity.setZ(-velocity.getZ());
                snowball.setItem(item);
                snowball.setVelocity(velocity);
                snowball.getPersistentDataContainer().set(main.getPluginKeys().getIgnoreDamage(), PersistentDataType.BOOLEAN, true);
            });

            new BukkitRunnable() {
                public void run() {
                    if (!pumpkin.isValid()) {
                        cancel();
                        return;
                    }
                    pumpkin.getWorld().spawnParticle(Particle.DUST, pumpkin.getLocation(), 1, ThreadLocalRandom.current().nextBoolean() ? orangeDustOptions : blackDustOptions);
                }
            }.runTaskTimer(main, 0, 1);
        }
    }

    @Override
    public void displayTrail(TrailsPlus main, Player player) {
    }
}
