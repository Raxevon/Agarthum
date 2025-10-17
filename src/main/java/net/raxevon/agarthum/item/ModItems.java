package net.raxevon.agarthum.item;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;
import net.raxevon.agarthum.item.custom.WayknifeItem;

public class ModItems {
    public static final Item BONE_STEEL = registerItem("bone_steel", new Item(new Item.Settings()));
    public static final Item RAW_NICKEL = registerItem("raw_nickel", new Item(new Item.Settings()));
    public static final Item NICKEL_INGOT = registerItem("nickel_ingot", new Item(new Item.Settings()));

    public static final Item WAYKNIFE = registerItem("wayknife", new WayknifeItem(new Item.Settings().maxCount(1)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Agarthum.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Agarthum.LOGGER.info("Registering Mod Items for " + Agarthum.MOD_ID);
    }
}
