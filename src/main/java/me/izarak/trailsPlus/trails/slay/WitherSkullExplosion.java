package me.izarak.trailsPlus.trails.slay;

import me.izarak.trailsPlus.TrailsPlus;
import me.izarak.trailsPlus.trails.ISlayAction;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Vector;

import java.util.concurrent.ThreadLocalRandom;

public class WitherSkullExplosion implements ISlayAction {

    @Override
    public void onEntityDamaged(TrailsPlus main, EntityDamageByEntityEvent e) {
        LivingEntity livingEntity = (LivingEntity) e.getEntity();
        for (int i = 0; i < 15; i++) {
            e.getEntity().getWorld().spawn(e.getEntity().getLocation().add(0, livingEntity.getHeight() / 2, 0), Snowball.class, snowball -> {
                snowball.setItem(new ItemStack(Material.WITHER_SKELETON_SKULL));
                Vector velocity = Vector.getRandom().multiply(.4);
                if (ThreadLocalRandom.current().nextBoolean())
                    velocity.setX(-velocity.getX());
                if (ThreadLocalRandom.current().nextBoolean())
                    velocity.setY(-velocity.getY());
                if (ThreadLocalRandom.current().nextBoolean())
                    velocity.setZ(-velocity.getZ());
                snowball.setVelocity(velocity);
                snowball.getPersistentDataContainer().set(main.getPluginKeys().getIgnoreDamage(), PersistentDataType.BOOLEAN, true);
            });
        }
    }

    @Override
    public void displayTrail(TrailsPlus main, Player player) {
    }
}
