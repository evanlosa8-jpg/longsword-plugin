package com.example.longsword;

import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

import java.util.Collection;

public class LongswordListener implements Listener {

    // Extra reach in blocks beyond vanilla (vanilla melee ≈ 3 blocks)
    private static final double EXTRA_REACH = 1.0;

    // AOE radius — nearby mobs also get knocked back
    private static final double AOE_RADIUS = 2.5;

    // How hard the AOE knockback is (vanilla sword hit is ~0.4)
    private static final double KNOCKBACK_STRENGTH = 0.35;

    private final JavaPlugin plugin;

    public LongswordListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;

        // Only fire when the held item is a Longsword
        if (!LongswordItem.is(attacker.getInventory().getItemInMainHand())) return;

        Entity target = event.getEntity();

        // --- Extra reach check ---
        // Paper exposes the actual interaction distance; we cancel hits that
        // happen beyond vanilla range but within our extended range so the
        // event doesn't double-fire.  For hits already processed by the
        // server we just apply the AOE side-effect.
        double distance = attacker.getLocation().distance(target.getLocation());
        double vanillaReach = attacker.getAttribute(
            org.bukkit.attribute.Attribute.PLAYER_ENTITY_INTERACTION_RANGE) != null
            ? attacker.getAttribute(
                org.bukkit.attribute.Attribute.PLAYER_ENTITY_INTERACTION_RANGE).getValue()
            : 3.0;

        if (distance > vanillaReach + EXTRA_REACH) {
            // Too far even for a Longsword — cancel
            event.setCancelled(true);
            return;
        }

        // --- AOE knockback ---
        applyAoeKnockback(attacker, target);
    }

    private void applyAoeKnockback(Player attacker, Entity primaryTarget) {
        Collection<Entity> nearby = primaryTarget.getNearbyEntities(
            AOE_RADIUS, AOE_RADIUS, AOE_RADIUS);

        for (Entity entity : nearby) {
            if (entity.equals(attacker)) continue;          // don't knock the attacker
            if (entity.equals(primaryTarget)) continue;     // primary target is already hit
            if (!(entity instanceof LivingEntity living)) continue;

            Vector dir = entity.getLocation()
                               .subtract(attacker.getLocation())
                               .toVector()
                               .normalize()
                               .multiply(KNOCKBACK_STRENGTH)
                               .setY(0.15);

            living.setVelocity(living.getVelocity().add(dir));
        }
    }
}
