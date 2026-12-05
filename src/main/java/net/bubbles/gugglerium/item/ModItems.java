package net.bubbles.gugglerium.item;

import net.bubbles.gugglerium.Gugglerium;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Tool;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Gugglerium.MODID);

    // Add items
    public static final DeferredItem<Item> RAW_VUGGLERITE = ITEMS.registerSimpleItem("raw_vugglerite");
    public static final DeferredItem<Item> POLISHED_VUGGLERITE = ITEMS.registerSimpleItem("polished_vugglerite");

    //Add tools
    public static final DeferredItem<Item> VUGGLERITE_SWORD = ITEMS.registerSimpleItem(
            "vugglerite_sword",
            properties -> properties.sword(
                    ModToolTiers.VUGGLERITE,
                    12,
                    -2.4F)
           );
    public static final DeferredItem<Item> VUGGLERITE_PICKAXE = ITEMS.registerItem("vugglerite_pickaxe",
            properties -> new Item(properties.pickaxe(
                    ModToolTiers.VUGGLERITE,
                    3,
                    -2.8F
            )));
    public static final DeferredItem<Item> VUGGLERITE_AXE = ITEMS.registerItem("vugglerite_axe",
            properties -> new Item(properties.axe(
                    ModToolTiers.VUGGLERITE,
                    3,
                    -2.4F
            )));
    public static final DeferredItem<Item> VUGGLERITE_SHOVEL = ITEMS.registerItem("vugglerite_shovel",
            properties -> new Item(properties.shovel(
                    ModToolTiers.VUGGLERITE,
                    1.5F,
                    -3.0F
            )));
    public static final DeferredItem<Item> VUGGLERITE_HOE = ITEMS.registerItem("vugglerite_hoe",
            properties -> new Item(properties.hoe(
                    ModToolTiers.VUGGLERITE,
                    0,
                    -3.0F
            )));
    public static final DeferredItem<Item> VUGGLERITE_SPEAR = ITEMS.registerSimpleItem(
            "vugglerite_spear",
            properties -> properties.spear(
                    ModToolTiers.VUGGLERITE,
                    0.9F,
                    0.82F,
                    0.65F,
                    4.0F,
                    9.0F,
                    8.25F,
                    5.1F,
                    12.5F,
                    4.6F
            )
    );
    public static final DeferredItem<VuggleriteBowItem> VUGGLERITE_BOW = ITEMS.registerItem(
            "vugglerite_bow",
            VuggleriteBowItem::new);

    public static void register(IEventBus eventBus) {

        ITEMS.register(eventBus);

    }
}
