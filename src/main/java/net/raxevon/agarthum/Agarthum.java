package net.raxevon.agarthum;

import net.fabricmc.api.ModInitializer;

import net.raxevon.agarthum.block.ModBlocks;
import net.raxevon.agarthum.component.ModDataComponentTypes;
import net.raxevon.agarthum.effect.ModEffects;
import net.raxevon.agarthum.enchantment.ModEnchantmentEffects;
import net.raxevon.agarthum.entity.ModEntities;
import net.raxevon.agarthum.item.ModItemGroups;
import net.raxevon.agarthum.item.ModItems;
import net.raxevon.agarthum.potion.ModPotions;
import net.raxevon.agarthum.sounds.ModSounds;
import net.raxevon.agarthum.world.gen.ModWorldGeneration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Agarthum implements ModInitializer {
	public static final String MOD_ID = "agarthum";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		ModDataComponentTypes.registerDataComponentTypes();
		ModSounds.registerSounds();

		ModEffects.registerEffects();
		ModPotions.registerPotions();

		ModEnchantmentEffects.registerEnchantmentEffects();
		ModWorldGeneration.generateModWorldGen();

		ModEntities.registerModEntities();
	}
}