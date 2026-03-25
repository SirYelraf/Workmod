package net.yelraf.workmod.item;

import net.fabricmc.fabric.api.registry.FuelRegistryEvents;

public class ModFuel {
    public static void register() {

        FuelRegistryEvents.BUILD.register(((builder, context) -> {
            builder.add(ModItems.STARLIGHT_ASHES, 20000);
        }));
    }
}
