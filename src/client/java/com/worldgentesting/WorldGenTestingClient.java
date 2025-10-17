package com.worldgentesting;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;   // <-- this is the key import
import com.worldgentesting.registry.ModBlocks;

public class WorldGenTestingClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // CUTOUT for plant/foliage-style alpha
        BlockRenderLayerMap.putBlock(ModBlocks.HEATHER, BlockRenderLayer.CUTOUT);

        // (alt) multiple blocks:
        // BlockRenderLayerMap.putBlocks(BlockRenderLayer.CUTOUT, ModBlocks.HEATHER, ...);
    }
}
