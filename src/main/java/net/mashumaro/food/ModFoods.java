package net.mashumaro.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties CANDY_CANE_DRINK = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).build();


    public static final Consumable CANDY_CANE_DRINK_CONSUMABLE = Consumables.defaultDrink()
            .consumeSeconds(1f).onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 200))).build();


}
