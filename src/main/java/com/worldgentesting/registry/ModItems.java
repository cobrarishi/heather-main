// ModItems.java
package com.worldgentesting.registry;

import net.minecraft.registry.Registries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final String MOD_ID = ModBlocks.MOD_ID;
    public static final Logger LOGGER = LoggerFactory.getLogger("worldgentesting/items");

    public static Item HEATHER_ITEM;

    public static void init() {
        // Use the same identifier as the block
        Identifier id = Identifier.of(MOD_ID, "heather");
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);

        // Set the registry key and use the block’s translation key
        Item.Settings settings = new Item.Settings()
                .useBlockPrefixedTranslationKey()
                .registryKey(key);

        HEATHER_ITEM = Registry.register(
                Registries.ITEM,
                key,
                new BlockItem(ModBlocks.HEATHER, settings)
        );

        // Add the item to the NATURAL item group
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> entries.add(HEATHER_ITEM));
        LOGGER.info("Registered item: {}:heather", MOD_ID);
    }
}
