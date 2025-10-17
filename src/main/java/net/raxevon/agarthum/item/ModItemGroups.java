package net.raxevon.agarthum.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

import net.minecraft.block.Blocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;
import net.raxevon.agarthum.block.ModBlocks;

public class ModItemGroups {
    public static final ItemGroup AGARTHUM_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Agarthum.MOD_ID, "agarthum_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.BONE_STEEL))
                    .displayName(Text.translatable("itemgroup.agarthum.agarthum_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.BONE_STEEL);
                        entries.add(ModItems.RAW_NICKEL);
                        entries.add(ModItems.NICKEL_INGOT);
                        entries.add(ModItems.WAYKNIFE);
                    }).build());

    public static final ItemGroup AGARTHUM_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Agarthum.MOD_ID, "agarthum_blocks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.NICKEL_ORE))
                    .displayName(Text.translatable("itemgroup.agarthum.agarthum_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.NICKEL_ORE);
                        entries.add(ModBlocks.NICKEL_DEEPSLATE_ORE);
                        entries.add(ModBlocks.NICKEL_BLOCK);
                    }).build());

    public static void registerItemGroups() {
        Agarthum.LOGGER.info("Registering Item Groups for " + Agarthum.MOD_ID);
    }
}
