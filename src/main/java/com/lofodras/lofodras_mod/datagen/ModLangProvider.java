package com.lofodras.lofodras_mod.datagen;

import com.lofodras.lofodras_mod.block.ModBlocks;
import com.lofodras.lofodras_mod.item.ModItemGroups;
import com.lofodras.lofodras_mod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModLangProvider extends FabricLanguageProvider {
    public ModLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Drugi parametr to kod języka (domyślnie "en_us", możesz stworzyć drugi provider dla "pl_pl")
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.SUN_ITEM, "Sun Item");
        translationBuilder.add(ModBlocks.SUN_BLOCK, "Sun Block");
        translationBuilder.add(ModItemGroups.CUSTOM_ITEM_GROUP_KEY, "Lofodras Mod");
    }
}
