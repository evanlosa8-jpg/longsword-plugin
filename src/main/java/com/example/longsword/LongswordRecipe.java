package com.example.longsword;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;

public class LongswordRecipe {

    /**
     * Crafting recipe (3x3 grid):
     *
     *   [ ]  [I]  [ ]
     *   [I]  [S]  [I]
     *   [ ]  [S]  [ ]
     *
     *  I = Iron Ingot   S = Stick
     *
     * This costs slightly more than a normal sword to reflect the extra reach.
     */
    public static void register(JavaPlugin plugin) {
        NamespacedKey key = new NamespacedKey(plugin, "longsword_recipe");
        ShapedRecipe recipe = new ShapedRecipe(key, LongswordItem.create());

        recipe.shape(" I ", "ISI", " S ");
        recipe.setIngredient('I', Material.IRON_INGOT);
        recipe.setIngredient('S', Material.STICK);

        plugin.getServer().addRecipe(recipe);
    }
}
