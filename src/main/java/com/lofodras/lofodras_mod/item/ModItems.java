package com.lofodras.lofodras_mod.item;

import com.lofodras.lofodras_mod.LofodrasMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {
    public static Item register(Item item, String id) {
        ResourceLocation itemID = ResourceLocation.fromNamespaceAndPath(LofodrasMod.MOD_ID, id);
        Item registeredItem = Registry.register(BuiltInRegistries.ITEM, itemID, item);
        return registeredItem;
    }

    public static final Item SUN_ITEM = register(
            new Item(new Item.Properties()),
            "sun_item"
    );

    public static void registerModItems() {
        LofodrasMod.LOGGER.info("Registering Mod Items for " + LofodrasMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
                .register(entries -> entries.accept(SUN_ITEM));
    }
}