package com.lofodras.lofodras_mod.datagen;

import com.lofodras.lofodras_mod.block.ModBlocks;
import com.lofodras.lofodras_mod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        // 1. Receptura kształtowa (9x SUN_ITEM -> 1x SUN_BLOCK)
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SUN_BLOCK)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', ModItems.SUN_ITEM)
                .unlockedBy(getHasName(ModItems.SUN_ITEM), has(ModItems.SUN_ITEM))
                .save(exporter);

        // 2. Receptura bezkształtowa (1x SUN_BLOCK -> 9x SUN_ITEM)
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.SUN_ITEM, 9)
                .requires(ModBlocks.SUN_BLOCK)
                .unlockedBy(getHasName(ModBlocks.SUN_BLOCK), has(ModBlocks.SUN_BLOCK))
                .save(exporter);
    }
}
