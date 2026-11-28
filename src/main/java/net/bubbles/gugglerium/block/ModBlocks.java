//=====================================================================================================================
//
//  GUGGLERIUM MOD
//
//  CLASS:                      MODBLOCKS
//  DEVELOPER:                  WAFFLENAUT_ETERNAL
//  DATE:                       11/27/2026
//
//  DESCRIPTION:                A CLASS FOR CUSTOM BLOCKS ADDED TO THE GUGGLERIUM MOD
//
//=====================================================================================================================

//=====================================================================================================================
//  PACKAGES
//=====================================================================================================================

package net.bubbles.gugglerium.block;


//=====================================================================================================================
//  IMPORTS
//=====================================================================================================================

import net.bubbles.gugglerium.Gugglerium;
import net.bubbles.gugglerium.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;


//=====================================================================================================================
//  MODBLOCKS CLASSE
//=====================================================================================================================
public class ModBlocks {

    // Instantiate a Blocks Object
    public static DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks( Gugglerium.MODID );


    // Method to create
    public static final DeferredBlock<Block> RAW_VUGGERLITE_BLOCK = registerBlock("raw_vugglerite_block",
            properties -> new Block(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)
                    .lightLevel(state -> 2 )
            )
    );

    public static final DeferredBlock<Block> POLISHED_VUGGERLITE_BLOCK = registerBlock("polished_vugglerite_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)
                    .lightLevel(state -> 3 )
            )
    );


    // Method to register a block
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {

        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem( name, toReturn );
        return toReturn;

    }


    // Method to register the item for a block
    private static <T extends Block> void registerBlockItem( String name, DeferredBlock<T> block ) {

        ModItems.ITEMS.registerItem( name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()) );

    }


    // Method to register an event
    public static void register( IEventBus eventBus ) {

        BLOCKS.register( eventBus );

    }


}
//=====================================================================================================================
//  END OF CODE
//=====================================================================================================================