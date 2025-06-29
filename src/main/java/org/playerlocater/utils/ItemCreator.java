package org.playerlocater.utils;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class ItemCreator {

    public ItemStack createItem (Material material, String displayname, List<String> lore) {
        ItemStack example = new ItemStack(material);
        ItemMeta examplemeta = example.getItemMeta();
        examplemeta.setDisplayName(displayname);
        examplemeta.setLore(lore);
        example.setItemMeta(examplemeta);

        return example;
    }

}
