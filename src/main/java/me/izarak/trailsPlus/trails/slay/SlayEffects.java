package me.izarak.trailsPlus.trails.slay;

import me.izarak.trailsPlus.trails.ISlayAction;

public enum SlayEffects {
    SKULL_EXPLOSION(new SkullExplosion()),
    WITHER_SKULL_EXPLOSION(new WitherSkullExplosion()),
    DIAMOND_BLOCK_EXPLOSION(new DiamondBlockExplosion()),
    GOLD_BLOCK_EXPLOSION(new GoldBlockExplosion()),
    EMERALD_BLOCK_EXPLOSION(new EmeraldBlockExplosion()),
    REDSTONE_BLOCK_EXPLOSION(new RedstoneBlockExplosion()),
    CRYING_OBSIDIAN_EXPLOSION(new CryingObsidianExplosion()),
    LAPIS_BLOCK_EXPLOSION(new LapisBlockExplosion());

    final ISlayAction action;

    SlayEffects(ISlayAction action) {
        this.action = action;
    }

    public ISlayAction getAction() {
        return action;
    }
}
