package net.raxevon.agarthum.sounds;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;

public class ModSounds {

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(Agarthum.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        Agarthum.LOGGER.info("Registering Mod Sounds for " + Agarthum.MOD_ID);
    }
}
