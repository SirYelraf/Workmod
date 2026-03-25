package net.yelraf.workmod.item.custom;

import net.minecraft.component.type.FoodComponent;

public class ModFoodComponent {

    public static final FoodComponent CAULIFLOWER = new FoodComponent.Builder()
            .nutrition(4)
            .saturationModifier(0.6f)
            .alwaysEdible()
            .build();
}