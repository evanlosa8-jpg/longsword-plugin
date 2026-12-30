package com.example.longsword;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class LongswordItem {

    // Key stored on the item so we can identify it later
    public static final NamespacedKey KEY = new NamespacedKey("longsword", "is_longsword");

    public static ItemStack create() {
        ItemStack item = new ItemStack(Material.IRON_SWORD);
        ItemMeta meta = item.getItemMeta();

        meta.displayName(
            Component.text("Longsword")
                .color(NamedTextColor.GRAY)
                .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
            Component.text("Extended reach  •  AOE knockback")
                .color(NamedTextColor.DARK_GRAY)
                .decoration(TextDecoration.ITALIC, false)
        ));

        // Tag it so we can tell it apart from a normal iron sword
        meta.getPersistentDataContainer().set(KEY, PersistentDataType.BYTE, (byte) 1);

        item.setItemMeta(meta);
        return item;
    }

    /** Returns true if the item is a Longsword. */
    public static boolean is(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        return item.getItemMeta()
                   .getPersistentDataContainer()
                   .has(KEY, PersistentDataType.BYTE);
    }
}
