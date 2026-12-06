package net.bubbles.gugglerium.datagen;

import net.bubbles.gugglerium.Gugglerium;
import net.bubbles.gugglerium.block.ModBlocks;
import net.bubbles.gugglerium.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, Gugglerium.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        // Generate generic item jsons
        itemModels.generateFlatItem(ModItems.RAW_VUGGLERITE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.POLISHED_VUGGLERITE.get(), ModelTemplates.FLAT_ITEM);

        // Generate block jsons
        blockModels.createTrivialCube( ModBlocks.RAW_VUGGERLITE_BLOCK.get() );
        blockModels.createTrivialCube( ModBlocks.POLISHED_VUGGERLITE_BLOCK.get() );

        //Generate combat item jsons.
        itemModels.generateFlatItem(ModItems.VUGGLERITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.VUGGLERITE_BOW.get(), ModelTemplates.BOW);
        itemModels.generateSpear(ModItems.VUGGLERITE_SPEAR.get());
        itemModels.generateFlatItem(ModItems.VUGGLERITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.VUGGLERITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.VUGGLERITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.VUGGLERITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
    }
}
