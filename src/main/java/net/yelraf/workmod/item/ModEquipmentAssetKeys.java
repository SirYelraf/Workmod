package net.yelraf.workmod.item;

import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.yelraf.workmod.Workmod;

public class ModEquipmentAssetKeys {
    public static final RegistryKey<EquipmentAsset> PINK_GARNET = RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY,
            Identifier.of(Workmod.MOD_ID, "pink_garnet")
    );
}