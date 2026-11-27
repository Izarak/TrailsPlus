package me.izarak.trailsPlus.trails.projectile;

import me.izarak.trailsPlus.TrailsPlus;
import me.izarak.trailsPlus.trails.IProjectileTrailAction;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.ProjectileHitEvent;

public class TrialOmenHit implements IProjectileTrailAction {

    @Override
    public void onProjectileHit(TrailsPlus main, ProjectileHitEvent e) {
        e.getEntity().getWorld().spawnParticle(Particle.TRIAL_OMEN, e.getEntity().getLocation(), 5);
    }

    @Override
    public void displayTrail(TrailsPlus main, Player player) {
    }
}
