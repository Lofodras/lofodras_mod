package com.lofodras.lofodras_mod;

import com.lofodras.lofodras_mod.block.ModBlocks;
import com.lofodras.lofodras_mod.item.ModItemGroups;
import com.lofodras.lofodras_mod.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LofodrasMod implements ModInitializer {
	public static final String MOD_ID = "lofodras_mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		LOGGER.info("Hello I'm Lofodras!");
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModItemGroups.registerItemGroups();
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
