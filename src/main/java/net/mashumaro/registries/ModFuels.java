package net.mashumaro.registries;

import net.fabricmc.fabric.api.registry.FuelValueEvents;
import net.mashumaro.block.ModBlocks;
import net.mashumaro.item.ModItems;

public class ModFuels {
        public static void registerFuels() {
            FuelValueEvents.BUILD.register((builder, context) -> {
                builder.add(ModItems.GINGERBREAD_STICK, 140);
                builder.add(ModBlocks.GINGERBREAD_PLANK, 600);
            });
        }
}
