package net.mashumaro;

import net.fabricmc.api.ModInitializer;

import net.mashumaro.block.ModBlocks;
import net.mashumaro.creativemodetab.ModCreativeModeTabs;
import net.mashumaro.item.ModItems;
import net.mashumaro.registries.ModFuels;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChristmasMod implements ModInitializer {
	public static final String MOD_ID = "christmas-mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModFuels.registerFuels();

	}
}
