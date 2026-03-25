package net.yelraf.workmod.item;

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.yelraf.workmod.block.ModBlocks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

public final class ToolTip {

    // Item -> (stack, lines) handler
    private static final Map<Item, BiConsumer<ItemStack, List<Text>>> HANDLERS = new HashMap<>();

    private ToolTip() {}

    public static void register() {

        HANDLERS.put(ModBlocks.MAGIC_BLOCK.asItem(), (stack, lines) -> {
            lines.add(Text.literal("This is ")
                    .formatted(Formatting.WHITE)
                    .append(Text.literal("purple")
                            .formatted(Formatting.LIGHT_PURPLE))
                    .append(Text.literal(" colored")));
        });




        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            BiConsumer<ItemStack, List<Text>> handler = HANDLERS.get(stack.getItem());
            if (handler != null) {
                handler.accept(stack, lines);
            }
        });
    }
}