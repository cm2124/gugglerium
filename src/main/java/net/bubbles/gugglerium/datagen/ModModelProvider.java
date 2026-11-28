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

        // Add Items
        itemModels.generateFlatItem(ModItems.RAW_VUGGLERITE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.POLISHED_VUGGLERITE.get(), ModelTemplates.FLAT_ITEM);

        // Add Blocks
        blockModels.createTrivialCube( ModBlocks.RAW_VUGGERLITE_BLOCK.get() );
        blockModels.createTrivialCube( ModBlocks.POLISHED_VUGGERLITE_BLOCK.get() );

    }
}
