package net.mashumaro.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.mashumaro.block.ModBlocks;
import net.mashumaro.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class ModBlockLookTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLookTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

        dropSelf(ModBlocks.CANDY_CANE_BLOCK);
        dropSelf(ModBlocks.GINGERBREAD_LOG);
        dropSelf(ModBlocks.GINGERBREAD_WOOD);
        dropSelf(ModBlocks.GINGERBREAD_STAIRS);


        add(ModBlocks.CANDY_CANE_ORE, createMultipleOreDrops(ModBlocks.CANDY_CANE_ORE, ModItems.CANDY_CANE_SHARD, 2, 6));
        add(ModBlocks.CANDY_CANE_DEEPSLATE_ORE, createMultipleOreDrops(ModBlocks.CANDY_CANE_DEEPSLATE_ORE, ModItems.CANDY_CANE_SHARD, 2, 6));
        add(ModBlocks.GINGERBREAD_SLAB, this::createSlabItemTable);



    }
    public LootTable.Builder createMultipleOreDrops(final Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(
                        block, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                                .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }
}
