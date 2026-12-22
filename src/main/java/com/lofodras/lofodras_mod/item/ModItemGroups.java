package com.lofodras.lofodras_mod.item;

import com.lofodras.lofodras_mod.LofodrasMod;
import com.lofodras.lofodras_mod.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {
    public static final ResourceKey<CreativeModeTab> CUSTOM_ITEM_GROUP_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            ResourceLocation.fromNamespaceAndPath(LofodrasMod.MOD_ID, "lofodras_mod")
    );

    public static final CreativeModeTab CUSTOM_ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.SUN_ITEM))
            .title(Component.translatable("itemGroup.lofodras_mod"))
            .build();

    public static void registerItemGroups() {
        LofodrasMod.LOGGER.info("Registering Item Groups for " + LofodrasMod.MOD_ID);

        // 1. Rejestracja samej zakładki w grze
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_ITEM_GROUP_KEY, CUSTOM_ITEM_GROUP);

        // 2. Dodawanie przedmiotów i bloków do tej zakładki
        ItemGroupEvents.modifyEntriesEvent(CUSTOM_ITEM_GROUP_KEY).register(entries -> {
            entries.accept(ModItems.SUN_ITEM);
            entries.accept(ModBlocks.SUN_BLOCK);
        });
    }
}
