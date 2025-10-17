package net.raxevon.agarthum.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.raxevon.agarthum.Agarthum;
//import net.raxevon.agarthum.entity.custom.WayknifeProjectileEntity;



public class ModEntities {

    /*public static final EntityType<WayknifeProjectileEntity> WAYKNIFE = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(Agarthum.MOD_ID, "wayknife"),
            EntityType.Builder.<WayknifeProjectileEntity>create(WayknifeProjectileEntity::new, SpawnGroup.MISC)
                    .dimensions(0.5f, 1.15f).build());*/

    public static void registerModEntities() {
        Agarthum.LOGGER.info("Registering Mod Entities for " + Agarthum.MOD_ID);
    }
}
