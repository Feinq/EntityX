package com.yuuki.plugin;

import java.util.Collection;

import org.bukkit.Location;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ItemMergeEvent;
import org.bukkit.event.entity.ItemSpawnEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public final class EntityX extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getLogger().info("EntityX has been enabled!");
        getServer().getPluginManager().registerEvents(this, this);

        /*
        this.getCommand("test").setExecutor((sender, command, label, args) -> {
            sender.sendMessage("Test command executed!");
            return true;
        });
        */
    }

    @Override
    public void onDisable() {
        getLogger().info("EntityX has been disabled!");
    }

    @EventHandler
    public void onItemSpawn(ItemSpawnEvent event) {
        Item droppedItem = event.getEntity();
        mergeDroppedItem(droppedItem);
    }

    @EventHandler
    public void onItemMerge(ItemMergeEvent event) {
        Item target = event.getTarget();
        Item source = event.getEntity();

        int newAmount = target.getItemStack().getAmount() + source.getItemStack().getAmount();
        updateItemName(target, newAmount);
    }

    private void mergeDroppedItem(Item droppedItem) {
        ItemStack stack = droppedItem.getItemStack();
        Location loc = droppedItem.getLocation();

        Collection<Item> nearbyItems = loc.getWorld().getNearbyEntitiesByType(Item.class, loc, 3, 3, 3);

        for (Item item : nearbyItems) {
            if (item.equals(droppedItem)) continue;
            if (item.getItemStack().isSimilar(stack)) {
                ItemStack existing = item.getItemStack();
                int newAmount = existing.getAmount() + stack.getAmount();
                existing.setAmount(newAmount);
                item.setItemStack(existing);

                updateItemName(item, newAmount);

                droppedItem.remove();
                return;
            }
        }

        updateItemName(droppedItem, stack.getAmount());
    }

    private void updateItemName(Item droppedItem, int amount) {
        ItemStack stack = droppedItem.getItemStack();
        ItemMeta meta = stack.getItemMeta();
        Component itemName;

        if (meta != null && meta.hasDisplayName()) {
            itemName = meta.displayName();
        } else {
            String readable = stack.getType().name().toLowerCase().replace('_', ' ');
            readable = Character.toUpperCase(readable.charAt(0)) + readable.substring(1);
            itemName = Component.text(readable, NamedTextColor.WHITE);
        }

        Component newName = Component.text(amount + "x ", NamedTextColor.DARK_PURPLE).append(itemName);
        droppedItem.customName(newName);
        droppedItem.setCustomNameVisible(true);
    }
}