package net.mashumaro;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.mashumaro.datagen.ModBlockLookTableProvider;
import net.mashumaro.datagen.ModBlockTagsProvider;
import net.mashumaro.datagen.ModModelProvider;
import net.mashumaro.datagen.ModRecipeProvider;
import net.minecraft.client.data.models.ModelProvider;

public class ChristmasModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLookTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
