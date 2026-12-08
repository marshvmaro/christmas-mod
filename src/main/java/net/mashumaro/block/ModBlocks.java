package net.mashumaro.block;

import net.mashumaro.ChristmasMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {
    public static final Block CANDY_CANE_BLOCK = registerBlock("candy_cane_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final Block CANDY_CANE_ORE = registerBlock("candy_cane_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5),
                    properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block CANDY_CANE_DEEPSLATE_ORE = registerBlock("candy_cane_deepslate_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5),
                    properties.strength(6f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));
    public static final Block GINGERBREAD_LOG = registerBlock("gingerbread_log",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block GINGERBREAD_WOOD = registerBlock("gingerbread_wood",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block GINGERBREAD_PLANK = registerBlock("gingerbread_plank",
            properties -> new Block(properties.strength(3.25f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block GINGERBREAD_STAIRS = registerBlock("gingerbread_stairs",
            properties -> new StairBlock(ModBlocks.GINGERBREAD_PLANK.defaultBlockState(), properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block GINGERBREAD_SLAB = registerBlock("gingerbread_slab",
            properties -> new SlabBlock(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ChristmasMod.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        ChristmasMod.LOGGER.info("Registering ModBlocks for " + ChristmasMod.MOD_ID);
    }
}
