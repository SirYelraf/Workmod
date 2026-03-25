package net.yelraf.workmod.item;

import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.yelraf.workmod.util.ModTags;

public class ModToolMaterial {
    public static final ToolMaterial PINK_GARNET = new ToolMaterial(
            ModTags.Blocks.INCORRECT_FOR_PINK_GARNET_TOOL,
            500,
            8.0f,
            3.0f,
            22,
            ModTags.Items.PINK_GARNET_TOOL_MATERIALS
    );


}
