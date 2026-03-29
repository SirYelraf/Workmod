package net.yelraf.workmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.yelraf.workmod.block.ModBlocks;
import net.yelraf.workmod.component.ModDataComponentTypes;
import net.yelraf.workmod.item.ModFuel;
import net.yelraf.workmod.item.ModItemGroups;
import net.yelraf.workmod.item.ModItems;
import net.yelraf.workmod.item.ToolTip;
import net.yelraf.workmod.util.HammerUsageEvent;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class Workmod implements ModInitializer {
    public static final String MOD_ID = "workmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitialize() {
        ModItemGroups.registerItemGroups();
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ToolTip.register();
        ModFuel.register();
        ModDataComponentTypes.registerDataComponentTypes();

        PlayerBlockBreakEvents.BEFORE.register(new HammerUsageEvent());

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(content -> {
            content.addAfter(Items.NETHERITE_SWORD, ModItems.DIMENSIONAL_BLADE);
            content.addAfter(ModItems.DIMENSIONAL_BLADE, ModItems.GILDED_CLEAVER);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> content.add( ModItems.POCKET_DIMENSION_KEY));


    }
    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
