package net.mashumaro.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.mashumaro.block.ModBlocks;
import net.mashumaro.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {

            @Override
            public void buildRecipes() {
                List<ItemLike> CHRISTMAS_SMELTABLES = List.of(ModBlocks.CANDY_CANE_ORE, ModBlocks.CANDY_CANE_DEEPSLATE_ORE);


                oreSmelting(CHRISTMAS_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CANDY_CANE, 0.25f, 200, "christmas");
                oreBlasting(CHRISTMAS_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS, ModItems.CANDY_CANE, 0.25f, 100, "christmas");

                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.CANDY_CANE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CANDY_CANE_BLOCK);
                shaped(RecipeCategory.MISC, ModItems.CANDY_CANE)
                        .pattern("SSS")
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', ModItems.CANDY_CANE_SHARD)
                        .unlockedBy(getHasName(ModItems.CANDY_CANE_SHARD), has(ModItems.CANDY_CANE_SHARD))
                        .group("christmas")
                        .save(output, "candy_cane_from_shards");

                shapeless(RecipeCategory.MISC, ModItems.CANDY_CANE_SHARD, 9)
                        .requires(ModItems.CANDY_CANE)
                        .unlockedBy(getHasName(ModItems.CANDY_CANE), has(ModItems.CANDY_CANE))
                        .group("christmas")
                        .save(output, "candy_cane_shards_from_candy_cane");

                shaped(RecipeCategory.MISC, ModItems.GINGERBREAD_STICK, 4)
                        .pattern("R")
                        .pattern("R")
                        .define('R',ModBlocks.GINGERBREAD_PLANK)
                        .unlockedBy(getHasName(ModBlocks.GINGERBREAD_PLANK), has(ModBlocks.GINGERBREAD_PLANK))
                        .group("christmas")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.GINGERBREAD_WOOD)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModBlocks.GINGERBREAD_LOG)
                        .unlockedBy(getHasName(ModBlocks.GINGERBREAD_LOG), has(ModBlocks.GINGERBREAD_LOG))
                        .group("christmas")
                        .save(output);

                stairBuilder(ModBlocks.GINGERBREAD_STAIRS, Ingredient.of(ModBlocks.GINGERBREAD_PLANK))
                        .unlockedBy(getHasName(ModBlocks.GINGERBREAD_PLANK), has(ModBlocks.GINGERBREAD_PLANK))
                        .group("christmas")
                        .save(output);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GINGERBREAD_SLAB, ModBlocks.GINGERBREAD_PLANK);
            }
        };
    }

    @Override
    public String getName() {
        return "Christmas Mod Recipes";
    }
}
