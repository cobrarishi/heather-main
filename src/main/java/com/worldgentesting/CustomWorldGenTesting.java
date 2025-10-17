package com.worldgentesting;

import net.fabricmc.api.ModInitializer;
import com.worldgentesting.registry.ModBlocks;
import com.worldgentesting.registry.ModItems;

/**
 * Main mod class that initializes blocks and items.
 */
public class CustomWorldGenTesting implements ModInitializer {
    @Override
    public void onInitialize() {
        // Initialize mod blocks and items
        ModBlocks.init();
        ModItems.init();
    }
}