// ModBlocks.java
package com.worldgentesting.registry;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.Block;
import net.minecraft.block.ShortPlantBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final String MOD_ID = "worldgentesting";
    public static Block HEATHER;

    public static void init() {
        // Create identifier and registry key for the block
        Identifier id = Identifier.of(MOD_ID, "heather");
        RegistryKey<Block> key = RegistryKey.of(RegistryKeys.BLOCK, id);

        // Define block settings and set the registry key on the settings
        AbstractBlock.Settings settings = AbstractBlock.Settings.create()
                .noCollision()
                .nonOpaque()
                .breakInstantly()
                .sounds(BlockSoundGroup.GRASS)
                .registryKey(key);  // Critical for 1.21.2+:contentReference[oaicite:3]{index=3}

        // Create the block instance and register it under the key
        HEATHER = Registry.register(Registries.BLOCK, key, new ShortPlantBlock(settings));
    }
}
