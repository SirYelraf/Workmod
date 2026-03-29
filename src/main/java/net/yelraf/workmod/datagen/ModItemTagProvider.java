package net.yelraf.workmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.yelraf.workmod.item.ModItems;
import net.yelraf.workmod.util.ModTags;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;
import net.minecraft.registry.tag.ItemTags;


import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, @Nullable BlockTagProvider blockTagProvider) {
        super(output, registriesFuture, blockTagProvider);
    }

    @Override
    protected void configure(RegistryWrapper.@NotNull WrapperLookup wrapperLookup) {
        valueLookupBuilder(ModTags.Items.TRANSFORMABLE_ITEMS)
               .add(ModItems.PINK_GARNET)
               .add(ModItems.RAW_GARNET)
               .add(Items.COAL)
                .add(Items.DIRT)
               .add(Items.STICK);
        valueLookupBuilder(ModTags.Items.PINK_GARNET_TOOL_MATERIALS)
                .add(ModItems.PINK_GARNET);
        valueLookupBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.PINK_GARNET_HELMET)
                .add(ModItems.PINK_GARNET_CHESTPLATE)
                .add(ModItems.PINK_GARNET_LEGGINGS)
                .add(ModItems.PINK_GARNET_BOOTS);
    }
}
