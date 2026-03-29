package net.yelraf.workmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.Unit;
import net.yelraf.workmod.Workmod;
import net.yelraf.workmod.item.custom.*;

import java.util.function.Function;

public class ModItems {
    // Create an item with the new-style key-based settings
    public static final Item PINK_GARNET = registerItem("pink_garnet", Item::new);
    public static final Item RAW_GARNET = registerItem("raw_pink_garnet", Item::new);

    public static final Item STARLIGHT_ASHES = registerItem("starlight_ashes", Item::new);

    public static final Item CHISEL = registerItem(
            "chisel",
            settings -> new ChiselItem(settings.maxDamage(32)));

    public static final Item CAULIFLOWER = registerItem(
            "cauliflower",
            settings -> new Item(settings
                    .rarity(Rarity.RARE)
                    .food(ModFoodComponent.CAULIFLOWER, ModConsumableComponents.CAULIFLOWER)
                    .component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true)
    ));

    public static final Item PINK_GARNET_SWORD = registerItem("pink_garnet_sword",
            settings -> new Item(settings.sword(ModToolMaterial.PINK_GARNET, 3f, -2f)));
    public static final Item PINK_GARNET_PICKAXE = registerItem("pink_garnet_pickaxe",
            settings -> new Item(settings.pickaxe(ModToolMaterial.PINK_GARNET, 1f, -2f)));
    public static final Item PINK_GARNET_AXE = registerItem("pink_garnet_axe",
            settings -> new Item(settings.axe(ModToolMaterial.PINK_GARNET, 5f, -3f)));
    public static final Item PINK_GARNET_SHOVEL = registerItem("pink_garnet_shovel",
            settings -> new Item(settings.shovel(ModToolMaterial.PINK_GARNET, 1f, -3f)));
    public static final Item PINK_GARNET_HOE = registerItem("pink_garnet_hoe",
            settings -> new Item(settings.hoe(ModToolMaterial.PINK_GARNET, 0f, -3f)));

    public static final Item PINK_GARNET_HAMMER = registerItem("pink_garnet_hammer",
            settings -> new HammerItem(settings.pickaxe(ModToolMaterial.PINK_GARNET, 5f, -2f)
                    .component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)));

    public static final Item DIMENSIONAL_BLADE = registerItem("dimensional_blade",
            settings -> new Item(settings.sword(ToolMaterial.DIAMOND, 10f, -1f).component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)));

    public static final Item GILDED_CLEAVER = registerItem("gilded_cleaver",
            settings -> new Item(settings.sword(ToolMaterial.DIAMOND, 25f, -1f).component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)));

    public static final Item POCKET_DIMENSION_KEY = registerItem("pocket_dimension_key",
            Item:: new);

    public static final Item PINK_GARNET_HELMET = registerItem("pink_garnet_helmet",
            settings -> new Item(settings.armor(ModArmorMaterial.PINK_GARNET, EquipmentType.HELMET).component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)));
    public static final Item PINK_GARNET_CHESTPLATE = registerItem("pink_garnet_chestplate",
            settings -> new Item(settings.armor(ModArmorMaterial.PINK_GARNET, EquipmentType.CHESTPLATE).component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)));
    public static final Item PINK_GARNET_LEGGINGS = registerItem("pink_garnet_leggings",
            settings -> new Item(settings.armor(ModArmorMaterial.PINK_GARNET, EquipmentType.LEGGINGS).component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)));
    public static final Item PINK_GARNET_BOOTS = registerItem("pink_garnet_boots",
            settings -> new Item(settings.armor(ModArmorMaterial.PINK_GARNET, EquipmentType.BOOTS).component(DataComponentTypes.UNBREAKABLE, Unit.INSTANCE)));




    public static <T extends Item> T registerItem(String name, Function<Item.Settings, T> factory) {
        RegistryKey<Item> key = RegistryKey.of(
                RegistryKeys.ITEM,
                Identifier.of(Workmod.MOD_ID, name));

        // Bind the key into the settings so the ID is known when the Item is constructed
        Item.Settings settings = new Item.Settings().registryKey(key);
        T item = factory.apply(settings);

        // Register using the key (or id); both should work with 1.21.11
        return Registry.register(Registries.ITEM, key, item);
        // or: return Registry.register(Registries.ITEM, key.getValue(), item);
    }



    public static void registerModItems() {
        Workmod.LOGGER.info("Registering Mod Items for " + Workmod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(entries -> {
                });
    }
}
