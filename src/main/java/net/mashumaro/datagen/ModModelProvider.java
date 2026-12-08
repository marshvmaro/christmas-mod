package net.mashumaro.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.mashumaro.block.ModBlocks;
import net.mashumaro.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.CANDY_CANE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.CANDY_CANE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.CANDY_CANE_DEEPSLATE_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.GINGERBREAD_LOG);
        blockModelGenerators.createTrivialCube(ModBlocks.GINGERBREAD_WOOD);

        blockModelGenerators.family(ModBlocks.GINGERBREAD_PLANK)
                .stairs(ModBlocks.GINGERBREAD_STAIRS)
                .slab(ModBlocks.GINGERBREAD_SLAB);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.CANDY_CANE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CANDY_CANE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CANDY_CANE_DRINK, ModelTemplates.FLAT_ITEM);
    }
}
