package net.raxevon.agarthum.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;

public class ModEffects {

    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(Agarthum.MOD_ID, name), statusEffect);
    }

    public static void registerEffects() {
        Agarthum.LOGGER.info("Registering Mod Effects for " + Agarthum.MOD_ID);
    }
}
