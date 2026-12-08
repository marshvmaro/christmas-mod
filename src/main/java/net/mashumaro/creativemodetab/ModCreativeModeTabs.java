package net.mashumaro.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.mashumaro.ChristmasMod;
import net.mashumaro.item.ModItems;
import net.mashumaro.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;


public class ModCreativeModeTabs {
    public static final CreativeModeTab CANDY_CANE_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, "christmas_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CANDY_CANE))
                    .title(Component.translatable("creativemodetab.christmas-mod.items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CANDY_CANE_SHARD);
                        output.accept(ModItems.CANDY_CANE);
                        output.accept(ModItems.GINGERBREAD_STICK);
                    }).build());
    public static final CreativeModeTab CHRISTMAS_FOOD_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, "christmas_foods"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CANDY_CANE_DRINK))
                    .title(Component.translatable("creativemodetab.christmas-mod.foodstuffs"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CANDY_CANE_DRINK);
                    }).build());


    public static final CreativeModeTab CHRISTMAS_BLOCKS = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, "christmas_blocks"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CANDY_CANE_BLOCK))
                    .title(Component.translatable("creativemodetab.christmas-mod.blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.CANDY_CANE_BLOCK);
                        output.accept(ModBlocks.GINGERBREAD_LOG);
                        output.accept(ModBlocks.GINGERBREAD_WOOD);
                        output.accept(ModBlocks.GINGERBREAD_PLANK);
                        output.accept(ModBlocks.GINGERBREAD_STAIRS);
                        output.accept(ModBlocks.GINGERBREAD_SLAB);
                    }).build());

    public static final CreativeModeTab CANDY_CANE_ORES = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, "christmas_ores"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CANDY_CANE_ORE))
                    .title(Component.translatable("creativemodetab.christmas-mod.ingredients"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.CANDY_CANE_ORE);
                        output.accept(ModBlocks.CANDY_CANE_DEEPSLATE_ORE);
                    }).build());


    public static void registerModCreativeModeTabs() {
        ChristmasMod.LOGGER.info("Registering CreativeModeTabs");
    }
}
