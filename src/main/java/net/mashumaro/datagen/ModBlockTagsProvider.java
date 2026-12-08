package net.mashumaro.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.mashumaro.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries){
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.CANDY_CANE_BLOCK)
                .add(ModBlocks.CANDY_CANE_DEEPSLATE_ORE)
                .add(ModBlocks.CANDY_CANE_ORE);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.GINGERBREAD_PLANK)
                .add(ModBlocks.GINGERBREAD_LOG);


        valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.CANDY_CANE_ORE)
                .add(ModBlocks.CANDY_CANE_BLOCK)
                .add(ModBlocks.CANDY_CANE_DEEPSLATE_ORE);

        valueLookupBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.GINGERBREAD_LOG)
                .add(ModBlocks.GINGERBREAD_PLANK);

        valueLookupBuilder(BlockTags.STAIRS).add(ModBlocks.GINGERBREAD_STAIRS);
        valueLookupBuilder(BlockTags.SLABS).add(ModBlocks.GINGERBREAD_SLAB);

    }
}
