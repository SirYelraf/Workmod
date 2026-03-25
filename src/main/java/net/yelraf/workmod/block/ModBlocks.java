package net.yelraf.workmod.block;

import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.yelraf.workmod.Workmod;
import net.yelraf.workmod.block.custom.MagicBlock;
import net.yelraf.workmod.block.custom.PinkGarnetLampBlock;

public class ModBlocks {

    public static final Block PINK_GARNET_BLOCK = registerBlock("pink_garnet_block",
            Block:: new,
            AbstractBlock.Settings.create()
                    .strength(4f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.AMETHYST_BLOCK));

    public static final Block RAW_PINK_GARNET_BLOCK = registerBlock("raw_pink_garnet_block",
            Block::new,
            AbstractBlock.Settings.create()
                    .strength(3f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.AMETHYST_BLOCK));

    public static final Block PINK_GARNET_ORE = registerBlock(
            "pink_garnet_ore",
            settings -> new ExperienceDroppingBlock(UniformIntProvider.create(3, 7), settings),
            AbstractBlock.Settings.create()
                    .strength(3f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.STONE)
    );

    public static final Block DEEPSLATE_PINK_GARNET_ORE = registerBlock(
            "deepslate_pink_garnet_ore",
            settings -> new ExperienceDroppingBlock(UniformIntProvider.create(3, 7), settings),
            AbstractBlock.Settings.create()
                    .strength(4f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.DEEPSLATE)
    );

    public static final Block MAGIC_BLOCK = registerBlock(
            "magic_block",
            MagicBlock::new,
            AbstractBlock.Settings.create()
                    .strength(1f)
            );

    public static final Block PINK_GARNET_STAIRS = registerBlock(
            "pink_garnet_stairs",
            settings -> new StairsBlock(ModBlocks.PINK_GARNET_BLOCK.getDefaultState(), settings),
            AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK)
    );

    public static final Block PINK_GARNET_SLAB = registerBlock(
            "pink_garnet_slab",
            SlabBlock::new,
                AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK)
    );

    public static final Block PINK_GARNET_BUTTON = registerBlock(
            "pink_garnet_button",
            settings -> new ButtonBlock (BlockSetType.IRON, 2, settings),
            AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK).noCollision()

    );

    public static final Block PINK_GARNET_PRESSURE_PLATE = registerBlock(
            "pink_garnet_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.IRON, settings),
            AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK)

    );

    public static final Block PINK_GARNET_FENCE = registerBlock(
            "pink_garnet_fence",
            FenceBlock:: new,
            (AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK)
    ));

    public static final Block PINK_GARNET_FENCE_GATE = registerBlock(
            "pink_garnet_fence_gate",
            settings ->  new FenceGateBlock(WoodType.SPRUCE, settings)
            , AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK)
            );

    public static final Block PINK_GARNET_WALL = registerBlock(
            "pink_garnet_wall",
            WallBlock:: new,
            (AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK)
            ));

    public static final Block PINK_GARNET_DOOR = registerBlock(
            "pink_garnet_door",
            settings ->  new DoorBlock(BlockSetType.OAK, settings)
            , AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK).nonOpaque()
    );

    public static final Block PINK_GARNET_TRAPDOOR = registerBlock(
            "pink_garnet_trapdoor",
            settings ->  new TrapdoorBlock(BlockSetType.OAK, settings)
            , AbstractBlock.Settings.copy(ModBlocks.PINK_GARNET_BLOCK).nonOpaque()
    );

    public static final Block PINK_GARNET_LAMP = registerBlock(
            "pink_garnet_lamp",
            PinkGarnetLampBlock::new,
            AbstractBlock.Settings.copy(PINK_GARNET_BLOCK)
                    .luminance(state -> state.get(PinkGarnetLampBlock.CLICKED) ? 15:0)
    );




    private static <T extends Block> T registerBlock(String name, java.util.function.Function<AbstractBlock.Settings, T> blockFactory, AbstractBlock.Settings settings) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(Workmod.MOD_ID, name));
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Workmod.MOD_ID, name));

        T block = blockFactory.apply(settings.registryKey(blockKey));

        Registry.register(Registries.BLOCK, blockKey, block);

        Item.Settings itemSettings = new Item.Settings()
                .registryKey(itemKey)
                .translationKey("block." + Workmod.MOD_ID + "." + name);
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, itemSettings));

        return block;
    }


    public static void registerModBlocks (){

        Workmod.LOGGER.info("Registering Mod Blocks for " + Workmod.MOD_ID);
    }
}
