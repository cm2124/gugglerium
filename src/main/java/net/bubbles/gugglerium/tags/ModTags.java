package net.bubbles.gugglerium.tags;

import net.bubbles.gugglerium.Gugglerium;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> INCORRECT_FOR_VUGGLERITE_TOOL = createTag("incorrect_for_vugglerite_tool");

        private static TagKey<Block> createTag(String name) {
                return BlockTags.create(Identifier.fromNamespaceAndPath(Gugglerium.MODID, name));
            }
    }

    public static class Items {
        public static final TagKey<Item> VUGGLERITE_REPAIRABLE = createTag("vugglerite_repairable");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath(Gugglerium.MODID, name));
        }
    }
}
