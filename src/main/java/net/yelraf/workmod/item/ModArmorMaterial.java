package net.yelraf.workmod.item;

import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.sound.SoundEvents;
import net.yelraf.workmod.util.ModTags;

import java.util.Map;

public class ModArmorMaterial {
    public static final int BASE_DURABILITY = 15;

    public static final ArmorMaterial PINK_GARNET = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    EquipmentType.HELMET, 3,
                    EquipmentType.CHESTPLATE, 8,
                    EquipmentType.LEGGINGS, 6,
                    EquipmentType.BOOTS, 3
            ),
            10,
            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
            2.0f,
            0.0f,
            ModTags.Items.PINK_GARNET_TOOL_MATERIALS,
            ModEquipmentAssetKeys.PINK_GARNET
    );
}