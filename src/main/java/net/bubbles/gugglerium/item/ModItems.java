package net.bubbles.gugglerium.item;

import net.bubbles.gugglerium.Gugglerium;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Gugglerium.MODID);

    // Add items
    public static final DeferredItem<Item> RAW_VUGGLERITE = ITEMS.registerSimpleItem("raw_vugglerite");
    public static final DeferredItem<Item> POLISHED_VUGGLERITE = ITEMS.registerSimpleItem("polished_vugglerite");

    public static void register(IEventBus eventBus) {

        ITEMS.register(eventBus);

    }
}
