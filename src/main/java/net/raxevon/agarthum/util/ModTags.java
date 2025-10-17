package net.raxevon.agarthum.util;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> NEEDS_BONE_STEEL_TOOL = createTag("needs_bone_steel_tool");
        public static final TagKey<Block> INCORRECT_FOR_BONE_STEEL_TOOL = createTag("incorrect_for_bone_steel_tool");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(Agarthum.MOD_ID, name));
        }
    }
    public static class Items {
        public static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(Agarthum.MOD_ID, name));
        }
    }
}
