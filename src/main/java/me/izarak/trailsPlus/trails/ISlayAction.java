package me.izarak.trailsPlus.trails;

import me.izarak.trailsPlus.TrailsPlus;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public interface ISlayAction extends ITrailAction {

    default void onEntityDamaged(TrailsPlus main, EntityDamageByEntityEvent e) {}

}
