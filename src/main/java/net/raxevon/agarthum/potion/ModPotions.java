package net.raxevon.agarthum.potion;

import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;

public class ModPotions {
    private static RegistryEntry<Potion> registerPotion(String name, Potion potion) {
        return Registry.registerReference(Registries.POTION, Identifier.of(Agarthum.MOD_ID, name), potion);
    }

    public static void registerPotions() {
        Agarthum.LOGGER.info("Registering Mod Potions for " + Agarthum.MOD_ID);
    }

}
