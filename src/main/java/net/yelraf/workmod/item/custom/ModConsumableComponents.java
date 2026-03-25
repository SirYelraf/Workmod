package net.yelraf.workmod.item.custom;

import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

import java.util.List;

public class ModConsumableComponents {

    public static final ConsumableComponent CAULIFLOWER = ConsumableComponents.food()
            .consumeEffect(new ApplyEffectsConsumeEffect(
                    List.of(new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 20000, 100)),
                    0.90f))
            .consumeEffect(new ApplyEffectsConsumeEffect(
                    List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 20000, 200)),
                    0.90f))
            .consumeEffect(new ApplyEffectsConsumeEffect(
                    List.of(new StatusEffectInstance(StatusEffects.RESISTANCE, 20000, 200))
            ))
            .build();

}