package com.lofodras.lofodras_mod.datagen;

import com.lofodras.lofodras_mod.block.ModBlocks;
import com.lofodras.lofodras_mod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        // Generuje naraz: blockstates/sun_block.json, models/block/sun_block.json oraz models/item/sun_block.json!
        blockStateModelGenerator.createTrivialCube(ModBlocks.SUN_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        // Generuje models/item/sun_item.json (płaski przedmiot 2D)
        itemModelGenerator.generateFlatItem(ModItems.SUN_ITEM, ModelTemplates.FLAT_ITEM);
    }
}
