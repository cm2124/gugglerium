package net.bubbles.gugglerium.creativemodetab;

import net.bubbles.gugglerium.Gugglerium;
import net.bubbles.gugglerium.block.ModBlocks;
import net.bubbles.gugglerium.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Gugglerium.MODID);

    public static final Supplier<CreativeModeTab> GUGGLERIUM_MOD_TAB = CREATIVE_MODE_TABS.register("gugglerium_mod_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.POLISHED_VUGGLERITE.get()))
                    .title(Component.translatable("creativemodetab.gugglerium.gugglerium_mod_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        //Add block items to the tab
                        output.accept(ModBlocks.RAW_VUGGERLITE_BLOCK);
                        output.accept(ModBlocks.POLISHED_VUGGERLITE_BLOCK);

                        // Add the generic items to the tab
                        output.accept(ModItems.RAW_VUGGLERITE);
                        output.accept(ModItems.POLISHED_VUGGLERITE);

                        //Add weapons and tools
                        output.accept(ModItems.VUGGLERITE_SWORD);
                        output.accept(ModItems.VUGGLERITE_BOW);
                        output.accept(ModItems.VUGGLERITE_SPEAR);
                        output.accept(ModItems.VUGGLERITE_PICKAXE);
                        output.accept(ModItems.VUGGLERITE_AXE);
                        output.accept(ModItems.VUGGLERITE_SHOVEL);
                        output.accept(ModItems.VUGGLERITE_HOE);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
