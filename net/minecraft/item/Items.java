/*      */ package net.minecraft.item;
/*      */ 
/*      */ import java.util.List;
/*      */ import java.util.Optional;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.UnaryOperator;
/*      */ import net.minecraft.block.BeehiveBlock;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.LightBlock;
/*      */ import net.minecraft.block.TestBlock;
/*      */ import net.minecraft.block.entity.Sherds;
/*      */ import net.minecraft.block.enums.TestBlockMode;
/*      */ import net.minecraft.block.jukebox.JukeboxSongs;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.type.BannerPatternsComponent;
/*      */ import net.minecraft.component.type.BeesComponent;
/*      */ import net.minecraft.component.type.BlockStateComponent;
/*      */ import net.minecraft.component.type.BlocksAttacksComponent;
/*      */ import net.minecraft.component.type.BundleContentsComponent;
/*      */ import net.minecraft.component.type.ChargedProjectilesComponent;
/*      */ import net.minecraft.component.type.ConsumableComponent;
/*      */ import net.minecraft.component.type.ConsumableComponents;
/*      */ import net.minecraft.component.type.ContainerComponent;
/*      */ import net.minecraft.component.type.DamageResistantComponent;
/*      */ import net.minecraft.component.type.DeathProtectionComponent;
/*      */ import net.minecraft.component.type.DebugStickStateComponent;
/*      */ import net.minecraft.component.type.EquippableComponent;
/*      */ import net.minecraft.component.type.FireworksComponent;
/*      */ import net.minecraft.component.type.FoodComponents;
/*      */ import net.minecraft.component.type.InstrumentComponent;
/*      */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*      */ import net.minecraft.component.type.MapColorComponent;
/*      */ import net.minecraft.component.type.MapDecorationsComponent;
/*      */ import net.minecraft.component.type.NbtComponent;
/*      */ import net.minecraft.component.type.OminousBottleAmplifierComponent;
/*      */ import net.minecraft.component.type.PotionContentsComponent;
/*      */ import net.minecraft.component.type.SuspiciousStewEffectsComponent;
/*      */ import net.minecraft.component.type.ToolComponent;
/*      */ import net.minecraft.component.type.WeaponComponent;
/*      */ import net.minecraft.component.type.WritableBookContentComponent;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.passive.ChickenVariants;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.Fluids;
/*      */ import net.minecraft.item.equipment.ArmorMaterials;
/*      */ import net.minecraft.item.equipment.EquipmentAssetKeys;
/*      */ import net.minecraft.item.equipment.EquipmentType;
/*      */ import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*      */ import net.minecraft.registry.tag.BannerPatternTags;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.util.DyeColor;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.Rarity;
/*      */ import net.minecraft.util.Unit;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.world.waypoint.Waypoint;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Items
/*      */ {
/*  373 */   public static final Item AIR = register(Blocks.AIR, AirBlockItem::new), STONE = register(Blocks.STONE), GRANITE = register(Blocks.GRANITE), POLISHED_GRANITE = register(Blocks.POLISHED_GRANITE), DIORITE = register(Blocks.DIORITE), POLISHED_DIORITE = register(Blocks.POLISHED_DIORITE), ANDESITE = register(Blocks.ANDESITE), POLISHED_ANDESITE = register(Blocks.POLISHED_ANDESITE), DEEPSLATE = register(Blocks.DEEPSLATE), COBBLED_DEEPSLATE = register(Blocks.COBBLED_DEEPSLATE), POLISHED_DEEPSLATE = register(Blocks.POLISHED_DEEPSLATE), CALCITE = register(Blocks.CALCITE), TUFF = register(Blocks.TUFF), TUFF_SLAB = register(Blocks.TUFF_SLAB), TUFF_STAIRS = register(Blocks.TUFF_STAIRS), TUFF_WALL = register(Blocks.TUFF_WALL), CHISELED_TUFF = register(Blocks.CHISELED_TUFF), POLISHED_TUFF = register(Blocks.POLISHED_TUFF), POLISHED_TUFF_SLAB = register(Blocks.POLISHED_TUFF_SLAB), POLISHED_TUFF_STAIRS = register(Blocks.POLISHED_TUFF_STAIRS), POLISHED_TUFF_WALL = register(Blocks.POLISHED_TUFF_WALL), TUFF_BRICKS = register(Blocks.TUFF_BRICKS), TUFF_BRICK_SLAB = register(Blocks.TUFF_BRICK_SLAB), TUFF_BRICK_STAIRS = register(Blocks.TUFF_BRICK_STAIRS), TUFF_BRICK_WALL = register(Blocks.TUFF_BRICK_WALL), CHISELED_TUFF_BRICKS = register(Blocks.CHISELED_TUFF_BRICKS), DRIPSTONE_BLOCK = register(Blocks.DRIPSTONE_BLOCK), GRASS_BLOCK = register(Blocks.GRASS_BLOCK), DIRT = register(Blocks.DIRT), COARSE_DIRT = register(Blocks.COARSE_DIRT), PODZOL = register(Blocks.PODZOL), ROOTED_DIRT = register(Blocks.ROOTED_DIRT), MUD = register(Blocks.MUD), CRIMSON_NYLIUM = register(Blocks.CRIMSON_NYLIUM), WARPED_NYLIUM = register(Blocks.WARPED_NYLIUM), COBBLESTONE = register(Blocks.COBBLESTONE), OAK_PLANKS = register(Blocks.OAK_PLANKS), SPRUCE_PLANKS = register(Blocks.SPRUCE_PLANKS), BIRCH_PLANKS = register(Blocks.BIRCH_PLANKS), JUNGLE_PLANKS = register(Blocks.JUNGLE_PLANKS), ACACIA_PLANKS = register(Blocks.ACACIA_PLANKS), CHERRY_PLANKS = register(Blocks.CHERRY_PLANKS), DARK_OAK_PLANKS = register(Blocks.DARK_OAK_PLANKS), PALE_OAK_PLANKS = register(Blocks.PALE_OAK_PLANKS), MANGROVE_PLANKS = register(Blocks.MANGROVE_PLANKS), BAMBOO_PLANKS = register(Blocks.BAMBOO_PLANKS), CRIMSON_PLANKS = register(Blocks.CRIMSON_PLANKS), WARPED_PLANKS = register(Blocks.WARPED_PLANKS), BAMBOO_MOSAIC = register(Blocks.BAMBOO_MOSAIC), OAK_SAPLING = register(Blocks.OAK_SAPLING), SPRUCE_SAPLING = register(Blocks.SPRUCE_SAPLING), BIRCH_SAPLING = register(Blocks.BIRCH_SAPLING), JUNGLE_SAPLING = register(Blocks.JUNGLE_SAPLING), ACACIA_SAPLING = register(Blocks.ACACIA_SAPLING), CHERRY_SAPLING = register(Blocks.CHERRY_SAPLING), DARK_OAK_SAPLING = register(Blocks.DARK_OAK_SAPLING), PALE_OAK_SAPLING = register(Blocks.PALE_OAK_SAPLING), MANGROVE_PROPAGULE = register(Blocks.MANGROVE_PROPAGULE), BEDROCK = register(Blocks.BEDROCK), SAND = register(Blocks.SAND), SUSPICIOUS_SAND = register(Blocks.SUSPICIOUS_SAND), SUSPICIOUS_GRAVEL = register(Blocks.SUSPICIOUS_GRAVEL), RED_SAND = register(Blocks.RED_SAND), GRAVEL = register(Blocks.GRAVEL), COAL_ORE = register(Blocks.COAL_ORE), DEEPSLATE_COAL_ORE = register(Blocks.DEEPSLATE_COAL_ORE), IRON_ORE = register(Blocks.IRON_ORE), DEEPSLATE_IRON_ORE = register(Blocks.DEEPSLATE_IRON_ORE), COPPER_ORE = register(Blocks.COPPER_ORE), DEEPSLATE_COPPER_ORE = register(Blocks.DEEPSLATE_COPPER_ORE), GOLD_ORE = register(Blocks.GOLD_ORE), DEEPSLATE_GOLD_ORE = register(Blocks.DEEPSLATE_GOLD_ORE), REDSTONE_ORE = register(Blocks.REDSTONE_ORE), DEEPSLATE_REDSTONE_ORE = register(Blocks.DEEPSLATE_REDSTONE_ORE), EMERALD_ORE = register(Blocks.EMERALD_ORE), DEEPSLATE_EMERALD_ORE = register(Blocks.DEEPSLATE_EMERALD_ORE), LAPIS_ORE = register(Blocks.LAPIS_ORE), DEEPSLATE_LAPIS_ORE = register(Blocks.DEEPSLATE_LAPIS_ORE), DIAMOND_ORE = register(Blocks.DIAMOND_ORE), DEEPSLATE_DIAMOND_ORE = register(Blocks.DEEPSLATE_DIAMOND_ORE), NETHER_GOLD_ORE = register(Blocks.NETHER_GOLD_ORE), NETHER_QUARTZ_ORE = register(Blocks.NETHER_QUARTZ_ORE), ANCIENT_DEBRIS = register(Blocks.ANCIENT_DEBRIS, (new Item.Settings()).fireproof()), COAL_BLOCK = register(Blocks.COAL_BLOCK), RAW_IRON_BLOCK = register(Blocks.RAW_IRON_BLOCK), RAW_COPPER_BLOCK = register(Blocks.RAW_COPPER_BLOCK), RAW_GOLD_BLOCK = register(Blocks.RAW_GOLD_BLOCK), HEAVY_CORE = register(Blocks.HEAVY_CORE, (new Item.Settings()).rarity(Rarity.EPIC)), AMETHYST_BLOCK = register(Blocks.AMETHYST_BLOCK), BUDDING_AMETHYST = register(Blocks.BUDDING_AMETHYST), IRON_BLOCK = register(Blocks.IRON_BLOCK), COPPER_BLOCK = register(Blocks.COPPER_BLOCK), GOLD_BLOCK = register(Blocks.GOLD_BLOCK), DIAMOND_BLOCK = register(Blocks.DIAMOND_BLOCK), NETHERITE_BLOCK = register(Blocks.NETHERITE_BLOCK, (new Item.Settings()).fireproof()), EXPOSED_COPPER = register(Blocks.EXPOSED_COPPER), WEATHERED_COPPER = register(Blocks.WEATHERED_COPPER), OXIDIZED_COPPER = register(Blocks.OXIDIZED_COPPER), CHISELED_COPPER = register(Blocks.CHISELED_COPPER), EXPOSED_CHISELED_COPPER = register(Blocks.EXPOSED_CHISELED_COPPER), WEATHERED_CHISELED_COPPER = register(Blocks.WEATHERED_CHISELED_COPPER), OXIDIZED_CHISELED_COPPER = register(Blocks.OXIDIZED_CHISELED_COPPER), CUT_COPPER = register(Blocks.CUT_COPPER), EXPOSED_CUT_COPPER = register(Blocks.EXPOSED_CUT_COPPER), WEATHERED_CUT_COPPER = register(Blocks.WEATHERED_CUT_COPPER), OXIDIZED_CUT_COPPER = register(Blocks.OXIDIZED_CUT_COPPER), CUT_COPPER_STAIRS = register(Blocks.CUT_COPPER_STAIRS), EXPOSED_CUT_COPPER_STAIRS = register(Blocks.EXPOSED_CUT_COPPER_STAIRS), WEATHERED_CUT_COPPER_STAIRS = register(Blocks.WEATHERED_CUT_COPPER_STAIRS), OXIDIZED_CUT_COPPER_STAIRS = register(Blocks.OXIDIZED_CUT_COPPER_STAIRS), CUT_COPPER_SLAB = register(Blocks.CUT_COPPER_SLAB), EXPOSED_CUT_COPPER_SLAB = register(Blocks.EXPOSED_CUT_COPPER_SLAB), WEATHERED_CUT_COPPER_SLAB = register(Blocks.WEATHERED_CUT_COPPER_SLAB), OXIDIZED_CUT_COPPER_SLAB = register(Blocks.OXIDIZED_CUT_COPPER_SLAB), WAXED_COPPER_BLOCK = register(Blocks.WAXED_COPPER_BLOCK), WAXED_EXPOSED_COPPER = register(Blocks.WAXED_EXPOSED_COPPER), WAXED_WEATHERED_COPPER = register(Blocks.WAXED_WEATHERED_COPPER), WAXED_OXIDIZED_COPPER = register(Blocks.WAXED_OXIDIZED_COPPER), WAXED_CHISELED_COPPER = register(Blocks.WAXED_CHISELED_COPPER), WAXED_EXPOSED_CHISELED_COPPER = register(Blocks.WAXED_EXPOSED_CHISELED_COPPER), WAXED_WEATHERED_CHISELED_COPPER = register(Blocks.WAXED_WEATHERED_CHISELED_COPPER), WAXED_OXIDIZED_CHISELED_COPPER = register(Blocks.WAXED_OXIDIZED_CHISELED_COPPER), WAXED_CUT_COPPER = register(Blocks.WAXED_CUT_COPPER), WAXED_EXPOSED_CUT_COPPER = register(Blocks.WAXED_EXPOSED_CUT_COPPER), WAXED_WEATHERED_CUT_COPPER = register(Blocks.WAXED_WEATHERED_CUT_COPPER), WAXED_OXIDIZED_CUT_COPPER = register(Blocks.WAXED_OXIDIZED_CUT_COPPER), WAXED_CUT_COPPER_STAIRS = register(Blocks.WAXED_CUT_COPPER_STAIRS), WAXED_EXPOSED_CUT_COPPER_STAIRS = register(Blocks.WAXED_EXPOSED_CUT_COPPER_STAIRS), WAXED_WEATHERED_CUT_COPPER_STAIRS = register(Blocks.WAXED_WEATHERED_CUT_COPPER_STAIRS), WAXED_OXIDIZED_CUT_COPPER_STAIRS = register(Blocks.WAXED_OXIDIZED_CUT_COPPER_STAIRS), WAXED_CUT_COPPER_SLAB = register(Blocks.WAXED_CUT_COPPER_SLAB), WAXED_EXPOSED_CUT_COPPER_SLAB = register(Blocks.WAXED_EXPOSED_CUT_COPPER_SLAB), WAXED_WEATHERED_CUT_COPPER_SLAB = register(Blocks.WAXED_WEATHERED_CUT_COPPER_SLAB), WAXED_OXIDIZED_CUT_COPPER_SLAB = register(Blocks.WAXED_OXIDIZED_CUT_COPPER_SLAB), OAK_LOG = register(Blocks.OAK_LOG), SPRUCE_LOG = register(Blocks.SPRUCE_LOG), BIRCH_LOG = register(Blocks.BIRCH_LOG), JUNGLE_LOG = register(Blocks.JUNGLE_LOG), ACACIA_LOG = register(Blocks.ACACIA_LOG), CHERRY_LOG = register(Blocks.CHERRY_LOG), PALE_OAK_LOG = register(Blocks.PALE_OAK_LOG), DARK_OAK_LOG = register(Blocks.DARK_OAK_LOG), MANGROVE_LOG = register(Blocks.MANGROVE_LOG), MANGROVE_ROOTS = register(Blocks.MANGROVE_ROOTS), MUDDY_MANGROVE_ROOTS = register(Blocks.MUDDY_MANGROVE_ROOTS), CRIMSON_STEM = register(Blocks.CRIMSON_STEM), WARPED_STEM = register(Blocks.WARPED_STEM), BAMBOO_BLOCK = register(Blocks.BAMBOO_BLOCK), STRIPPED_OAK_LOG = register(Blocks.STRIPPED_OAK_LOG), STRIPPED_SPRUCE_LOG = register(Blocks.STRIPPED_SPRUCE_LOG), STRIPPED_BIRCH_LOG = register(Blocks.STRIPPED_BIRCH_LOG), STRIPPED_JUNGLE_LOG = register(Blocks.STRIPPED_JUNGLE_LOG), STRIPPED_ACACIA_LOG = register(Blocks.STRIPPED_ACACIA_LOG), STRIPPED_CHERRY_LOG = register(Blocks.STRIPPED_CHERRY_LOG), STRIPPED_DARK_OAK_LOG = register(Blocks.STRIPPED_DARK_OAK_LOG), STRIPPED_PALE_OAK_LOG = register(Blocks.STRIPPED_PALE_OAK_LOG), STRIPPED_MANGROVE_LOG = register(Blocks.STRIPPED_MANGROVE_LOG), STRIPPED_CRIMSON_STEM = register(Blocks.STRIPPED_CRIMSON_STEM), STRIPPED_WARPED_STEM = register(Blocks.STRIPPED_WARPED_STEM), STRIPPED_OAK_WOOD = register(Blocks.STRIPPED_OAK_WOOD), STRIPPED_SPRUCE_WOOD = register(Blocks.STRIPPED_SPRUCE_WOOD), STRIPPED_BIRCH_WOOD = register(Blocks.STRIPPED_BIRCH_WOOD), STRIPPED_JUNGLE_WOOD = register(Blocks.STRIPPED_JUNGLE_WOOD), STRIPPED_ACACIA_WOOD = register(Blocks.STRIPPED_ACACIA_WOOD), STRIPPED_CHERRY_WOOD = register(Blocks.STRIPPED_CHERRY_WOOD), STRIPPED_DARK_OAK_WOOD = register(Blocks.STRIPPED_DARK_OAK_WOOD), STRIPPED_PALE_OAK_WOOD = register(Blocks.STRIPPED_PALE_OAK_WOOD), STRIPPED_MANGROVE_WOOD = register(Blocks.STRIPPED_MANGROVE_WOOD), STRIPPED_CRIMSON_HYPHAE = register(Blocks.STRIPPED_CRIMSON_HYPHAE), STRIPPED_WARPED_HYPHAE = register(Blocks.STRIPPED_WARPED_HYPHAE), STRIPPED_BAMBOO_BLOCK = register(Blocks.STRIPPED_BAMBOO_BLOCK), OAK_WOOD = register(Blocks.OAK_WOOD), SPRUCE_WOOD = register(Blocks.SPRUCE_WOOD), BIRCH_WOOD = register(Blocks.BIRCH_WOOD), JUNGLE_WOOD = register(Blocks.JUNGLE_WOOD), ACACIA_WOOD = register(Blocks.ACACIA_WOOD), CHERRY_WOOD = register(Blocks.CHERRY_WOOD), PALE_OAK_WOOD = register(Blocks.PALE_OAK_WOOD), DARK_OAK_WOOD = register(Blocks.DARK_OAK_WOOD), MANGROVE_WOOD = register(Blocks.MANGROVE_WOOD), CRIMSON_HYPHAE = register(Blocks.CRIMSON_HYPHAE), WARPED_HYPHAE = register(Blocks.WARPED_HYPHAE), OAK_LEAVES = register(Blocks.OAK_LEAVES), SPRUCE_LEAVES = register(Blocks.SPRUCE_LEAVES), BIRCH_LEAVES = register(Blocks.BIRCH_LEAVES), JUNGLE_LEAVES = register(Blocks.JUNGLE_LEAVES), ACACIA_LEAVES = register(Blocks.ACACIA_LEAVES), CHERRY_LEAVES = register(Blocks.CHERRY_LEAVES), DARK_OAK_LEAVES = register(Blocks.DARK_OAK_LEAVES), PALE_OAK_LEAVES = register(Blocks.PALE_OAK_LEAVES), MANGROVE_LEAVES = register(Blocks.MANGROVE_LEAVES), AZALEA_LEAVES = register(Blocks.AZALEA_LEAVES), FLOWERING_AZALEA_LEAVES = register(Blocks.FLOWERING_AZALEA_LEAVES), SPONGE = register(Blocks.SPONGE), WET_SPONGE = register(Blocks.WET_SPONGE), GLASS = register(Blocks.GLASS), TINTED_GLASS = register(Blocks.TINTED_GLASS), LAPIS_BLOCK = register(Blocks.LAPIS_BLOCK), SANDSTONE = register(Blocks.SANDSTONE), CHISELED_SANDSTONE = register(Blocks.CHISELED_SANDSTONE), CUT_SANDSTONE = register(Blocks.CUT_SANDSTONE), COBWEB = register(Blocks.COBWEB), SHORT_GRASS = register(Blocks.SHORT_GRASS), FERN = register(Blocks.FERN), BUSH = register(Blocks.BUSH), AZALEA = register(Blocks.AZALEA), FLOWERING_AZALEA = register(Blocks.FLOWERING_AZALEA), DEAD_BUSH = register(Blocks.DEAD_BUSH), FIREFLY_BUSH = register(Blocks.FIREFLY_BUSH), SHORT_DRY_GRASS = register(Blocks.SHORT_DRY_GRASS), TALL_DRY_GRASS = register(Blocks.TALL_DRY_GRASS), SEAGRASS = register(Blocks.SEAGRASS), SEA_PICKLE = register(Blocks.SEA_PICKLE), WHITE_WOOL = register(Blocks.WHITE_WOOL), ORANGE_WOOL = register(Blocks.ORANGE_WOOL), MAGENTA_WOOL = register(Blocks.MAGENTA_WOOL), LIGHT_BLUE_WOOL = register(Blocks.LIGHT_BLUE_WOOL), YELLOW_WOOL = register(Blocks.YELLOW_WOOL), LIME_WOOL = register(Blocks.LIME_WOOL), PINK_WOOL = register(Blocks.PINK_WOOL), GRAY_WOOL = register(Blocks.GRAY_WOOL), LIGHT_GRAY_WOOL = register(Blocks.LIGHT_GRAY_WOOL), CYAN_WOOL = register(Blocks.CYAN_WOOL), PURPLE_WOOL = register(Blocks.PURPLE_WOOL), BLUE_WOOL = register(Blocks.BLUE_WOOL), BROWN_WOOL = register(Blocks.BROWN_WOOL), GREEN_WOOL = register(Blocks.GREEN_WOOL), RED_WOOL = register(Blocks.RED_WOOL), BLACK_WOOL = register(Blocks.BLACK_WOOL), DANDELION = register(Blocks.DANDELION), OPEN_EYEBLOSSOM = register(Blocks.OPEN_EYEBLOSSOM), CLOSED_EYEBLOSSOM = register(Blocks.CLOSED_EYEBLOSSOM), POPPY = register(Blocks.POPPY), BLUE_ORCHID = register(Blocks.BLUE_ORCHID), ALLIUM = register(Blocks.ALLIUM), AZURE_BLUET = register(Blocks.AZURE_BLUET), RED_TULIP = register(Blocks.RED_TULIP), ORANGE_TULIP = register(Blocks.ORANGE_TULIP), WHITE_TULIP = register(Blocks.WHITE_TULIP), PINK_TULIP = register(Blocks.PINK_TULIP), OXEYE_DAISY = register(Blocks.OXEYE_DAISY), CORNFLOWER = register(Blocks.CORNFLOWER), LILY_OF_THE_VALLEY = register(Blocks.LILY_OF_THE_VALLEY), WITHER_ROSE = register(Blocks.WITHER_ROSE), TORCHFLOWER = register(Blocks.TORCHFLOWER), PITCHER_PLANT = register(Blocks.PITCHER_PLANT), SPORE_BLOSSOM = register(Blocks.SPORE_BLOSSOM), BROWN_MUSHROOM = register(Blocks.BROWN_MUSHROOM), RED_MUSHROOM = register(Blocks.RED_MUSHROOM), CRIMSON_FUNGUS = register(Blocks.CRIMSON_FUNGUS), WARPED_FUNGUS = register(Blocks.WARPED_FUNGUS), CRIMSON_ROOTS = register(Blocks.CRIMSON_ROOTS), WARPED_ROOTS = register(Blocks.WARPED_ROOTS), NETHER_SPROUTS = register(Blocks.NETHER_SPROUTS), WEEPING_VINES = register(Blocks.WEEPING_VINES), TWISTING_VINES = register(Blocks.TWISTING_VINES), SUGAR_CANE = register(Blocks.SUGAR_CANE), KELP = register(Blocks.KELP), PINK_PETALS = register(Blocks.PINK_PETALS), WILDFLOWERS = register(Blocks.WILDFLOWERS), LEAF_LITTER = register(Blocks.LEAF_LITTER), MOSS_CARPET = register(Blocks.MOSS_CARPET), MOSS_BLOCK = register(Blocks.MOSS_BLOCK), PALE_MOSS_CARPET = register(Blocks.PALE_MOSS_CARPET), PALE_HANGING_MOSS = register(Blocks.PALE_HANGING_MOSS), PALE_MOSS_BLOCK = register(Blocks.PALE_MOSS_BLOCK), HANGING_ROOTS = register(Blocks.HANGING_ROOTS), BIG_DRIPLEAF = register(Blocks.BIG_DRIPLEAF, new Block[] { Blocks.BIG_DRIPLEAF_STEM }), SMALL_DRIPLEAF = register(Blocks.SMALL_DRIPLEAF, TallBlockItem::new), BAMBOO = register(Blocks.BAMBOO), OAK_SLAB = register(Blocks.OAK_SLAB), SPRUCE_SLAB = register(Blocks.SPRUCE_SLAB), BIRCH_SLAB = register(Blocks.BIRCH_SLAB), JUNGLE_SLAB = register(Blocks.JUNGLE_SLAB), ACACIA_SLAB = register(Blocks.ACACIA_SLAB), CHERRY_SLAB = register(Blocks.CHERRY_SLAB), DARK_OAK_SLAB = register(Blocks.DARK_OAK_SLAB), PALE_OAK_SLAB = register(Blocks.PALE_OAK_SLAB), MANGROVE_SLAB = register(Blocks.MANGROVE_SLAB), BAMBOO_SLAB = register(Blocks.BAMBOO_SLAB), BAMBOO_MOSAIC_SLAB = register(Blocks.BAMBOO_MOSAIC_SLAB), CRIMSON_SLAB = register(Blocks.CRIMSON_SLAB), WARPED_SLAB = register(Blocks.WARPED_SLAB), STONE_SLAB = register(Blocks.STONE_SLAB), SMOOTH_STONE_SLAB = register(Blocks.SMOOTH_STONE_SLAB), SANDSTONE_SLAB = register(Blocks.SANDSTONE_SLAB), CUT_SANDSTONE_SLAB = register(Blocks.CUT_SANDSTONE_SLAB), PETRIFIED_OAK_SLAB = register(Blocks.PETRIFIED_OAK_SLAB), COBBLESTONE_SLAB = register(Blocks.COBBLESTONE_SLAB), BRICK_SLAB = register(Blocks.BRICK_SLAB), STONE_BRICK_SLAB = register(Blocks.STONE_BRICK_SLAB), MUD_BRICK_SLAB = register(Blocks.MUD_BRICK_SLAB), NETHER_BRICK_SLAB = register(Blocks.NETHER_BRICK_SLAB), QUARTZ_SLAB = register(Blocks.QUARTZ_SLAB), RED_SANDSTONE_SLAB = register(Blocks.RED_SANDSTONE_SLAB), CUT_RED_SANDSTONE_SLAB = register(Blocks.CUT_RED_SANDSTONE_SLAB), PURPUR_SLAB = register(Blocks.PURPUR_SLAB), PRISMARINE_SLAB = register(Blocks.PRISMARINE_SLAB), PRISMARINE_BRICK_SLAB = register(Blocks.PRISMARINE_BRICK_SLAB), DARK_PRISMARINE_SLAB = register(Blocks.DARK_PRISMARINE_SLAB), SMOOTH_QUARTZ = register(Blocks.SMOOTH_QUARTZ), SMOOTH_RED_SANDSTONE = register(Blocks.SMOOTH_RED_SANDSTONE), SMOOTH_SANDSTONE = register(Blocks.SMOOTH_SANDSTONE), SMOOTH_STONE = register(Blocks.SMOOTH_STONE), BRICKS = register(Blocks.BRICKS), BOOKSHELF = register(Blocks.BOOKSHELF), CHISELED_BOOKSHELF, DECORATED_POT = register(Blocks.DECORATED_POT, (new Item.Settings()).<Sherds>component(DataComponentTypes.POT_DECORATIONS, Sherds.DEFAULT).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), MOSSY_COBBLESTONE = register(Blocks.MOSSY_COBBLESTONE), OBSIDIAN = register(Blocks.OBSIDIAN); public static final Item TORCH; static { CHISELED_BOOKSHELF = register(Blocks.CHISELED_BOOKSHELF, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  383 */   public static final Item END_ROD = register(Blocks.END_ROD), CHORUS_PLANT = register(Blocks.CHORUS_PLANT), CHORUS_FLOWER = register(Blocks.CHORUS_FLOWER), PURPUR_BLOCK = register(Blocks.PURPUR_BLOCK), PURPUR_PILLAR = register(Blocks.PURPUR_PILLAR), PURPUR_STAIRS = register(Blocks.PURPUR_STAIRS), SPAWNER = register(Blocks.SPAWNER), CREAKING_HEART = register(Blocks.CREAKING_HEART); public static final Item CHEST; static { TORCH = register(Blocks.TORCH, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.WALL_TORCH, Direction.DOWN, settings)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  394 */   public static final Item CRAFTING_TABLE = register(Blocks.CRAFTING_TABLE), FARMLAND = register(Blocks.FARMLAND); public static final Item FURNACE; static { CHEST = register(Blocks.CHEST, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  399 */   public static final Item LADDER = register(Blocks.LADDER), COBBLESTONE_STAIRS = register(Blocks.COBBLESTONE_STAIRS), SNOW = register(Blocks.SNOW), ICE = register(Blocks.ICE), SNOW_BLOCK = register(Blocks.SNOW_BLOCK), CACTUS = register(Blocks.CACTUS), CACTUS_FLOWER = register(Blocks.CACTUS_FLOWER), CLAY = register(Blocks.CLAY), JUKEBOX = register(Blocks.JUKEBOX), OAK_FENCE = register(Blocks.OAK_FENCE), SPRUCE_FENCE = register(Blocks.SPRUCE_FENCE), BIRCH_FENCE = register(Blocks.BIRCH_FENCE), JUNGLE_FENCE = register(Blocks.JUNGLE_FENCE), ACACIA_FENCE = register(Blocks.ACACIA_FENCE), CHERRY_FENCE = register(Blocks.CHERRY_FENCE), DARK_OAK_FENCE = register(Blocks.DARK_OAK_FENCE), PALE_OAK_FENCE = register(Blocks.PALE_OAK_FENCE), MANGROVE_FENCE = register(Blocks.MANGROVE_FENCE), BAMBOO_FENCE = register(Blocks.BAMBOO_FENCE), CRIMSON_FENCE = register(Blocks.CRIMSON_FENCE), WARPED_FENCE = register(Blocks.WARPED_FENCE), PUMPKIN = register(Blocks.PUMPKIN); public static final Item CARVED_PUMPKIN; static { FURNACE = register(Blocks.FURNACE, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  425 */   public static final Item JACK_O_LANTERN = register(Blocks.JACK_O_LANTERN), NETHERRACK = register(Blocks.NETHERRACK), SOUL_SAND = register(Blocks.SOUL_SAND), SOUL_SOIL = register(Blocks.SOUL_SOIL), BASALT = register(Blocks.BASALT), POLISHED_BASALT = register(Blocks.POLISHED_BASALT), SMOOTH_BASALT = register(Blocks.SMOOTH_BASALT); public static final Item SOUL_TORCH; static { CARVED_PUMPKIN = register(Blocks.CARVED_PUMPKIN, settings -> Waypoint.disableTracking(settings).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.HEAD).swappable(false).cameraOverlay(Identifier.ofVanilla("misc/pumpkinblur")).build())); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  440 */   public static final Item GLOWSTONE = register(Blocks.GLOWSTONE), INFESTED_STONE = register(Blocks.INFESTED_STONE), INFESTED_COBBLESTONE = register(Blocks.INFESTED_COBBLESTONE), INFESTED_STONE_BRICKS = register(Blocks.INFESTED_STONE_BRICKS), INFESTED_MOSSY_STONE_BRICKS = register(Blocks.INFESTED_MOSSY_STONE_BRICKS), INFESTED_CRACKED_STONE_BRICKS = register(Blocks.INFESTED_CRACKED_STONE_BRICKS), INFESTED_CHISELED_STONE_BRICKS = register(Blocks.INFESTED_CHISELED_STONE_BRICKS), INFESTED_DEEPSLATE = register(Blocks.INFESTED_DEEPSLATE), STONE_BRICKS = register(Blocks.STONE_BRICKS), MOSSY_STONE_BRICKS = register(Blocks.MOSSY_STONE_BRICKS), CRACKED_STONE_BRICKS = register(Blocks.CRACKED_STONE_BRICKS), CHISELED_STONE_BRICKS = register(Blocks.CHISELED_STONE_BRICKS), PACKED_MUD = register(Blocks.PACKED_MUD), MUD_BRICKS = register(Blocks.MUD_BRICKS), DEEPSLATE_BRICKS = register(Blocks.DEEPSLATE_BRICKS), CRACKED_DEEPSLATE_BRICKS = register(Blocks.CRACKED_DEEPSLATE_BRICKS), DEEPSLATE_TILES = register(Blocks.DEEPSLATE_TILES), CRACKED_DEEPSLATE_TILES = register(Blocks.CRACKED_DEEPSLATE_TILES), CHISELED_DEEPSLATE = register(Blocks.CHISELED_DEEPSLATE), REINFORCED_DEEPSLATE = register(Blocks.REINFORCED_DEEPSLATE), BROWN_MUSHROOM_BLOCK = register(Blocks.BROWN_MUSHROOM_BLOCK), RED_MUSHROOM_BLOCK = register(Blocks.RED_MUSHROOM_BLOCK), MUSHROOM_STEM = register(Blocks.MUSHROOM_STEM), IRON_BARS = register(Blocks.IRON_BARS), CHAIN = register(Blocks.CHAIN), GLASS_PANE = register(Blocks.GLASS_PANE), MELON = register(Blocks.MELON), VINE = register(Blocks.VINE), GLOW_LICHEN = register(Blocks.GLOW_LICHEN), RESIN_CLUMP = register("resin_clump", createBlockItemWithUniqueName(Blocks.RESIN_CLUMP)), RESIN_BLOCK = register(Blocks.RESIN_BLOCK), RESIN_BRICKS = register(Blocks.RESIN_BRICKS), RESIN_BRICK_STAIRS = register(Blocks.RESIN_BRICK_STAIRS), RESIN_BRICK_SLAB = register(Blocks.RESIN_BRICK_SLAB), RESIN_BRICK_WALL = register(Blocks.RESIN_BRICK_WALL), CHISELED_RESIN_BRICKS = register(Blocks.CHISELED_RESIN_BRICKS), BRICK_STAIRS = register(Blocks.BRICK_STAIRS), STONE_BRICK_STAIRS = register(Blocks.STONE_BRICK_STAIRS), MUD_BRICK_STAIRS = register(Blocks.MUD_BRICK_STAIRS), MYCELIUM = register(Blocks.MYCELIUM), LILY_PAD = register(Blocks.LILY_PAD, PlaceableOnWaterItem::new), NETHER_BRICKS = register(Blocks.NETHER_BRICKS), CRACKED_NETHER_BRICKS = register(Blocks.CRACKED_NETHER_BRICKS), CHISELED_NETHER_BRICKS = register(Blocks.CHISELED_NETHER_BRICKS), NETHER_BRICK_FENCE = register(Blocks.NETHER_BRICK_FENCE), NETHER_BRICK_STAIRS = register(Blocks.NETHER_BRICK_STAIRS), SCULK = register(Blocks.SCULK), SCULK_VEIN = register(Blocks.SCULK_VEIN), SCULK_CATALYST = register(Blocks.SCULK_CATALYST), SCULK_SHRIEKER = register(Blocks.SCULK_SHRIEKER), ENCHANTING_TABLE = register(Blocks.ENCHANTING_TABLE), END_PORTAL_FRAME = register(Blocks.END_PORTAL_FRAME), END_STONE = register(Blocks.END_STONE), END_STONE_BRICKS = register(Blocks.END_STONE_BRICKS), DRAGON_EGG = register(Blocks.DRAGON_EGG, (new Item.Settings()).rarity(Rarity.EPIC)), SANDSTONE_STAIRS = register(Blocks.SANDSTONE_STAIRS), ENDER_CHEST = register(Blocks.ENDER_CHEST), EMERALD_BLOCK = register(Blocks.EMERALD_BLOCK), OAK_STAIRS = register(Blocks.OAK_STAIRS), SPRUCE_STAIRS = register(Blocks.SPRUCE_STAIRS), BIRCH_STAIRS = register(Blocks.BIRCH_STAIRS), JUNGLE_STAIRS = register(Blocks.JUNGLE_STAIRS), ACACIA_STAIRS = register(Blocks.ACACIA_STAIRS), CHERRY_STAIRS = register(Blocks.CHERRY_STAIRS), DARK_OAK_STAIRS = register(Blocks.DARK_OAK_STAIRS), PALE_OAK_STAIRS = register(Blocks.PALE_OAK_STAIRS), MANGROVE_STAIRS = register(Blocks.MANGROVE_STAIRS), BAMBOO_STAIRS = register(Blocks.BAMBOO_STAIRS), BAMBOO_MOSAIC_STAIRS = register(Blocks.BAMBOO_MOSAIC_STAIRS), CRIMSON_STAIRS = register(Blocks.CRIMSON_STAIRS), WARPED_STAIRS = register(Blocks.WARPED_STAIRS), COMMAND_BLOCK = register(Blocks.COMMAND_BLOCK, OperatorOnlyBlockItem::new, (new Item.Settings()).rarity(Rarity.EPIC)), BEACON = register(Blocks.BEACON, (new Item.Settings()).rarity(Rarity.RARE)), COBBLESTONE_WALL = register(Blocks.COBBLESTONE_WALL), MOSSY_COBBLESTONE_WALL = register(Blocks.MOSSY_COBBLESTONE_WALL), BRICK_WALL = register(Blocks.BRICK_WALL), PRISMARINE_WALL = register(Blocks.PRISMARINE_WALL), RED_SANDSTONE_WALL = register(Blocks.RED_SANDSTONE_WALL), MOSSY_STONE_BRICK_WALL = register(Blocks.MOSSY_STONE_BRICK_WALL), GRANITE_WALL = register(Blocks.GRANITE_WALL), STONE_BRICK_WALL = register(Blocks.STONE_BRICK_WALL), MUD_BRICK_WALL = register(Blocks.MUD_BRICK_WALL), NETHER_BRICK_WALL = register(Blocks.NETHER_BRICK_WALL), ANDESITE_WALL = register(Blocks.ANDESITE_WALL), RED_NETHER_BRICK_WALL = register(Blocks.RED_NETHER_BRICK_WALL), SANDSTONE_WALL = register(Blocks.SANDSTONE_WALL), END_STONE_BRICK_WALL = register(Blocks.END_STONE_BRICK_WALL), DIORITE_WALL = register(Blocks.DIORITE_WALL), BLACKSTONE_WALL = register(Blocks.BLACKSTONE_WALL), POLISHED_BLACKSTONE_WALL = register(Blocks.POLISHED_BLACKSTONE_WALL), POLISHED_BLACKSTONE_BRICK_WALL = register(Blocks.POLISHED_BLACKSTONE_BRICK_WALL), COBBLED_DEEPSLATE_WALL = register(Blocks.COBBLED_DEEPSLATE_WALL), POLISHED_DEEPSLATE_WALL = register(Blocks.POLISHED_DEEPSLATE_WALL), DEEPSLATE_BRICK_WALL = register(Blocks.DEEPSLATE_BRICK_WALL), DEEPSLATE_TILE_WALL = register(Blocks.DEEPSLATE_TILE_WALL), ANVIL = register(Blocks.ANVIL), CHIPPED_ANVIL = register(Blocks.CHIPPED_ANVIL), DAMAGED_ANVIL = register(Blocks.DAMAGED_ANVIL), CHISELED_QUARTZ_BLOCK = register(Blocks.CHISELED_QUARTZ_BLOCK), QUARTZ_BLOCK = register(Blocks.QUARTZ_BLOCK), QUARTZ_BRICKS = register(Blocks.QUARTZ_BRICKS), QUARTZ_PILLAR = register(Blocks.QUARTZ_PILLAR), QUARTZ_STAIRS = register(Blocks.QUARTZ_STAIRS), WHITE_TERRACOTTA = register(Blocks.WHITE_TERRACOTTA), ORANGE_TERRACOTTA = register(Blocks.ORANGE_TERRACOTTA), MAGENTA_TERRACOTTA = register(Blocks.MAGENTA_TERRACOTTA), LIGHT_BLUE_TERRACOTTA = register(Blocks.LIGHT_BLUE_TERRACOTTA), YELLOW_TERRACOTTA = register(Blocks.YELLOW_TERRACOTTA), LIME_TERRACOTTA = register(Blocks.LIME_TERRACOTTA), PINK_TERRACOTTA = register(Blocks.PINK_TERRACOTTA), GRAY_TERRACOTTA = register(Blocks.GRAY_TERRACOTTA), LIGHT_GRAY_TERRACOTTA = register(Blocks.LIGHT_GRAY_TERRACOTTA), CYAN_TERRACOTTA = register(Blocks.CYAN_TERRACOTTA), PURPLE_TERRACOTTA = register(Blocks.PURPLE_TERRACOTTA), BLUE_TERRACOTTA = register(Blocks.BLUE_TERRACOTTA), BROWN_TERRACOTTA = register(Blocks.BROWN_TERRACOTTA), GREEN_TERRACOTTA = register(Blocks.GREEN_TERRACOTTA), RED_TERRACOTTA = register(Blocks.RED_TERRACOTTA), BLACK_TERRACOTTA = register(Blocks.BLACK_TERRACOTTA), BARRIER = register(Blocks.BARRIER, (new Item.Settings()).rarity(Rarity.EPIC)); public static final Item LIGHT; static { SOUL_TORCH = register(Blocks.SOUL_TORCH, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.SOUL_WALL_TORCH, Direction.DOWN, settings)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  564 */   public static final Item HAY_BLOCK = register(Blocks.HAY_BLOCK); public static final Item WHITE_CARPET; public static final Item ORANGE_CARPET; public static final Item MAGENTA_CARPET; public static final Item LIGHT_BLUE_CARPET; public static final Item YELLOW_CARPET; public static final Item LIME_CARPET; public static final Item PINK_CARPET; public static final Item GRAY_CARPET; public static final Item LIGHT_GRAY_CARPET; public static final Item CYAN_CARPET; public static final Item PURPLE_CARPET; public static final Item BLUE_CARPET; public static final Item BROWN_CARPET; public static final Item GREEN_CARPET; public static final Item RED_CARPET; public static final Item BLACK_CARPET; static { LIGHT = register(Blocks.LIGHT, settings -> settings.rarity(Rarity.EPIC).component(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT.with((Property)LightBlock.LEVEL_15, Integer.valueOf(15)))); }
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/*  570 */     WHITE_CARPET = register(Blocks.WHITE_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.WHITE)));
/*      */ 
/*      */ 
/*      */     
/*  574 */     ORANGE_CARPET = register(Blocks.ORANGE_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.ORANGE)));
/*      */ 
/*      */ 
/*      */     
/*  578 */     MAGENTA_CARPET = register(Blocks.MAGENTA_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.MAGENTA)));
/*      */ 
/*      */ 
/*      */     
/*  582 */     LIGHT_BLUE_CARPET = register(Blocks.LIGHT_BLUE_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.LIGHT_BLUE)));
/*      */ 
/*      */ 
/*      */     
/*  586 */     YELLOW_CARPET = register(Blocks.YELLOW_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.YELLOW)));
/*      */ 
/*      */ 
/*      */     
/*  590 */     LIME_CARPET = register(Blocks.LIME_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.LIME)));
/*      */ 
/*      */ 
/*      */     
/*  594 */     PINK_CARPET = register(Blocks.PINK_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.PINK)));
/*      */ 
/*      */ 
/*      */     
/*  598 */     GRAY_CARPET = register(Blocks.GRAY_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.GRAY)));
/*      */ 
/*      */ 
/*      */     
/*  602 */     LIGHT_GRAY_CARPET = register(Blocks.LIGHT_GRAY_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.LIGHT_GRAY)));
/*      */ 
/*      */ 
/*      */     
/*  606 */     CYAN_CARPET = register(Blocks.CYAN_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.CYAN)));
/*      */ 
/*      */ 
/*      */     
/*  610 */     PURPLE_CARPET = register(Blocks.PURPLE_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.PURPLE)));
/*      */ 
/*      */ 
/*      */     
/*  614 */     BLUE_CARPET = register(Blocks.BLUE_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.BLUE)));
/*      */ 
/*      */ 
/*      */     
/*  618 */     BROWN_CARPET = register(Blocks.BROWN_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.BROWN)));
/*      */ 
/*      */ 
/*      */     
/*  622 */     GREEN_CARPET = register(Blocks.GREEN_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.GREEN)));
/*      */ 
/*      */     
/*  625 */     RED_CARPET = register(Blocks.RED_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.RED)));
/*      */ 
/*      */ 
/*      */     
/*  629 */     BLACK_CARPET = register(Blocks.BLACK_CARPET, settings -> settings.component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofCarpet(DyeColor.BLACK))); } public static final Item TERRACOTTA = register(Blocks.TERRACOTTA), PACKED_ICE = register(Blocks.PACKED_ICE), DIRT_PATH = register(Blocks.DIRT_PATH), SUNFLOWER = register(Blocks.SUNFLOWER, TallBlockItem::new), LILAC = register(Blocks.LILAC, TallBlockItem::new), ROSE_BUSH = register(Blocks.ROSE_BUSH, TallBlockItem::new), PEONY = register(Blocks.PEONY, TallBlockItem::new), TALL_GRASS = register(Blocks.TALL_GRASS, TallBlockItem::new), LARGE_FERN = register(Blocks.LARGE_FERN, TallBlockItem::new), WHITE_STAINED_GLASS = register(Blocks.WHITE_STAINED_GLASS), ORANGE_STAINED_GLASS = register(Blocks.ORANGE_STAINED_GLASS), MAGENTA_STAINED_GLASS = register(Blocks.MAGENTA_STAINED_GLASS), LIGHT_BLUE_STAINED_GLASS = register(Blocks.LIGHT_BLUE_STAINED_GLASS), YELLOW_STAINED_GLASS = register(Blocks.YELLOW_STAINED_GLASS), LIME_STAINED_GLASS = register(Blocks.LIME_STAINED_GLASS), PINK_STAINED_GLASS = register(Blocks.PINK_STAINED_GLASS), GRAY_STAINED_GLASS = register(Blocks.GRAY_STAINED_GLASS), LIGHT_GRAY_STAINED_GLASS = register(Blocks.LIGHT_GRAY_STAINED_GLASS), CYAN_STAINED_GLASS = register(Blocks.CYAN_STAINED_GLASS), PURPLE_STAINED_GLASS = register(Blocks.PURPLE_STAINED_GLASS), BLUE_STAINED_GLASS = register(Blocks.BLUE_STAINED_GLASS), BROWN_STAINED_GLASS = register(Blocks.BROWN_STAINED_GLASS), GREEN_STAINED_GLASS = register(Blocks.GREEN_STAINED_GLASS), RED_STAINED_GLASS = register(Blocks.RED_STAINED_GLASS), BLACK_STAINED_GLASS = register(Blocks.BLACK_STAINED_GLASS), WHITE_STAINED_GLASS_PANE = register(Blocks.WHITE_STAINED_GLASS_PANE), ORANGE_STAINED_GLASS_PANE = register(Blocks.ORANGE_STAINED_GLASS_PANE), MAGENTA_STAINED_GLASS_PANE = register(Blocks.MAGENTA_STAINED_GLASS_PANE), LIGHT_BLUE_STAINED_GLASS_PANE = register(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE), YELLOW_STAINED_GLASS_PANE = register(Blocks.YELLOW_STAINED_GLASS_PANE), LIME_STAINED_GLASS_PANE = register(Blocks.LIME_STAINED_GLASS_PANE), PINK_STAINED_GLASS_PANE = register(Blocks.PINK_STAINED_GLASS_PANE), GRAY_STAINED_GLASS_PANE = register(Blocks.GRAY_STAINED_GLASS_PANE), LIGHT_GRAY_STAINED_GLASS_PANE = register(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE), CYAN_STAINED_GLASS_PANE = register(Blocks.CYAN_STAINED_GLASS_PANE), PURPLE_STAINED_GLASS_PANE = register(Blocks.PURPLE_STAINED_GLASS_PANE), BLUE_STAINED_GLASS_PANE = register(Blocks.BLUE_STAINED_GLASS_PANE), BROWN_STAINED_GLASS_PANE = register(Blocks.BROWN_STAINED_GLASS_PANE), GREEN_STAINED_GLASS_PANE = register(Blocks.GREEN_STAINED_GLASS_PANE), RED_STAINED_GLASS_PANE = register(Blocks.RED_STAINED_GLASS_PANE), BLACK_STAINED_GLASS_PANE = register(Blocks.BLACK_STAINED_GLASS_PANE), PRISMARINE = register(Blocks.PRISMARINE), PRISMARINE_BRICKS = register(Blocks.PRISMARINE_BRICKS), DARK_PRISMARINE = register(Blocks.DARK_PRISMARINE), PRISMARINE_STAIRS = register(Blocks.PRISMARINE_STAIRS), PRISMARINE_BRICK_STAIRS = register(Blocks.PRISMARINE_BRICK_STAIRS), DARK_PRISMARINE_STAIRS = register(Blocks.DARK_PRISMARINE_STAIRS), SEA_LANTERN = register(Blocks.SEA_LANTERN), RED_SANDSTONE = register(Blocks.RED_SANDSTONE), CHISELED_RED_SANDSTONE = register(Blocks.CHISELED_RED_SANDSTONE), CUT_RED_SANDSTONE = register(Blocks.CUT_RED_SANDSTONE), RED_SANDSTONE_STAIRS = register(Blocks.RED_SANDSTONE_STAIRS), REPEATING_COMMAND_BLOCK = register(Blocks.REPEATING_COMMAND_BLOCK, OperatorOnlyBlockItem::new, (new Item.Settings()).rarity(Rarity.EPIC)), CHAIN_COMMAND_BLOCK = register(Blocks.CHAIN_COMMAND_BLOCK, OperatorOnlyBlockItem::new, (new Item.Settings()).rarity(Rarity.EPIC)), MAGMA_BLOCK = register(Blocks.MAGMA_BLOCK), NETHER_WART_BLOCK = register(Blocks.NETHER_WART_BLOCK), WARPED_WART_BLOCK = register(Blocks.WARPED_WART_BLOCK), RED_NETHER_BRICKS = register(Blocks.RED_NETHER_BRICKS), BONE_BLOCK = register(Blocks.BONE_BLOCK), STRUCTURE_VOID = register(Blocks.STRUCTURE_VOID, (new Item.Settings()).rarity(Rarity.EPIC)), SHULKER_BOX = register(Blocks.SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), WHITE_SHULKER_BOX = register(Blocks.WHITE_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), ORANGE_SHULKER_BOX = register(Blocks.ORANGE_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), MAGENTA_SHULKER_BOX = register(Blocks.MAGENTA_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), LIGHT_BLUE_SHULKER_BOX = register(Blocks.LIGHT_BLUE_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), YELLOW_SHULKER_BOX = register(Blocks.YELLOW_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), LIME_SHULKER_BOX = register(Blocks.LIME_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), PINK_SHULKER_BOX = register(Blocks.PINK_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), GRAY_SHULKER_BOX = register(Blocks.GRAY_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), LIGHT_GRAY_SHULKER_BOX = register(Blocks.LIGHT_GRAY_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), CYAN_SHULKER_BOX = register(Blocks.CYAN_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), PURPLE_SHULKER_BOX = register(Blocks.PURPLE_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), BLUE_SHULKER_BOX = register(Blocks.BLUE_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), BROWN_SHULKER_BOX = register(Blocks.BROWN_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), GREEN_SHULKER_BOX = register(Blocks.GREEN_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), RED_SHULKER_BOX = register(Blocks.RED_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), BLACK_SHULKER_BOX = register(Blocks.BLACK_SHULKER_BOX, (new Item.Settings()).maxCount(1).component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)), WHITE_GLAZED_TERRACOTTA = register(Blocks.WHITE_GLAZED_TERRACOTTA), ORANGE_GLAZED_TERRACOTTA = register(Blocks.ORANGE_GLAZED_TERRACOTTA), MAGENTA_GLAZED_TERRACOTTA = register(Blocks.MAGENTA_GLAZED_TERRACOTTA), LIGHT_BLUE_GLAZED_TERRACOTTA = register(Blocks.LIGHT_BLUE_GLAZED_TERRACOTTA), YELLOW_GLAZED_TERRACOTTA = register(Blocks.YELLOW_GLAZED_TERRACOTTA), LIME_GLAZED_TERRACOTTA = register(Blocks.LIME_GLAZED_TERRACOTTA), PINK_GLAZED_TERRACOTTA = register(Blocks.PINK_GLAZED_TERRACOTTA), GRAY_GLAZED_TERRACOTTA = register(Blocks.GRAY_GLAZED_TERRACOTTA), LIGHT_GRAY_GLAZED_TERRACOTTA = register(Blocks.LIGHT_GRAY_GLAZED_TERRACOTTA), CYAN_GLAZED_TERRACOTTA = register(Blocks.CYAN_GLAZED_TERRACOTTA), PURPLE_GLAZED_TERRACOTTA = register(Blocks.PURPLE_GLAZED_TERRACOTTA), BLUE_GLAZED_TERRACOTTA = register(Blocks.BLUE_GLAZED_TERRACOTTA), BROWN_GLAZED_TERRACOTTA = register(Blocks.BROWN_GLAZED_TERRACOTTA), GREEN_GLAZED_TERRACOTTA = register(Blocks.GREEN_GLAZED_TERRACOTTA), RED_GLAZED_TERRACOTTA = register(Blocks.RED_GLAZED_TERRACOTTA), BLACK_GLAZED_TERRACOTTA = register(Blocks.BLACK_GLAZED_TERRACOTTA), WHITE_CONCRETE = register(Blocks.WHITE_CONCRETE), ORANGE_CONCRETE = register(Blocks.ORANGE_CONCRETE), MAGENTA_CONCRETE = register(Blocks.MAGENTA_CONCRETE), LIGHT_BLUE_CONCRETE = register(Blocks.LIGHT_BLUE_CONCRETE), YELLOW_CONCRETE = register(Blocks.YELLOW_CONCRETE), LIME_CONCRETE = register(Blocks.LIME_CONCRETE), PINK_CONCRETE = register(Blocks.PINK_CONCRETE), GRAY_CONCRETE = register(Blocks.GRAY_CONCRETE), LIGHT_GRAY_CONCRETE = register(Blocks.LIGHT_GRAY_CONCRETE), CYAN_CONCRETE = register(Blocks.CYAN_CONCRETE), PURPLE_CONCRETE = register(Blocks.PURPLE_CONCRETE), BLUE_CONCRETE = register(Blocks.BLUE_CONCRETE), BROWN_CONCRETE = register(Blocks.BROWN_CONCRETE), GREEN_CONCRETE = register(Blocks.GREEN_CONCRETE), RED_CONCRETE = register(Blocks.RED_CONCRETE), BLACK_CONCRETE = register(Blocks.BLACK_CONCRETE), WHITE_CONCRETE_POWDER = register(Blocks.WHITE_CONCRETE_POWDER), ORANGE_CONCRETE_POWDER = register(Blocks.ORANGE_CONCRETE_POWDER), MAGENTA_CONCRETE_POWDER = register(Blocks.MAGENTA_CONCRETE_POWDER), LIGHT_BLUE_CONCRETE_POWDER = register(Blocks.LIGHT_BLUE_CONCRETE_POWDER), YELLOW_CONCRETE_POWDER = register(Blocks.YELLOW_CONCRETE_POWDER), LIME_CONCRETE_POWDER = register(Blocks.LIME_CONCRETE_POWDER), PINK_CONCRETE_POWDER = register(Blocks.PINK_CONCRETE_POWDER), GRAY_CONCRETE_POWDER = register(Blocks.GRAY_CONCRETE_POWDER), LIGHT_GRAY_CONCRETE_POWDER = register(Blocks.LIGHT_GRAY_CONCRETE_POWDER), CYAN_CONCRETE_POWDER = register(Blocks.CYAN_CONCRETE_POWDER), PURPLE_CONCRETE_POWDER = register(Blocks.PURPLE_CONCRETE_POWDER), BLUE_CONCRETE_POWDER = register(Blocks.BLUE_CONCRETE_POWDER), BROWN_CONCRETE_POWDER = register(Blocks.BROWN_CONCRETE_POWDER), GREEN_CONCRETE_POWDER = register(Blocks.GREEN_CONCRETE_POWDER), RED_CONCRETE_POWDER = register(Blocks.RED_CONCRETE_POWDER), BLACK_CONCRETE_POWDER = register(Blocks.BLACK_CONCRETE_POWDER), TURTLE_EGG = register(Blocks.TURTLE_EGG);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item SNIFFER_EGG;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  793 */   public static final Item DRIED_GHAST = register(Blocks.DRIED_GHAST), DEAD_TUBE_CORAL_BLOCK = register(Blocks.DEAD_TUBE_CORAL_BLOCK), DEAD_BRAIN_CORAL_BLOCK = register(Blocks.DEAD_BRAIN_CORAL_BLOCK), DEAD_BUBBLE_CORAL_BLOCK = register(Blocks.DEAD_BUBBLE_CORAL_BLOCK), DEAD_FIRE_CORAL_BLOCK = register(Blocks.DEAD_FIRE_CORAL_BLOCK), DEAD_HORN_CORAL_BLOCK = register(Blocks.DEAD_HORN_CORAL_BLOCK), TUBE_CORAL_BLOCK = register(Blocks.TUBE_CORAL_BLOCK), BRAIN_CORAL_BLOCK = register(Blocks.BRAIN_CORAL_BLOCK), BUBBLE_CORAL_BLOCK = register(Blocks.BUBBLE_CORAL_BLOCK), FIRE_CORAL_BLOCK = register(Blocks.FIRE_CORAL_BLOCK), HORN_CORAL_BLOCK = register(Blocks.HORN_CORAL_BLOCK), TUBE_CORAL = register(Blocks.TUBE_CORAL), BRAIN_CORAL = register(Blocks.BRAIN_CORAL), BUBBLE_CORAL = register(Blocks.BUBBLE_CORAL), FIRE_CORAL = register(Blocks.FIRE_CORAL), HORN_CORAL = register(Blocks.HORN_CORAL), DEAD_BRAIN_CORAL = register(Blocks.DEAD_BRAIN_CORAL), DEAD_BUBBLE_CORAL = register(Blocks.DEAD_BUBBLE_CORAL), DEAD_FIRE_CORAL = register(Blocks.DEAD_FIRE_CORAL), DEAD_HORN_CORAL = register(Blocks.DEAD_HORN_CORAL), DEAD_TUBE_CORAL = register(Blocks.DEAD_TUBE_CORAL); public static final Item TUBE_CORAL_FAN; public static final Item BRAIN_CORAL_FAN; public static final Item BUBBLE_CORAL_FAN; public static final Item FIRE_CORAL_FAN; public static final Item HORN_CORAL_FAN; public static final Item DEAD_TUBE_CORAL_FAN; public static final Item DEAD_BRAIN_CORAL_FAN; public static final Item DEAD_BUBBLE_CORAL_FAN; public static final Item DEAD_FIRE_CORAL_FAN; public static final Item DEAD_HORN_CORAL_FAN; static { SNIFFER_EGG = register(Blocks.SNIFFER_EGG, settings -> settings.rarity(Rarity.UNCOMMON)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/*  817 */     TUBE_CORAL_FAN = register(Blocks.TUBE_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.TUBE_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */     
/*  821 */     BRAIN_CORAL_FAN = register(Blocks.BRAIN_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.BRAIN_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */     
/*  825 */     BUBBLE_CORAL_FAN = register(Blocks.BUBBLE_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.BUBBLE_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */     
/*  829 */     FIRE_CORAL_FAN = register(Blocks.FIRE_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.FIRE_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */     
/*  833 */     HORN_CORAL_FAN = register(Blocks.HORN_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.HORN_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  838 */     DEAD_TUBE_CORAL_FAN = register(Blocks.DEAD_TUBE_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.DEAD_TUBE_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  844 */     DEAD_BRAIN_CORAL_FAN = register(Blocks.DEAD_BRAIN_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.DEAD_BRAIN_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  850 */     DEAD_BUBBLE_CORAL_FAN = register(Blocks.DEAD_BUBBLE_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.DEAD_BUBBLE_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  856 */     DEAD_FIRE_CORAL_FAN = register(Blocks.DEAD_FIRE_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.DEAD_FIRE_CORAL_WALL_FAN, Direction.DOWN, settings));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  862 */     DEAD_HORN_CORAL_FAN = register(Blocks.DEAD_HORN_CORAL_FAN, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.DEAD_HORN_CORAL_WALL_FAN, Direction.DOWN, settings)); } public static final Item BLUE_ICE = register(Blocks.BLUE_ICE), CONDUIT = register(Blocks.CONDUIT, (new Item.Settings()).rarity(Rarity.UNCOMMON)), POLISHED_GRANITE_STAIRS = register(Blocks.POLISHED_GRANITE_STAIRS), SMOOTH_RED_SANDSTONE_STAIRS = register(Blocks.SMOOTH_RED_SANDSTONE_STAIRS), MOSSY_STONE_BRICK_STAIRS = register(Blocks.MOSSY_STONE_BRICK_STAIRS), POLISHED_DIORITE_STAIRS = register(Blocks.POLISHED_DIORITE_STAIRS), MOSSY_COBBLESTONE_STAIRS = register(Blocks.MOSSY_COBBLESTONE_STAIRS), END_STONE_BRICK_STAIRS = register(Blocks.END_STONE_BRICK_STAIRS), STONE_STAIRS = register(Blocks.STONE_STAIRS), SMOOTH_SANDSTONE_STAIRS = register(Blocks.SMOOTH_SANDSTONE_STAIRS), SMOOTH_QUARTZ_STAIRS = register(Blocks.SMOOTH_QUARTZ_STAIRS), GRANITE_STAIRS = register(Blocks.GRANITE_STAIRS), ANDESITE_STAIRS = register(Blocks.ANDESITE_STAIRS), RED_NETHER_BRICK_STAIRS = register(Blocks.RED_NETHER_BRICK_STAIRS), POLISHED_ANDESITE_STAIRS = register(Blocks.POLISHED_ANDESITE_STAIRS), DIORITE_STAIRS = register(Blocks.DIORITE_STAIRS), COBBLED_DEEPSLATE_STAIRS = register(Blocks.COBBLED_DEEPSLATE_STAIRS), POLISHED_DEEPSLATE_STAIRS = register(Blocks.POLISHED_DEEPSLATE_STAIRS), DEEPSLATE_BRICK_STAIRS = register(Blocks.DEEPSLATE_BRICK_STAIRS), DEEPSLATE_TILE_STAIRS = register(Blocks.DEEPSLATE_TILE_STAIRS), POLISHED_GRANITE_SLAB = register(Blocks.POLISHED_GRANITE_SLAB), SMOOTH_RED_SANDSTONE_SLAB = register(Blocks.SMOOTH_RED_SANDSTONE_SLAB), MOSSY_STONE_BRICK_SLAB = register(Blocks.MOSSY_STONE_BRICK_SLAB), POLISHED_DIORITE_SLAB = register(Blocks.POLISHED_DIORITE_SLAB), MOSSY_COBBLESTONE_SLAB = register(Blocks.MOSSY_COBBLESTONE_SLAB), END_STONE_BRICK_SLAB = register(Blocks.END_STONE_BRICK_SLAB), SMOOTH_SANDSTONE_SLAB = register(Blocks.SMOOTH_SANDSTONE_SLAB), SMOOTH_QUARTZ_SLAB = register(Blocks.SMOOTH_QUARTZ_SLAB), GRANITE_SLAB = register(Blocks.GRANITE_SLAB), ANDESITE_SLAB = register(Blocks.ANDESITE_SLAB), RED_NETHER_BRICK_SLAB = register(Blocks.RED_NETHER_BRICK_SLAB), POLISHED_ANDESITE_SLAB = register(Blocks.POLISHED_ANDESITE_SLAB), DIORITE_SLAB = register(Blocks.DIORITE_SLAB), COBBLED_DEEPSLATE_SLAB = register(Blocks.COBBLED_DEEPSLATE_SLAB), POLISHED_DEEPSLATE_SLAB = register(Blocks.POLISHED_DEEPSLATE_SLAB), DEEPSLATE_BRICK_SLAB = register(Blocks.DEEPSLATE_BRICK_SLAB), DEEPSLATE_TILE_SLAB = register(Blocks.DEEPSLATE_TILE_SLAB), SCAFFOLDING = register(Blocks.SCAFFOLDING, ScaffoldingItem::new), REDSTONE = register("redstone", createBlockItemWithUniqueName(Blocks.REDSTONE_WIRE), (new Item.Settings()).trimMaterial(ArmorTrimMaterials.REDSTONE));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item REDSTONE_TORCH;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  908 */   public static final Item REDSTONE_BLOCK = register(Blocks.REDSTONE_BLOCK), REPEATER = register(Blocks.REPEATER), COMPARATOR = register(Blocks.COMPARATOR), PISTON = register(Blocks.PISTON), STICKY_PISTON = register(Blocks.STICKY_PISTON), SLIME_BLOCK = register(Blocks.SLIME_BLOCK), HONEY_BLOCK = register(Blocks.HONEY_BLOCK), OBSERVER = register(Blocks.OBSERVER); public static final Item HOPPER; public static final Item DISPENSER; public static final Item DROPPER; static { REDSTONE_TORCH = register(Blocks.REDSTONE_TORCH, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.REDSTONE_WALL_TORCH, Direction.DOWN, settings)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/*  919 */     HOPPER = register(Blocks.HOPPER, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT));
/*      */ 
/*      */     
/*  922 */     DISPENSER = register(Blocks.DISPENSER, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT));
/*      */ 
/*      */     
/*  925 */     DROPPER = register(Blocks.DROPPER, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); } public static final Item LECTERN = register(Blocks.LECTERN), TARGET = register(Blocks.TARGET), LEVER = register(Blocks.LEVER), LIGHTNING_ROD = register(Blocks.LIGHTNING_ROD), DAYLIGHT_DETECTOR = register(Blocks.DAYLIGHT_DETECTOR), SCULK_SENSOR = register(Blocks.SCULK_SENSOR), CALIBRATED_SCULK_SENSOR = register(Blocks.CALIBRATED_SCULK_SENSOR), TRIPWIRE_HOOK = register(Blocks.TRIPWIRE_HOOK);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item TRAPPED_CHEST;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  936 */   public static final Item TNT = register(Blocks.TNT), REDSTONE_LAMP = register(Blocks.REDSTONE_LAMP), NOTE_BLOCK = register(Blocks.NOTE_BLOCK), STONE_BUTTON = register(Blocks.STONE_BUTTON), POLISHED_BLACKSTONE_BUTTON = register(Blocks.POLISHED_BLACKSTONE_BUTTON), OAK_BUTTON = register(Blocks.OAK_BUTTON), SPRUCE_BUTTON = register(Blocks.SPRUCE_BUTTON), BIRCH_BUTTON = register(Blocks.BIRCH_BUTTON), JUNGLE_BUTTON = register(Blocks.JUNGLE_BUTTON), ACACIA_BUTTON = register(Blocks.ACACIA_BUTTON), CHERRY_BUTTON = register(Blocks.CHERRY_BUTTON), DARK_OAK_BUTTON = register(Blocks.DARK_OAK_BUTTON), PALE_OAK_BUTTON = register(Blocks.PALE_OAK_BUTTON), MANGROVE_BUTTON = register(Blocks.MANGROVE_BUTTON), BAMBOO_BUTTON = register(Blocks.BAMBOO_BUTTON), CRIMSON_BUTTON = register(Blocks.CRIMSON_BUTTON), WARPED_BUTTON = register(Blocks.WARPED_BUTTON), STONE_PRESSURE_PLATE = register(Blocks.STONE_PRESSURE_PLATE), POLISHED_BLACKSTONE_PRESSURE_PLATE = register(Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE), LIGHT_WEIGHTED_PRESSURE_PLATE = register(Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE), HEAVY_WEIGHTED_PRESSURE_PLATE = register(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE), OAK_PRESSURE_PLATE = register(Blocks.OAK_PRESSURE_PLATE), SPRUCE_PRESSURE_PLATE = register(Blocks.SPRUCE_PRESSURE_PLATE), BIRCH_PRESSURE_PLATE = register(Blocks.BIRCH_PRESSURE_PLATE), JUNGLE_PRESSURE_PLATE = register(Blocks.JUNGLE_PRESSURE_PLATE), ACACIA_PRESSURE_PLATE = register(Blocks.ACACIA_PRESSURE_PLATE), CHERRY_PRESSURE_PLATE = register(Blocks.CHERRY_PRESSURE_PLATE), DARK_OAK_PRESSURE_PLATE = register(Blocks.DARK_OAK_PRESSURE_PLATE), PALE_OAK_PRESSURE_PLATE = register(Blocks.PALE_OAK_PRESSURE_PLATE), MANGROVE_PRESSURE_PLATE = register(Blocks.MANGROVE_PRESSURE_PLATE), BAMBOO_PRESSURE_PLATE = register(Blocks.BAMBOO_PRESSURE_PLATE), CRIMSON_PRESSURE_PLATE = register(Blocks.CRIMSON_PRESSURE_PLATE), WARPED_PRESSURE_PLATE = register(Blocks.WARPED_PRESSURE_PLATE), IRON_DOOR = register(Blocks.IRON_DOOR, TallBlockItem::new), OAK_DOOR = register(Blocks.OAK_DOOR, TallBlockItem::new), SPRUCE_DOOR = register(Blocks.SPRUCE_DOOR, TallBlockItem::new), BIRCH_DOOR = register(Blocks.BIRCH_DOOR, TallBlockItem::new), JUNGLE_DOOR = register(Blocks.JUNGLE_DOOR, TallBlockItem::new), ACACIA_DOOR = register(Blocks.ACACIA_DOOR, TallBlockItem::new), CHERRY_DOOR = register(Blocks.CHERRY_DOOR, TallBlockItem::new), DARK_OAK_DOOR = register(Blocks.DARK_OAK_DOOR, TallBlockItem::new), PALE_OAK_DOOR = register(Blocks.PALE_OAK_DOOR, TallBlockItem::new), MANGROVE_DOOR = register(Blocks.MANGROVE_DOOR, TallBlockItem::new), BAMBOO_DOOR = register(Blocks.BAMBOO_DOOR, TallBlockItem::new), CRIMSON_DOOR = register(Blocks.CRIMSON_DOOR, TallBlockItem::new), WARPED_DOOR = register(Blocks.WARPED_DOOR, TallBlockItem::new), COPPER_DOOR = register(Blocks.COPPER_DOOR, TallBlockItem::new), EXPOSED_COPPER_DOOR = register(Blocks.EXPOSED_COPPER_DOOR, TallBlockItem::new), WEATHERED_COPPER_DOOR = register(Blocks.WEATHERED_COPPER_DOOR, TallBlockItem::new), OXIDIZED_COPPER_DOOR = register(Blocks.OXIDIZED_COPPER_DOOR, TallBlockItem::new), WAXED_COPPER_DOOR = register(Blocks.WAXED_COPPER_DOOR, TallBlockItem::new), WAXED_EXPOSED_COPPER_DOOR = register(Blocks.WAXED_EXPOSED_COPPER_DOOR, TallBlockItem::new), WAXED_WEATHERED_COPPER_DOOR = register(Blocks.WAXED_WEATHERED_COPPER_DOOR, TallBlockItem::new), WAXED_OXIDIZED_COPPER_DOOR = register(Blocks.WAXED_OXIDIZED_COPPER_DOOR, TallBlockItem::new), IRON_TRAPDOOR = register(Blocks.IRON_TRAPDOOR), OAK_TRAPDOOR = register(Blocks.OAK_TRAPDOOR), SPRUCE_TRAPDOOR = register(Blocks.SPRUCE_TRAPDOOR), BIRCH_TRAPDOOR = register(Blocks.BIRCH_TRAPDOOR), JUNGLE_TRAPDOOR = register(Blocks.JUNGLE_TRAPDOOR), ACACIA_TRAPDOOR = register(Blocks.ACACIA_TRAPDOOR), CHERRY_TRAPDOOR = register(Blocks.CHERRY_TRAPDOOR), DARK_OAK_TRAPDOOR = register(Blocks.DARK_OAK_TRAPDOOR), PALE_OAK_TRAPDOOR = register(Blocks.PALE_OAK_TRAPDOOR), MANGROVE_TRAPDOOR = register(Blocks.MANGROVE_TRAPDOOR), BAMBOO_TRAPDOOR = register(Blocks.BAMBOO_TRAPDOOR), CRIMSON_TRAPDOOR = register(Blocks.CRIMSON_TRAPDOOR), WARPED_TRAPDOOR = register(Blocks.WARPED_TRAPDOOR), COPPER_TRAPDOOR = register(Blocks.COPPER_TRAPDOOR), EXPOSED_COPPER_TRAPDOOR = register(Blocks.EXPOSED_COPPER_TRAPDOOR), WEATHERED_COPPER_TRAPDOOR = register(Blocks.WEATHERED_COPPER_TRAPDOOR), OXIDIZED_COPPER_TRAPDOOR = register(Blocks.OXIDIZED_COPPER_TRAPDOOR), WAXED_COPPER_TRAPDOOR = register(Blocks.WAXED_COPPER_TRAPDOOR), WAXED_EXPOSED_COPPER_TRAPDOOR = register(Blocks.WAXED_EXPOSED_COPPER_TRAPDOOR), WAXED_WEATHERED_COPPER_TRAPDOOR = register(Blocks.WAXED_WEATHERED_COPPER_TRAPDOOR), WAXED_OXIDIZED_COPPER_TRAPDOOR = register(Blocks.WAXED_OXIDIZED_COPPER_TRAPDOOR), OAK_FENCE_GATE = register(Blocks.OAK_FENCE_GATE), SPRUCE_FENCE_GATE = register(Blocks.SPRUCE_FENCE_GATE), BIRCH_FENCE_GATE = register(Blocks.BIRCH_FENCE_GATE), JUNGLE_FENCE_GATE = register(Blocks.JUNGLE_FENCE_GATE), ACACIA_FENCE_GATE = register(Blocks.ACACIA_FENCE_GATE), CHERRY_FENCE_GATE = register(Blocks.CHERRY_FENCE_GATE), DARK_OAK_FENCE_GATE = register(Blocks.DARK_OAK_FENCE_GATE), PALE_OAK_FENCE_GATE = register(Blocks.PALE_OAK_FENCE_GATE), MANGROVE_FENCE_GATE = register(Blocks.MANGROVE_FENCE_GATE), BAMBOO_FENCE_GATE = register(Blocks.BAMBOO_FENCE_GATE), CRIMSON_FENCE_GATE = register(Blocks.CRIMSON_FENCE_GATE), WARPED_FENCE_GATE = register(Blocks.WARPED_FENCE_GATE), POWERED_RAIL = register(Blocks.POWERED_RAIL), DETECTOR_RAIL = register(Blocks.DETECTOR_RAIL), RAIL = register(Blocks.RAIL), ACTIVATOR_RAIL = register(Blocks.ACTIVATOR_RAIL), SADDLE = register("saddle", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofSaddle())), WHITE_HARNESS = register("white_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.WHITE))), ORANGE_HARNESS = register("orange_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.ORANGE))), MAGENTA_HARNESS = register("magenta_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.MAGENTA))), LIGHT_BLUE_HARNESS = register("light_blue_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.LIGHT_BLUE))), YELLOW_HARNESS = register("yellow_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.YELLOW))), LIME_HARNESS = register("lime_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.LIME))), PINK_HARNESS = register("pink_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.PINK))), GRAY_HARNESS = register("gray_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.GRAY))), LIGHT_GRAY_HARNESS = register("light_gray_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.LIGHT_GRAY))), CYAN_HARNESS = register("cyan_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.CYAN))), PURPLE_HARNESS = register("purple_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.PURPLE))), BLUE_HARNESS = register("blue_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.BLUE))), BROWN_HARNESS = register("brown_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.BROWN))), GREEN_HARNESS = register("green_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.GREEN))), RED_HARNESS = register("red_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.RED))), BLACK_HARNESS = register("black_harness", (new Item.Settings()).maxCount(1).component(DataComponentTypes.EQUIPPABLE, EquippableComponent.ofHarness(DyeColor.BLACK))); public static final Item MINECART; public static final Item CHEST_MINECART; public static final Item FURNACE_MINECART; public static final Item TNT_MINECART; public static final Item HOPPER_MINECART; public static final Item CARROT_ON_A_STICK; public static final Item WARPED_FUNGUS_ON_A_STICK; static { TRAPPED_CHEST = register(Blocks.TRAPPED_CHEST, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 1078 */     MINECART = register("minecart", settings -> new MinecartItem(EntityType.MINECART, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1080 */     CHEST_MINECART = register("chest_minecart", settings -> new MinecartItem(EntityType.CHEST_MINECART, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1083 */     FURNACE_MINECART = register("furnace_minecart", settings -> new MinecartItem(EntityType.FURNACE_MINECART, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1086 */     TNT_MINECART = register("tnt_minecart", settings -> new MinecartItem(EntityType.TNT_MINECART, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1089 */     HOPPER_MINECART = register("hopper_minecart", settings -> new MinecartItem(EntityType.HOPPER_MINECART, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1092 */     CARROT_ON_A_STICK = register("carrot_on_a_stick", settings -> new OnAStickItem<>(EntityType.PIG, 7, settings), (new Item.Settings()).maxDamage(25));
/*      */ 
/*      */     
/* 1095 */     WARPED_FUNGUS_ON_A_STICK = register("warped_fungus_on_a_stick", settings -> new OnAStickItem<>(EntityType.STRIDER, 1, settings), (new Item.Settings()).maxDamage(100)); } public static final Item PHANTOM_MEMBRANE = register("phantom_membrane"), ELYTRA = register("elytra", (new Item.Settings()).maxDamage(432).rarity(Rarity.EPIC).<Unit>component(DataComponentTypes.GLIDER, Unit.INSTANCE).<EquippableComponent>component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(EquipmentSlot.CHEST).equipSound(SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA).model(EquipmentAssetKeys.ELYTRA).damageOnHurt(false).build()).repairable(PHANTOM_MEMBRANE)); public static final Item OAK_BOAT; public static final Item OAK_CHEST_BOAT; public static final Item SPRUCE_BOAT;
/*      */   public static final Item SPRUCE_CHEST_BOAT;
/*      */   public static final Item BIRCH_BOAT;
/*      */   public static final Item BIRCH_CHEST_BOAT;
/*      */   public static final Item JUNGLE_BOAT;
/*      */   public static final Item JUNGLE_CHEST_BOAT;
/*      */   public static final Item ACACIA_BOAT;
/*      */   public static final Item ACACIA_CHEST_BOAT;
/*      */   public static final Item CHERRY_BOAT;
/*      */   public static final Item CHERRY_CHEST_BOAT;
/*      */   public static final Item DARK_OAK_BOAT;
/*      */   public static final Item DARK_OAK_CHEST_BOAT;
/*      */   public static final Item PALE_OAK_BOAT;
/*      */   public static final Item PALE_OAK_CHEST_BOAT;
/*      */   public static final Item MANGROVE_BOAT;
/*      */   public static final Item MANGROVE_CHEST_BOAT;
/*      */   public static final Item BAMBOO_RAFT;
/*      */   public static final Item BAMBOO_CHEST_RAFT;
/*      */   
/* 1114 */   static { OAK_BOAT = register("oak_boat", settings -> new BoatItem(EntityType.OAK_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1116 */     OAK_CHEST_BOAT = register("oak_chest_boat", settings -> new BoatItem(EntityType.OAK_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1118 */     SPRUCE_BOAT = register("spruce_boat", settings -> new BoatItem(EntityType.SPRUCE_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1120 */     SPRUCE_CHEST_BOAT = register("spruce_chest_boat", settings -> new BoatItem(EntityType.SPRUCE_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1122 */     BIRCH_BOAT = register("birch_boat", settings -> new BoatItem(EntityType.BIRCH_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1124 */     BIRCH_CHEST_BOAT = register("birch_chest_boat", settings -> new BoatItem(EntityType.BIRCH_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1126 */     JUNGLE_BOAT = register("jungle_boat", settings -> new BoatItem(EntityType.JUNGLE_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1128 */     JUNGLE_CHEST_BOAT = register("jungle_chest_boat", settings -> new BoatItem(EntityType.JUNGLE_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1130 */     ACACIA_BOAT = register("acacia_boat", settings -> new BoatItem(EntityType.ACACIA_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1132 */     ACACIA_CHEST_BOAT = register("acacia_chest_boat", settings -> new BoatItem(EntityType.ACACIA_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1134 */     CHERRY_BOAT = register("cherry_boat", settings -> new BoatItem(EntityType.CHERRY_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1136 */     CHERRY_CHEST_BOAT = register("cherry_chest_boat", settings -> new BoatItem(EntityType.CHERRY_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1139 */     DARK_OAK_BOAT = register("dark_oak_boat", settings -> new BoatItem(EntityType.DARK_OAK_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1142 */     DARK_OAK_CHEST_BOAT = register("dark_oak_chest_boat", settings -> new BoatItem(EntityType.DARK_OAK_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1145 */     PALE_OAK_BOAT = register("pale_oak_boat", settings -> new BoatItem(EntityType.PALE_OAK_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1148 */     PALE_OAK_CHEST_BOAT = register("pale_oak_chest_boat", settings -> new BoatItem(EntityType.PALE_OAK_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1151 */     MANGROVE_BOAT = register("mangrove_boat", settings -> new BoatItem(EntityType.MANGROVE_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */ 
/*      */     
/* 1154 */     MANGROVE_CHEST_BOAT = register("mangrove_chest_boat", settings -> new BoatItem(EntityType.MANGROVE_CHEST_BOAT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1156 */     BAMBOO_RAFT = register("bamboo_raft", settings -> new BoatItem(EntityType.BAMBOO_RAFT, settings), (new Item.Settings()).maxCount(1));
/*      */     
/* 1158 */     BAMBOO_CHEST_RAFT = register("bamboo_chest_raft", settings -> new BoatItem(EntityType.BAMBOO_CHEST_RAFT, settings), (new Item.Settings()).maxCount(1)); } public static final Item STRUCTURE_BLOCK = register(Blocks.STRUCTURE_BLOCK, OperatorOnlyBlockItem::new, (new Item.Settings()).rarity(Rarity.EPIC)), JIGSAW = register(Blocks.JIGSAW, OperatorOnlyBlockItem::new, (new Item.Settings()).rarity(Rarity.EPIC)), TEST_BLOCK = register(Blocks.TEST_BLOCK, OperatorOnlyBlockItem::new, (new Item.Settings()).rarity(Rarity.EPIC).component(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT.with((Property)TestBlock.MODE, (Comparable)TestBlockMode.START))), TEST_INSTANCE_BLOCK = register(Blocks.TEST_INSTANCE_BLOCK, OperatorOnlyBlockItem::new, (new Item.Settings()).rarity(Rarity.EPIC)), TURTLE_HELMET = register("turtle_helmet", (new Item.Settings()).armor(ArmorMaterials.TURTLE_SCUTE, EquipmentType.HELMET)), TURTLE_SCUTE = register("turtle_scute"), ARMADILLO_SCUTE = register("armadillo_scute"), WOLF_ARMOR = register("wolf_armor", (new Item.Settings()).wolfArmor(ArmorMaterials.ARMADILLO_SCUTE)), FLINT_AND_STEEL = register("flint_and_steel", FlintAndSteelItem::new, (new Item.Settings()).maxDamage(64)), BOWL = register("bowl"), APPLE = register("apple", (new Item.Settings()).food(FoodComponents.APPLE)), BOW = register("bow", BowItem::new, (new Item.Settings()).maxDamage(384).enchantable(1)), ARROW = register("arrow", ArrowItem::new), COAL = register("coal"), CHARCOAL = register("charcoal"), DIAMOND = register("diamond", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.DIAMOND)), EMERALD = register("emerald", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.EMERALD)), LAPIS_LAZULI = register("lapis_lazuli", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.LAPIS)), QUARTZ = register("quartz", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.QUARTZ)), AMETHYST_SHARD = register("amethyst_shard", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.AMETHYST)), RAW_IRON = register("raw_iron"), IRON_INGOT = register("iron_ingot", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.IRON)), RAW_COPPER = register("raw_copper"), COPPER_INGOT = register("copper_ingot", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.COPPER)), RAW_GOLD = register("raw_gold"), GOLD_INGOT = register("gold_ingot", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.GOLD)), NETHERITE_INGOT = register("netherite_ingot", (new Item.Settings()).fireproof().trimMaterial(ArmorTrimMaterials.NETHERITE)), NETHERITE_SCRAP = register("netherite_scrap", (new Item.Settings()).fireproof()), WOODEN_SWORD = register("wooden_sword", (new Item.Settings()).sword(ToolMaterial.WOOD, 3.0F, -2.4F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item WOODEN_SHOVEL;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1193 */   public static final Item WOODEN_PICKAXE = register("wooden_pickaxe", (new Item.Settings()).pickaxe(ToolMaterial.WOOD, 1.0F, -2.8F)); public static final Item WOODEN_AXE; public static final Item WOODEN_HOE; static { WOODEN_SHOVEL = register("wooden_shovel", settings -> new ShovelItem(ToolMaterial.WOOD, 1.5F, -3.0F, settings)); }
/*      */   
/* 1195 */   static { WOODEN_AXE = register("wooden_axe", settings -> new AxeItem(ToolMaterial.WOOD, 6.0F, -3.2F, settings));
/* 1196 */     WOODEN_HOE = register("wooden_hoe", settings -> new HoeItem(ToolMaterial.WOOD, 0.0F, -3.0F, settings)); } public static final Item STONE_SWORD = register("stone_sword", (new Item.Settings()).sword(ToolMaterial.STONE, 3.0F, -2.4F));
/*      */   public static final Item STONE_SHOVEL;
/* 1198 */   public static final Item STONE_PICKAXE = register("stone_pickaxe", (new Item.Settings()).pickaxe(ToolMaterial.STONE, 1.0F, -2.8F)); public static final Item STONE_AXE; public static final Item STONE_HOE; static { STONE_SHOVEL = register("stone_shovel", settings -> new ShovelItem(ToolMaterial.STONE, 1.5F, -3.0F, settings)); }
/*      */   
/* 1200 */   static { STONE_AXE = register("stone_axe", settings -> new AxeItem(ToolMaterial.STONE, 7.0F, -3.2F, settings));
/* 1201 */     STONE_HOE = register("stone_hoe", settings -> new HoeItem(ToolMaterial.STONE, -1.0F, -2.0F, settings)); } public static final Item GOLDEN_SWORD = register("golden_sword", (new Item.Settings()).sword(ToolMaterial.GOLD, 3.0F, -2.4F));
/*      */   public static final Item GOLDEN_SHOVEL;
/* 1203 */   public static final Item GOLDEN_PICKAXE = register("golden_pickaxe", (new Item.Settings()).pickaxe(ToolMaterial.GOLD, 1.0F, -2.8F)); public static final Item GOLDEN_AXE; public static final Item GOLDEN_HOE; static { GOLDEN_SHOVEL = register("golden_shovel", settings -> new ShovelItem(ToolMaterial.GOLD, 1.5F, -3.0F, settings)); }
/*      */   
/* 1205 */   static { GOLDEN_AXE = register("golden_axe", settings -> new AxeItem(ToolMaterial.GOLD, 6.0F, -3.0F, settings));
/* 1206 */     GOLDEN_HOE = register("golden_hoe", settings -> new HoeItem(ToolMaterial.GOLD, 0.0F, -3.0F, settings)); } public static final Item IRON_SWORD = register("iron_sword", (new Item.Settings()).sword(ToolMaterial.IRON, 3.0F, -2.4F));
/*      */   public static final Item IRON_SHOVEL;
/* 1208 */   public static final Item IRON_PICKAXE = register("iron_pickaxe", (new Item.Settings()).pickaxe(ToolMaterial.IRON, 1.0F, -2.8F)); public static final Item IRON_AXE; public static final Item IRON_HOE; static { IRON_SHOVEL = register("iron_shovel", settings -> new ShovelItem(ToolMaterial.IRON, 1.5F, -3.0F, settings)); }
/*      */   
/* 1210 */   static { IRON_AXE = register("iron_axe", settings -> new AxeItem(ToolMaterial.IRON, 6.0F, -3.1F, settings));
/* 1211 */     IRON_HOE = register("iron_hoe", settings -> new HoeItem(ToolMaterial.IRON, -2.0F, -1.0F, settings)); } public static final Item DIAMOND_SWORD = register("diamond_sword", (new Item.Settings()).sword(ToolMaterial.DIAMOND, 3.0F, -2.4F));
/*      */   public static final Item DIAMOND_SHOVEL;
/* 1213 */   public static final Item DIAMOND_PICKAXE = register("diamond_pickaxe", (new Item.Settings()).pickaxe(ToolMaterial.DIAMOND, 1.0F, -2.8F)); public static final Item DIAMOND_AXE; public static final Item DIAMOND_HOE; static { DIAMOND_SHOVEL = register("diamond_shovel", settings -> new ShovelItem(ToolMaterial.DIAMOND, 1.5F, -3.0F, settings)); }
/*      */   
/* 1215 */   static { DIAMOND_AXE = register("diamond_axe", settings -> new AxeItem(ToolMaterial.DIAMOND, 5.0F, -3.0F, settings));
/* 1216 */     DIAMOND_HOE = register("diamond_hoe", settings -> new HoeItem(ToolMaterial.DIAMOND, -3.0F, 0.0F, settings)); } public static final Item NETHERITE_SWORD = register("netherite_sword", (new Item.Settings()).sword(ToolMaterial.NETHERITE, 3.0F, -2.4F).fireproof());
/*      */   
/*      */   public static final Item NETHERITE_SHOVEL;
/* 1219 */   public static final Item NETHERITE_PICKAXE = register("netherite_pickaxe", (new Item.Settings()).pickaxe(ToolMaterial.NETHERITE, 1.0F, -2.8F).fireproof()); public static final Item NETHERITE_AXE; public static final Item NETHERITE_HOE; static { NETHERITE_SHOVEL = register("netherite_shovel", settings -> new ShovelItem(ToolMaterial.NETHERITE, 1.5F, -3.0F, settings), (new Item.Settings()).fireproof()); }
/*      */ 
/*      */   
/*      */   static {
/* 1223 */     NETHERITE_AXE = register("netherite_axe", settings -> new AxeItem(ToolMaterial.NETHERITE, 5.0F, -3.0F, settings), (new Item.Settings()).fireproof());
/*      */ 
/*      */     
/* 1226 */     NETHERITE_HOE = register("netherite_hoe", settings -> new HoeItem(ToolMaterial.NETHERITE, -4.0F, 0.0F, settings), (new Item.Settings()).fireproof()); } public static final Item STICK = register("stick"), MUSHROOM_STEW = register("mushroom_stew", (new Item.Settings()).maxCount(1).food(FoodComponents.MUSHROOM_STEW).useRemainder(BOWL)), STRING = register("string", createBlockItemWithUniqueName(Blocks.TRIPWIRE)), FEATHER = register("feather"), GUNPOWDER = register("gunpowder"), WHEAT_SEEDS = register("wheat_seeds", createBlockItemWithUniqueName(Blocks.WHEAT)), WHEAT = register("wheat"), BREAD = register("bread", (new Item.Settings()).food(FoodComponents.BREAD)), LEATHER_HELMET = register("leather_helmet", (new Item.Settings()).armor(ArmorMaterials.LEATHER, EquipmentType.HELMET)), LEATHER_CHESTPLATE = register("leather_chestplate", (new Item.Settings()).armor(ArmorMaterials.LEATHER, EquipmentType.CHESTPLATE)), LEATHER_LEGGINGS = register("leather_leggings", (new Item.Settings()).armor(ArmorMaterials.LEATHER, EquipmentType.LEGGINGS)), LEATHER_BOOTS = register("leather_boots", (new Item.Settings()).armor(ArmorMaterials.LEATHER, EquipmentType.BOOTS)), CHAINMAIL_HELMET = register("chainmail_helmet", (new Item.Settings()).armor(ArmorMaterials.CHAIN, EquipmentType.HELMET).rarity(Rarity.UNCOMMON)), CHAINMAIL_CHESTPLATE = register("chainmail_chestplate", (new Item.Settings()).armor(ArmorMaterials.CHAIN, EquipmentType.CHESTPLATE).rarity(Rarity.UNCOMMON)), CHAINMAIL_LEGGINGS = register("chainmail_leggings", (new Item.Settings()).armor(ArmorMaterials.CHAIN, EquipmentType.LEGGINGS).rarity(Rarity.UNCOMMON)), CHAINMAIL_BOOTS = register("chainmail_boots", (new Item.Settings()).armor(ArmorMaterials.CHAIN, EquipmentType.BOOTS).rarity(Rarity.UNCOMMON)), IRON_HELMET = register("iron_helmet", (new Item.Settings()).armor(ArmorMaterials.IRON, EquipmentType.HELMET)), IRON_CHESTPLATE = register("iron_chestplate", (new Item.Settings()).armor(ArmorMaterials.IRON, EquipmentType.CHESTPLATE)), IRON_LEGGINGS = register("iron_leggings", (new Item.Settings()).armor(ArmorMaterials.IRON, EquipmentType.LEGGINGS)), IRON_BOOTS = register("iron_boots", (new Item.Settings()).armor(ArmorMaterials.IRON, EquipmentType.BOOTS)), DIAMOND_HELMET = register("diamond_helmet", (new Item.Settings()).armor(ArmorMaterials.DIAMOND, EquipmentType.HELMET)), DIAMOND_CHESTPLATE = register("diamond_chestplate", (new Item.Settings()).armor(ArmorMaterials.DIAMOND, EquipmentType.CHESTPLATE)), DIAMOND_LEGGINGS = register("diamond_leggings", (new Item.Settings()).armor(ArmorMaterials.DIAMOND, EquipmentType.LEGGINGS)), DIAMOND_BOOTS = register("diamond_boots", (new Item.Settings()).armor(ArmorMaterials.DIAMOND, EquipmentType.BOOTS)), GOLDEN_HELMET = register("golden_helmet", (new Item.Settings()).armor(ArmorMaterials.GOLD, EquipmentType.HELMET)), GOLDEN_CHESTPLATE = register("golden_chestplate", (new Item.Settings()).armor(ArmorMaterials.GOLD, EquipmentType.CHESTPLATE)), GOLDEN_LEGGINGS = register("golden_leggings", (new Item.Settings()).armor(ArmorMaterials.GOLD, EquipmentType.LEGGINGS)), GOLDEN_BOOTS = register("golden_boots", (new Item.Settings()).armor(ArmorMaterials.GOLD, EquipmentType.BOOTS)), NETHERITE_HELMET = register("netherite_helmet", (new Item.Settings()).armor(ArmorMaterials.NETHERITE, EquipmentType.HELMET).fireproof()), NETHERITE_CHESTPLATE = register("netherite_chestplate", (new Item.Settings()).armor(ArmorMaterials.NETHERITE, EquipmentType.CHESTPLATE).fireproof()), NETHERITE_LEGGINGS = register("netherite_leggings", (new Item.Settings()).armor(ArmorMaterials.NETHERITE, EquipmentType.LEGGINGS).fireproof()), NETHERITE_BOOTS = register("netherite_boots", (new Item.Settings()).armor(ArmorMaterials.NETHERITE, EquipmentType.BOOTS).fireproof()), FLINT = register("flint"), PORKCHOP = register("porkchop", (new Item.Settings()).food(FoodComponents.PORKCHOP)), COOKED_PORKCHOP = register("cooked_porkchop", (new Item.Settings()).food(FoodComponents.COOKED_PORKCHOP));
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item PAINTING;
/*      */ 
/*      */   
/*      */   public static final Item OAK_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item SPRUCE_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item BIRCH_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item JUNGLE_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item ACACIA_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item CHERRY_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item DARK_OAK_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item PALE_OAK_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item MANGROVE_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item BAMBOO_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item CRIMSON_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item WARPED_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item OAK_HANGING_SIGN;
/*      */ 
/*      */   
/*      */   public static final Item SPRUCE_HANGING_SIGN;
/*      */ 
/*      */   
/* 1275 */   public static final Item GOLDEN_APPLE = register("golden_apple", (new Item.Settings()).food(FoodComponents.GOLDEN_APPLE, ConsumableComponents.GOLDEN_APPLE)), ENCHANTED_GOLDEN_APPLE = register("enchanted_golden_apple", (new Item.Settings()).rarity(Rarity.RARE).food(FoodComponents.ENCHANTED_GOLDEN_APPLE, ConsumableComponents.ENCHANTED_GOLDEN_APPLE).component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.valueOf(true))); public static final Item BIRCH_HANGING_SIGN; public static final Item JUNGLE_HANGING_SIGN; public static final Item ACACIA_HANGING_SIGN; public static final Item CHERRY_HANGING_SIGN; public static final Item DARK_OAK_HANGING_SIGN; public static final Item PALE_OAK_HANGING_SIGN; public static final Item MANGROVE_HANGING_SIGN; public static final Item BAMBOO_HANGING_SIGN; public static final Item CRIMSON_HANGING_SIGN; public static final Item WARPED_HANGING_SIGN; public static final Item BUCKET; public static final Item WATER_BUCKET; public static final Item LAVA_BUCKET; public static final Item POWDER_SNOW_BUCKET; static { PAINTING = register("painting", settings -> new DecorationItem(EntityType.PAINTING, settings)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 1285 */     OAK_SIGN = register(Blocks.OAK_SIGN, (block, settings) -> new SignItem(block, Blocks.OAK_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1288 */     SPRUCE_SIGN = register(Blocks.SPRUCE_SIGN, (block, settings) -> new SignItem(block, Blocks.SPRUCE_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1291 */     BIRCH_SIGN = register(Blocks.BIRCH_SIGN, (block, settings) -> new SignItem(block, Blocks.BIRCH_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1294 */     JUNGLE_SIGN = register(Blocks.JUNGLE_SIGN, (block, settings) -> new SignItem(block, Blocks.JUNGLE_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1297 */     ACACIA_SIGN = register(Blocks.ACACIA_SIGN, (block, settings) -> new SignItem(block, Blocks.ACACIA_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1300 */     CHERRY_SIGN = register(Blocks.CHERRY_SIGN, (block, settings) -> new SignItem(block, Blocks.CHERRY_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1303 */     DARK_OAK_SIGN = register(Blocks.DARK_OAK_SIGN, (block, settings) -> new SignItem(block, Blocks.DARK_OAK_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1306 */     PALE_OAK_SIGN = register(Blocks.PALE_OAK_SIGN, (block, settings) -> new SignItem(block, Blocks.PALE_OAK_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1309 */     MANGROVE_SIGN = register(Blocks.MANGROVE_SIGN, (block, settings) -> new SignItem(block, Blocks.MANGROVE_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1312 */     BAMBOO_SIGN = register(Blocks.BAMBOO_SIGN, (block, settings) -> new SignItem(block, Blocks.BAMBOO_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1315 */     CRIMSON_SIGN = register(Blocks.CRIMSON_SIGN, (block, settings) -> new SignItem(block, Blocks.CRIMSON_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1318 */     WARPED_SIGN = register(Blocks.WARPED_SIGN, (block, settings) -> new SignItem(block, Blocks.WARPED_WALL_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1321 */     OAK_HANGING_SIGN = register(Blocks.OAK_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.OAK_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1324 */     SPRUCE_HANGING_SIGN = register(Blocks.SPRUCE_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.SPRUCE_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1327 */     BIRCH_HANGING_SIGN = register(Blocks.BIRCH_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.BIRCH_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1330 */     JUNGLE_HANGING_SIGN = register(Blocks.JUNGLE_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.JUNGLE_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1333 */     ACACIA_HANGING_SIGN = register(Blocks.ACACIA_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.ACACIA_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1336 */     CHERRY_HANGING_SIGN = register(Blocks.CHERRY_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.CHERRY_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1339 */     DARK_OAK_HANGING_SIGN = register(Blocks.DARK_OAK_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.DARK_OAK_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1342 */     PALE_OAK_HANGING_SIGN = register(Blocks.PALE_OAK_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.PALE_OAK_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1345 */     MANGROVE_HANGING_SIGN = register(Blocks.MANGROVE_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.MANGROVE_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1348 */     BAMBOO_HANGING_SIGN = register(Blocks.BAMBOO_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.BAMBOO_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1351 */     CRIMSON_HANGING_SIGN = register(Blocks.CRIMSON_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.CRIMSON_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */ 
/*      */     
/* 1354 */     WARPED_HANGING_SIGN = register(Blocks.WARPED_HANGING_SIGN, (block, settings) -> new HangingSignItem(block, Blocks.WARPED_WALL_HANGING_SIGN, settings), (new Item.Settings()).maxCount(16));
/*      */     
/* 1356 */     BUCKET = register("bucket", settings -> new BucketItem(Fluids.EMPTY, settings), (new Item.Settings()).maxCount(16));
/*      */     
/* 1358 */     WATER_BUCKET = register("water_bucket", settings -> new BucketItem((Fluid)Fluids.WATER, settings), (new Item.Settings()).recipeRemainder(BUCKET).maxCount(1));
/*      */ 
/*      */     
/* 1361 */     LAVA_BUCKET = register("lava_bucket", settings -> new BucketItem((Fluid)Fluids.LAVA, settings), (new Item.Settings()).recipeRemainder(BUCKET).maxCount(1));
/*      */ 
/*      */ 
/*      */     
/* 1365 */     POWDER_SNOW_BUCKET = register("powder_snow_bucket", settings -> new PowderSnowBucketItem(Blocks.POWDER_SNOW, SoundEvents.ITEM_BUCKET_EMPTY_POWDER_SNOW, settings), (new Item.Settings()).maxCount(1).useItemPrefixedTranslationKey()); } public static final Item SNOWBALL = register("snowball", SnowballItem::new, (new Item.Settings()).maxCount(16)), LEATHER = register("leather"), MILK_BUCKET = register("milk_bucket", (new Item.Settings()).recipeRemainder(BUCKET).<ConsumableComponent>component(DataComponentTypes.CONSUMABLE, ConsumableComponents.MILK_BUCKET).useRemainder(BUCKET).maxCount(1));
/*      */   
/*      */   public static final Item PUFFERFISH_BUCKET;
/*      */   public static final Item SALMON_BUCKET;
/*      */   public static final Item COD_BUCKET;
/*      */   public static final Item TROPICAL_FISH_BUCKET;
/*      */   public static final Item AXOLOTL_BUCKET;
/*      */   public static final Item TADPOLE_BUCKET;
/*      */   
/*      */   static
/*      */   {
/* 1376 */     PUFFERFISH_BUCKET = register("pufferfish_bucket", settings -> new EntityBucketItem(EntityType.PUFFERFISH, (Fluid)Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, settings), (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1381 */     SALMON_BUCKET = register("salmon_bucket", settings -> new EntityBucketItem(EntityType.SALMON, (Fluid)Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, settings), (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1386 */     COD_BUCKET = register("cod_bucket", settings -> new EntityBucketItem(EntityType.COD, (Fluid)Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, settings), (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1391 */     TROPICAL_FISH_BUCKET = register("tropical_fish_bucket", settings -> new EntityBucketItem(EntityType.TROPICAL_FISH, (Fluid)Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, settings), (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1396 */     AXOLOTL_BUCKET = register("axolotl_bucket", settings -> new EntityBucketItem(EntityType.AXOLOTL, (Fluid)Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_AXOLOTL, settings), (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1401 */     TADPOLE_BUCKET = register("tadpole_bucket", settings -> new EntityBucketItem(EntityType.TADPOLE, (Fluid)Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_TADPOLE, settings), (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUCKET_ENTITY_DATA, NbtComponent.DEFAULT)); } public static final Item BRICK = register("brick"), CLAY_BALL = register("clay_ball"), DRIED_KELP_BLOCK = register(Blocks.DRIED_KELP_BLOCK), PAPER = register("paper"), BOOK = register("book", (new Item.Settings()).enchantable(1)), SLIME_BALL = register("slime_ball"), EGG = register("egg", EggItem::new, (new Item.Settings()).maxCount(16).component(DataComponentTypes.CHICKEN_VARIANT, new LazyRegistryEntryReference(ChickenVariants.TEMPERATE))), BLUE_EGG = register("blue_egg", EggItem::new, (new Item.Settings()).maxCount(16).component(DataComponentTypes.CHICKEN_VARIANT, new LazyRegistryEntryReference(ChickenVariants.COLD))), BROWN_EGG = register("brown_egg", EggItem::new, (new Item.Settings()).maxCount(16).component(DataComponentTypes.CHICKEN_VARIANT, new LazyRegistryEntryReference(ChickenVariants.WARM))), COMPASS = register("compass", CompassItem::new), RECOVERY_COMPASS = register("recovery_compass", (new Item.Settings()).rarity(Rarity.UNCOMMON)), BUNDLE = register("bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), WHITE_BUNDLE = register("white_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), ORANGE_BUNDLE = register("orange_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), MAGENTA_BUNDLE = register("magenta_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), LIGHT_BLUE_BUNDLE = register("light_blue_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), YELLOW_BUNDLE = register("yellow_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), LIME_BUNDLE = register("lime_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), PINK_BUNDLE = register("pink_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), GRAY_BUNDLE = register("gray_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), LIGHT_GRAY_BUNDLE = register("light_gray_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), CYAN_BUNDLE = register("cyan_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), PURPLE_BUNDLE = register("purple_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), BLUE_BUNDLE = register("blue_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), BROWN_BUNDLE = register("brown_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), GREEN_BUNDLE = register("green_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), RED_BUNDLE = register("red_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), BLACK_BUNDLE = register("black_bundle", BundleItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT)), FISHING_ROD = register("fishing_rod", FishingRodItem::new, (new Item.Settings()).maxDamage(64).enchantable(1)), CLOCK = register("clock"), SPYGLASS = register("spyglass", SpyglassItem::new, (new Item.Settings()).maxCount(1)), GLOWSTONE_DUST = register("glowstone_dust"), COD = register("cod", (new Item.Settings()).food(FoodComponents.COD)), SALMON = register("salmon", (new Item.Settings()).food(FoodComponents.SALMON)), TROPICAL_FISH = register("tropical_fish", (new Item.Settings()).food(FoodComponents.TROPICAL_FISH)), PUFFERFISH = register("pufferfish", (new Item.Settings()).food(FoodComponents.PUFFERFISH, ConsumableComponents.PUFFERFISH)), COOKED_COD = register("cooked_cod", (new Item.Settings()).food(FoodComponents.COOKED_COD)), COOKED_SALMON = register("cooked_salmon", (new Item.Settings()).food(FoodComponents.COOKED_SALMON)), INK_SAC = register("ink_sac", InkSacItem::new), GLOW_INK_SAC = register("glow_ink_sac", GlowInkSacItem::new), COCOA_BEANS = register("cocoa_beans", createBlockItemWithUniqueName(Blocks.COCOA));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item WHITE_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item ORANGE_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item MAGENTA_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item LIGHT_BLUE_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item YELLOW_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item LIME_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item PINK_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item GRAY_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item LIGHT_GRAY_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item CYAN_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item PURPLE_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item BLUE_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item BROWN_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item GREEN_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item RED_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item BLACK_DYE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 1491 */     WHITE_DYE = register("white_dye", settings -> new DyeItem(DyeColor.WHITE, settings));
/* 1492 */     ORANGE_DYE = register("orange_dye", settings -> new DyeItem(DyeColor.ORANGE, settings));
/* 1493 */     MAGENTA_DYE = register("magenta_dye", settings -> new DyeItem(DyeColor.MAGENTA, settings));
/* 1494 */     LIGHT_BLUE_DYE = register("light_blue_dye", settings -> new DyeItem(DyeColor.LIGHT_BLUE, settings));
/* 1495 */     YELLOW_DYE = register("yellow_dye", settings -> new DyeItem(DyeColor.YELLOW, settings));
/* 1496 */     LIME_DYE = register("lime_dye", settings -> new DyeItem(DyeColor.LIME, settings));
/* 1497 */     PINK_DYE = register("pink_dye", settings -> new DyeItem(DyeColor.PINK, settings));
/* 1498 */     GRAY_DYE = register("gray_dye", settings -> new DyeItem(DyeColor.GRAY, settings));
/* 1499 */     LIGHT_GRAY_DYE = register("light_gray_dye", settings -> new DyeItem(DyeColor.LIGHT_GRAY, settings));
/* 1500 */     CYAN_DYE = register("cyan_dye", settings -> new DyeItem(DyeColor.CYAN, settings));
/* 1501 */     PURPLE_DYE = register("purple_dye", settings -> new DyeItem(DyeColor.PURPLE, settings));
/* 1502 */     BLUE_DYE = register("blue_dye", settings -> new DyeItem(DyeColor.BLUE, settings));
/* 1503 */     BROWN_DYE = register("brown_dye", settings -> new DyeItem(DyeColor.BROWN, settings));
/* 1504 */     GREEN_DYE = register("green_dye", settings -> new DyeItem(DyeColor.GREEN, settings));
/* 1505 */     RED_DYE = register("red_dye", settings -> new DyeItem(DyeColor.RED, settings));
/* 1506 */     BLACK_DYE = register("black_dye", settings -> new DyeItem(DyeColor.BLACK, settings)); } public static final Item BONE_MEAL = register("bone_meal", BoneMealItem::new), BONE = register("bone"), SUGAR = register("sugar"), CAKE = register(Blocks.CAKE, (new Item.Settings()).maxCount(1)), WHITE_BED = register(Blocks.WHITE_BED, BedItem::new, (new Item.Settings()).maxCount(1)), ORANGE_BED = register(Blocks.ORANGE_BED, BedItem::new, (new Item.Settings()).maxCount(1)), MAGENTA_BED = register(Blocks.MAGENTA_BED, BedItem::new, (new Item.Settings()).maxCount(1)), LIGHT_BLUE_BED = register(Blocks.LIGHT_BLUE_BED, BedItem::new, (new Item.Settings()).maxCount(1)), YELLOW_BED = register(Blocks.YELLOW_BED, BedItem::new, (new Item.Settings()).maxCount(1)), LIME_BED = register(Blocks.LIME_BED, BedItem::new, (new Item.Settings()).maxCount(1)), PINK_BED = register(Blocks.PINK_BED, BedItem::new, (new Item.Settings()).maxCount(1)), GRAY_BED = register(Blocks.GRAY_BED, BedItem::new, (new Item.Settings()).maxCount(1)), LIGHT_GRAY_BED = register(Blocks.LIGHT_GRAY_BED, BedItem::new, (new Item.Settings()).maxCount(1)), CYAN_BED = register(Blocks.CYAN_BED, BedItem::new, (new Item.Settings()).maxCount(1)), PURPLE_BED = register(Blocks.PURPLE_BED, BedItem::new, (new Item.Settings()).maxCount(1)), BLUE_BED = register(Blocks.BLUE_BED, BedItem::new, (new Item.Settings()).maxCount(1)), BROWN_BED = register(Blocks.BROWN_BED, BedItem::new, (new Item.Settings()).maxCount(1)), GREEN_BED = register(Blocks.GREEN_BED, BedItem::new, (new Item.Settings()).maxCount(1)), RED_BED = register(Blocks.RED_BED, BedItem::new, (new Item.Settings()).maxCount(1)), BLACK_BED = register(Blocks.BLACK_BED, BedItem::new, (new Item.Settings()).maxCount(1)), COOKIE = register("cookie", (new Item.Settings()).food(FoodComponents.COOKIE));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item CRAFTER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1529 */   public static final Item FILLED_MAP = register("filled_map", FilledMapItem::new, (new Item.Settings()).<MapColorComponent>component(DataComponentTypes.MAP_COLOR, MapColorComponent.DEFAULT).component(DataComponentTypes.MAP_DECORATIONS, MapDecorationsComponent.DEFAULT)), SHEARS = register("shears", ShearsItem::new, (new Item.Settings()).maxDamage(238).component(DataComponentTypes.TOOL, ShearsItem.createToolComponent())), MELON_SLICE = register("melon_slice", (new Item.Settings()).food(FoodComponents.MELON_SLICE)), DRIED_KELP = register("dried_kelp", (new Item.Settings()).food(FoodComponents.DRIED_KELP, ConsumableComponents.DRIED_KELP)), PUMPKIN_SEEDS = register(ItemKeys.PUMPKIN_SEEDS, createBlockItemWithUniqueName(Blocks.PUMPKIN_STEM)), MELON_SEEDS = register(ItemKeys.MELON_SEEDS, createBlockItemWithUniqueName(Blocks.MELON_STEM)), BEEF = register("beef", (new Item.Settings()).food(FoodComponents.BEEF)), COOKED_BEEF = register("cooked_beef", (new Item.Settings()).food(FoodComponents.COOKED_BEEF)), CHICKEN = register("chicken", (new Item.Settings()).food(FoodComponents.CHICKEN, ConsumableComponents.RAW_CHICKEN)), COOKED_CHICKEN = register("cooked_chicken", (new Item.Settings()).food(FoodComponents.COOKED_CHICKEN)), ROTTEN_FLESH = register("rotten_flesh", (new Item.Settings()).food(FoodComponents.ROTTEN_FLESH, ConsumableComponents.ROTTEN_FLESH)), ENDER_PEARL = register("ender_pearl", EnderPearlItem::new, (new Item.Settings()).maxCount(16).useCooldown(1.0F)), BLAZE_ROD = register("blaze_rod"), GHAST_TEAR = register("ghast_tear"), GOLD_NUGGET = register("gold_nugget"), NETHER_WART = register("nether_wart", createBlockItemWithUniqueName(Blocks.NETHER_WART)), GLASS_BOTTLE = register("glass_bottle", GlassBottleItem::new), POTION = register("potion", PotionItem::new, (new Item.Settings()).maxCount(1).<PotionContentsComponent>component(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT).<ConsumableComponent>component(DataComponentTypes.CONSUMABLE, ConsumableComponents.DRINK).useRemainder(GLASS_BOTTLE)), SPIDER_EYE = register("spider_eye", (new Item.Settings()).food(FoodComponents.SPIDER_EYE, ConsumableComponents.SPIDER_EYE)), FERMENTED_SPIDER_EYE = register("fermented_spider_eye"), BLAZE_POWDER = register("blaze_powder"), MAGMA_CREAM = register("magma_cream"); public static final Item BREWING_STAND; static { CRAFTER = register(Blocks.CRAFTER, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); }
/*      */   
/*      */   public static final Item ARMADILLO_SPAWN_EGG; public static final Item ALLAY_SPAWN_EGG; public static final Item AXOLOTL_SPAWN_EGG; public static final Item BAT_SPAWN_EGG; public static final Item BEE_SPAWN_EGG; public static final Item BLAZE_SPAWN_EGG; public static final Item BOGGED_SPAWN_EGG; public static final Item BREEZE_SPAWN_EGG; public static final Item CAT_SPAWN_EGG; public static final Item CAMEL_SPAWN_EGG; public static final Item CAVE_SPIDER_SPAWN_EGG; public static final Item CHICKEN_SPAWN_EGG; public static final Item COD_SPAWN_EGG;
/*      */   public static final Item COW_SPAWN_EGG;
/*      */   public static final Item CREEPER_SPAWN_EGG;
/*      */   public static final Item DOLPHIN_SPAWN_EGG;
/*      */   public static final Item DONKEY_SPAWN_EGG;
/*      */   public static final Item DROWNED_SPAWN_EGG;
/*      */   public static final Item ELDER_GUARDIAN_SPAWN_EGG;
/*      */   public static final Item ENDER_DRAGON_SPAWN_EGG;
/*      */   public static final Item ENDERMAN_SPAWN_EGG;
/*      */   public static final Item ENDERMITE_SPAWN_EGG;
/*      */   public static final Item EVOKER_SPAWN_EGG;
/*      */   public static final Item FOX_SPAWN_EGG;
/*      */   public static final Item FROG_SPAWN_EGG;
/*      */   public static final Item GHAST_SPAWN_EGG;
/*      */   public static final Item HAPPY_GHAST_SPAWN_EGG;
/*      */   public static final Item GLOW_SQUID_SPAWN_EGG;
/*      */   public static final Item GOAT_SPAWN_EGG;
/*      */   public static final Item GUARDIAN_SPAWN_EGG;
/*      */   public static final Item HOGLIN_SPAWN_EGG;
/*      */   public static final Item HORSE_SPAWN_EGG;
/*      */   public static final Item HUSK_SPAWN_EGG;
/*      */   public static final Item IRON_GOLEM_SPAWN_EGG;
/*      */   public static final Item LLAMA_SPAWN_EGG;
/*      */   public static final Item MAGMA_CUBE_SPAWN_EGG;
/*      */   public static final Item MOOSHROOM_SPAWN_EGG;
/*      */   public static final Item MULE_SPAWN_EGG;
/*      */   public static final Item OCELOT_SPAWN_EGG;
/*      */   public static final Item PANDA_SPAWN_EGG;
/*      */   public static final Item PARROT_SPAWN_EGG;
/*      */   public static final Item PHANTOM_SPAWN_EGG;
/*      */   public static final Item PIG_SPAWN_EGG;
/*      */   public static final Item PIGLIN_SPAWN_EGG;
/*      */   public static final Item PIGLIN_BRUTE_SPAWN_EGG;
/*      */   public static final Item PILLAGER_SPAWN_EGG;
/*      */   public static final Item POLAR_BEAR_SPAWN_EGG;
/*      */   public static final Item PUFFERFISH_SPAWN_EGG;
/*      */   public static final Item RABBIT_SPAWN_EGG;
/*      */   public static final Item RAVAGER_SPAWN_EGG;
/*      */   public static final Item SALMON_SPAWN_EGG;
/* 1570 */   public static final Item CAULDRON = register(Blocks.CAULDRON, new Block[] { Blocks.WATER_CAULDRON, Blocks.LAVA_CAULDRON, Blocks.POWDER_SNOW_CAULDRON }), ENDER_EYE = register("ender_eye", EnderEyeItem::new), GLISTERING_MELON_SLICE = register("glistering_melon_slice"); public static final Item SHEEP_SPAWN_EGG; public static final Item SHULKER_SPAWN_EGG; public static final Item SILVERFISH_SPAWN_EGG; public static final Item SKELETON_SPAWN_EGG; public static final Item SKELETON_HORSE_SPAWN_EGG; public static final Item SLIME_SPAWN_EGG; public static final Item SNIFFER_SPAWN_EGG; public static final Item SNOW_GOLEM_SPAWN_EGG; public static final Item SPIDER_SPAWN_EGG; public static final Item SQUID_SPAWN_EGG; static { BREWING_STAND = register(Blocks.BREWING_STAND, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); }
/*      */   
/*      */   public static final Item STRAY_SPAWN_EGG; public static final Item STRIDER_SPAWN_EGG; public static final Item TADPOLE_SPAWN_EGG; public static final Item TRADER_LLAMA_SPAWN_EGG; public static final Item TROPICAL_FISH_SPAWN_EGG; public static final Item TURTLE_SPAWN_EGG; public static final Item VEX_SPAWN_EGG; public static final Item VILLAGER_SPAWN_EGG; public static final Item VINDICATOR_SPAWN_EGG; public static final Item WANDERING_TRADER_SPAWN_EGG; public static final Item WARDEN_SPAWN_EGG; public static final Item WITCH_SPAWN_EGG; public static final Item WITHER_SPAWN_EGG; public static final Item WITHER_SKELETON_SPAWN_EGG; public static final Item WOLF_SPAWN_EGG; public static final Item ZOGLIN_SPAWN_EGG; public static final Item CREAKING_SPAWN_EGG; public static final Item ZOMBIE_SPAWN_EGG; public static final Item ZOMBIE_HORSE_SPAWN_EGG; public static final Item ZOMBIE_VILLAGER_SPAWN_EGG; public static final Item ZOMBIFIED_PIGLIN_SPAWN_EGG;
/*      */   
/*      */   static {
/* 1575 */     ARMADILLO_SPAWN_EGG = register("armadillo_spawn_egg", settings -> new SpawnEggItem(EntityType.ARMADILLO, settings));
/* 1576 */     ALLAY_SPAWN_EGG = register("allay_spawn_egg", settings -> new SpawnEggItem(EntityType.ALLAY, settings));
/* 1577 */     AXOLOTL_SPAWN_EGG = register("axolotl_spawn_egg", settings -> new SpawnEggItem(EntityType.AXOLOTL, settings));
/* 1578 */     BAT_SPAWN_EGG = register("bat_spawn_egg", settings -> new SpawnEggItem(EntityType.BAT, settings));
/* 1579 */     BEE_SPAWN_EGG = register("bee_spawn_egg", settings -> new SpawnEggItem(EntityType.BEE, settings));
/* 1580 */     BLAZE_SPAWN_EGG = register("blaze_spawn_egg", settings -> new SpawnEggItem(EntityType.BLAZE, settings));
/* 1581 */     BOGGED_SPAWN_EGG = register("bogged_spawn_egg", settings -> new SpawnEggItem(EntityType.BOGGED, settings));
/* 1582 */     BREEZE_SPAWN_EGG = register("breeze_spawn_egg", settings -> new SpawnEggItem(EntityType.BREEZE, settings));
/* 1583 */     CAT_SPAWN_EGG = register("cat_spawn_egg", settings -> new SpawnEggItem(EntityType.CAT, settings));
/* 1584 */     CAMEL_SPAWN_EGG = register("camel_spawn_egg", settings -> new SpawnEggItem(EntityType.CAMEL, settings));
/* 1585 */     CAVE_SPIDER_SPAWN_EGG = register("cave_spider_spawn_egg", settings -> new SpawnEggItem(EntityType.CAVE_SPIDER, settings));
/* 1586 */     CHICKEN_SPAWN_EGG = register("chicken_spawn_egg", settings -> new SpawnEggItem(EntityType.CHICKEN, settings));
/* 1587 */     COD_SPAWN_EGG = register("cod_spawn_egg", settings -> new SpawnEggItem(EntityType.COD, settings));
/* 1588 */     COW_SPAWN_EGG = register("cow_spawn_egg", settings -> new SpawnEggItem(EntityType.COW, settings));
/* 1589 */     CREEPER_SPAWN_EGG = register("creeper_spawn_egg", settings -> new SpawnEggItem(EntityType.CREEPER, settings));
/* 1590 */     DOLPHIN_SPAWN_EGG = register("dolphin_spawn_egg", settings -> new SpawnEggItem(EntityType.DOLPHIN, settings));
/* 1591 */     DONKEY_SPAWN_EGG = register("donkey_spawn_egg", settings -> new SpawnEggItem(EntityType.DONKEY, settings));
/* 1592 */     DROWNED_SPAWN_EGG = register("drowned_spawn_egg", settings -> new SpawnEggItem(EntityType.DROWNED, settings));
/* 1593 */     ELDER_GUARDIAN_SPAWN_EGG = register("elder_guardian_spawn_egg", settings -> new SpawnEggItem(EntityType.ELDER_GUARDIAN, settings));
/* 1594 */     ENDER_DRAGON_SPAWN_EGG = register("ender_dragon_spawn_egg", settings -> new SpawnEggItem(EntityType.ENDER_DRAGON, settings));
/* 1595 */     ENDERMAN_SPAWN_EGG = register("enderman_spawn_egg", settings -> new SpawnEggItem(EntityType.ENDERMAN, settings));
/* 1596 */     ENDERMITE_SPAWN_EGG = register("endermite_spawn_egg", settings -> new SpawnEggItem(EntityType.ENDERMITE, settings));
/* 1597 */     EVOKER_SPAWN_EGG = register("evoker_spawn_egg", settings -> new SpawnEggItem(EntityType.EVOKER, settings));
/* 1598 */     FOX_SPAWN_EGG = register("fox_spawn_egg", settings -> new SpawnEggItem(EntityType.FOX, settings));
/* 1599 */     FROG_SPAWN_EGG = register("frog_spawn_egg", settings -> new SpawnEggItem(EntityType.FROG, settings));
/* 1600 */     GHAST_SPAWN_EGG = register("ghast_spawn_egg", settings -> new SpawnEggItem(EntityType.GHAST, settings));
/* 1601 */     HAPPY_GHAST_SPAWN_EGG = register("happy_ghast_spawn_egg", settings -> new SpawnEggItem(EntityType.HAPPY_GHAST, settings));
/* 1602 */     GLOW_SQUID_SPAWN_EGG = register("glow_squid_spawn_egg", settings -> new SpawnEggItem(EntityType.GLOW_SQUID, settings));
/* 1603 */     GOAT_SPAWN_EGG = register("goat_spawn_egg", settings -> new SpawnEggItem(EntityType.GOAT, settings));
/* 1604 */     GUARDIAN_SPAWN_EGG = register("guardian_spawn_egg", settings -> new SpawnEggItem(EntityType.GUARDIAN, settings));
/* 1605 */     HOGLIN_SPAWN_EGG = register("hoglin_spawn_egg", settings -> new SpawnEggItem(EntityType.HOGLIN, settings));
/* 1606 */     HORSE_SPAWN_EGG = register("horse_spawn_egg", settings -> new SpawnEggItem(EntityType.HORSE, settings));
/* 1607 */     HUSK_SPAWN_EGG = register("husk_spawn_egg", settings -> new SpawnEggItem(EntityType.HUSK, settings));
/* 1608 */     IRON_GOLEM_SPAWN_EGG = register("iron_golem_spawn_egg", settings -> new SpawnEggItem(EntityType.IRON_GOLEM, settings));
/* 1609 */     LLAMA_SPAWN_EGG = register("llama_spawn_egg", settings -> new SpawnEggItem(EntityType.LLAMA, settings));
/* 1610 */     MAGMA_CUBE_SPAWN_EGG = register("magma_cube_spawn_egg", settings -> new SpawnEggItem(EntityType.MAGMA_CUBE, settings));
/* 1611 */     MOOSHROOM_SPAWN_EGG = register("mooshroom_spawn_egg", settings -> new SpawnEggItem(EntityType.MOOSHROOM, settings));
/* 1612 */     MULE_SPAWN_EGG = register("mule_spawn_egg", settings -> new SpawnEggItem(EntityType.MULE, settings));
/* 1613 */     OCELOT_SPAWN_EGG = register("ocelot_spawn_egg", settings -> new SpawnEggItem(EntityType.OCELOT, settings));
/* 1614 */     PANDA_SPAWN_EGG = register("panda_spawn_egg", settings -> new SpawnEggItem(EntityType.PANDA, settings));
/* 1615 */     PARROT_SPAWN_EGG = register("parrot_spawn_egg", settings -> new SpawnEggItem(EntityType.PARROT, settings));
/* 1616 */     PHANTOM_SPAWN_EGG = register("phantom_spawn_egg", settings -> new SpawnEggItem(EntityType.PHANTOM, settings));
/* 1617 */     PIG_SPAWN_EGG = register("pig_spawn_egg", settings -> new SpawnEggItem(EntityType.PIG, settings));
/* 1618 */     PIGLIN_SPAWN_EGG = register("piglin_spawn_egg", settings -> new SpawnEggItem(EntityType.PIGLIN, settings));
/* 1619 */     PIGLIN_BRUTE_SPAWN_EGG = register("piglin_brute_spawn_egg", settings -> new SpawnEggItem(EntityType.PIGLIN_BRUTE, settings));
/* 1620 */     PILLAGER_SPAWN_EGG = register("pillager_spawn_egg", settings -> new SpawnEggItem(EntityType.PILLAGER, settings));
/* 1621 */     POLAR_BEAR_SPAWN_EGG = register("polar_bear_spawn_egg", settings -> new SpawnEggItem(EntityType.POLAR_BEAR, settings));
/* 1622 */     PUFFERFISH_SPAWN_EGG = register("pufferfish_spawn_egg", settings -> new SpawnEggItem(EntityType.PUFFERFISH, settings));
/* 1623 */     RABBIT_SPAWN_EGG = register("rabbit_spawn_egg", settings -> new SpawnEggItem(EntityType.RABBIT, settings));
/* 1624 */     RAVAGER_SPAWN_EGG = register("ravager_spawn_egg", settings -> new SpawnEggItem(EntityType.RAVAGER, settings));
/* 1625 */     SALMON_SPAWN_EGG = register("salmon_spawn_egg", settings -> new SpawnEggItem(EntityType.SALMON, settings));
/* 1626 */     SHEEP_SPAWN_EGG = register("sheep_spawn_egg", settings -> new SpawnEggItem(EntityType.SHEEP, settings));
/* 1627 */     SHULKER_SPAWN_EGG = register("shulker_spawn_egg", settings -> new SpawnEggItem(EntityType.SHULKER, settings));
/* 1628 */     SILVERFISH_SPAWN_EGG = register("silverfish_spawn_egg", settings -> new SpawnEggItem(EntityType.SILVERFISH, settings));
/* 1629 */     SKELETON_SPAWN_EGG = register("skeleton_spawn_egg", settings -> new SpawnEggItem(EntityType.SKELETON, settings));
/* 1630 */     SKELETON_HORSE_SPAWN_EGG = register("skeleton_horse_spawn_egg", settings -> new SpawnEggItem(EntityType.SKELETON_HORSE, settings));
/* 1631 */     SLIME_SPAWN_EGG = register("slime_spawn_egg", settings -> new SpawnEggItem(EntityType.SLIME, settings));
/* 1632 */     SNIFFER_SPAWN_EGG = register("sniffer_spawn_egg", settings -> new SpawnEggItem(EntityType.SNIFFER, settings));
/* 1633 */     SNOW_GOLEM_SPAWN_EGG = register("snow_golem_spawn_egg", settings -> new SpawnEggItem(EntityType.SNOW_GOLEM, settings));
/* 1634 */     SPIDER_SPAWN_EGG = register("spider_spawn_egg", settings -> new SpawnEggItem(EntityType.SPIDER, settings));
/* 1635 */     SQUID_SPAWN_EGG = register("squid_spawn_egg", settings -> new SpawnEggItem(EntityType.SQUID, settings));
/* 1636 */     STRAY_SPAWN_EGG = register("stray_spawn_egg", settings -> new SpawnEggItem(EntityType.STRAY, settings));
/* 1637 */     STRIDER_SPAWN_EGG = register("strider_spawn_egg", settings -> new SpawnEggItem(EntityType.STRIDER, settings));
/* 1638 */     TADPOLE_SPAWN_EGG = register("tadpole_spawn_egg", settings -> new SpawnEggItem(EntityType.TADPOLE, settings));
/* 1639 */     TRADER_LLAMA_SPAWN_EGG = register("trader_llama_spawn_egg", settings -> new SpawnEggItem(EntityType.TRADER_LLAMA, settings));
/* 1640 */     TROPICAL_FISH_SPAWN_EGG = register("tropical_fish_spawn_egg", settings -> new SpawnEggItem(EntityType.TROPICAL_FISH, settings));
/* 1641 */     TURTLE_SPAWN_EGG = register("turtle_spawn_egg", settings -> new SpawnEggItem(EntityType.TURTLE, settings));
/* 1642 */     VEX_SPAWN_EGG = register("vex_spawn_egg", settings -> new SpawnEggItem(EntityType.VEX, settings));
/* 1643 */     VILLAGER_SPAWN_EGG = register("villager_spawn_egg", settings -> new SpawnEggItem(EntityType.VILLAGER, settings));
/* 1644 */     VINDICATOR_SPAWN_EGG = register("vindicator_spawn_egg", settings -> new SpawnEggItem(EntityType.VINDICATOR, settings));
/*      */     
/* 1646 */     WANDERING_TRADER_SPAWN_EGG = register("wandering_trader_spawn_egg", settings -> new SpawnEggItem(EntityType.WANDERING_TRADER, settings));
/*      */     
/* 1648 */     WARDEN_SPAWN_EGG = register("warden_spawn_egg", settings -> new SpawnEggItem(EntityType.WARDEN, settings));
/* 1649 */     WITCH_SPAWN_EGG = register("witch_spawn_egg", settings -> new SpawnEggItem(EntityType.WITCH, settings));
/* 1650 */     WITHER_SPAWN_EGG = register("wither_spawn_egg", settings -> new SpawnEggItem(EntityType.WITHER, settings));
/* 1651 */     WITHER_SKELETON_SPAWN_EGG = register("wither_skeleton_spawn_egg", settings -> new SpawnEggItem(EntityType.WITHER_SKELETON, settings));
/* 1652 */     WOLF_SPAWN_EGG = register("wolf_spawn_egg", settings -> new SpawnEggItem(EntityType.WOLF, settings));
/* 1653 */     ZOGLIN_SPAWN_EGG = register("zoglin_spawn_egg", settings -> new SpawnEggItem(EntityType.ZOGLIN, settings));
/* 1654 */     CREAKING_SPAWN_EGG = register("creaking_spawn_egg", settings -> new SpawnEggItem(EntityType.CREAKING, settings));
/* 1655 */     ZOMBIE_SPAWN_EGG = register("zombie_spawn_egg", settings -> new SpawnEggItem(EntityType.ZOMBIE, settings));
/* 1656 */     ZOMBIE_HORSE_SPAWN_EGG = register("zombie_horse_spawn_egg", settings -> new SpawnEggItem(EntityType.ZOMBIE_HORSE, settings));
/* 1657 */     ZOMBIE_VILLAGER_SPAWN_EGG = register("zombie_villager_spawn_egg", settings -> new SpawnEggItem(EntityType.ZOMBIE_VILLAGER, settings));
/*      */     
/* 1659 */     ZOMBIFIED_PIGLIN_SPAWN_EGG = register("zombified_piglin_spawn_egg", settings -> new SpawnEggItem(EntityType.ZOMBIFIED_PIGLIN, settings)); } public static final Item EXPERIENCE_BOTTLE = register("experience_bottle", ExperienceBottleItem::new, (new Item.Settings()).rarity(Rarity.UNCOMMON).component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.valueOf(true))), FIRE_CHARGE = register("fire_charge", FireChargeItem::new), WIND_CHARGE = register("wind_charge", WindChargeItem::new, (new Item.Settings()).useCooldown(0.5F)), WRITABLE_BOOK = register("writable_book", WritableBookItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.WRITABLE_BOOK_CONTENT, WritableBookContentComponent.DEFAULT)), WRITTEN_BOOK = register("written_book", WrittenBookItem::new, (new Item.Settings()).maxCount(16).component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.valueOf(true))), BREEZE_ROD = register("breeze_rod"), MACE = register("mace", MaceItem::new, (new Item.Settings()).rarity(Rarity.EPIC).maxDamage(500).<ToolComponent>component(DataComponentTypes.TOOL, MaceItem.createToolComponent()).repairable(BREEZE_ROD).attributeModifiers(MaceItem.createAttributeModifiers()).enchantable(15).component(DataComponentTypes.WEAPON, new WeaponComponent(1)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item ITEM_FRAME;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item GLOW_ITEM_FRAME;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 1687 */     ITEM_FRAME = register("item_frame", settings -> new ItemFrameItem(EntityType.ITEM_FRAME, settings));
/* 1688 */     GLOW_ITEM_FRAME = register("glow_item_frame", settings -> new ItemFrameItem(EntityType.GLOW_ITEM_FRAME, settings)); } public static final Item FLOWER_POT = register(Blocks.FLOWER_POT), CARROT = register("carrot", createBlockItemWithUniqueName(Blocks.CARROTS), (new Item.Settings()).food(FoodComponents.CARROT)), POTATO = register("potato", createBlockItemWithUniqueName(Blocks.POTATOES), (new Item.Settings()).food(FoodComponents.POTATO)), BAKED_POTATO = register("baked_potato", (new Item.Settings()).food(FoodComponents.BAKED_POTATO)), POISONOUS_POTATO = register("poisonous_potato", (new Item.Settings()).food(FoodComponents.POISONOUS_POTATO, ConsumableComponents.POISONOUS_POTATO)), MAP = register("map", EmptyMapItem::new), GOLDEN_CARROT = register("golden_carrot", (new Item.Settings()).food(FoodComponents.GOLDEN_CARROT));
/*      */   
/*      */   public static final Item SKELETON_SKULL;
/*      */   public static final Item WITHER_SKELETON_SKULL;
/*      */   public static final Item PLAYER_HEAD;
/*      */   public static final Item ZOMBIE_HEAD;
/*      */   public static final Item CREEPER_HEAD;
/*      */   public static final Item DRAGON_HEAD;
/*      */   public static final Item PIGLIN_HEAD;
/*      */   
/*      */   static
/*      */   {
/* 1700 */     SKELETON_SKULL = register(Blocks.SKELETON_SKULL, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.SKELETON_WALL_SKULL, Direction.DOWN, Waypoint.disableTracking(settings)), (new Item.Settings()).rarity(Rarity.UNCOMMON).equippableUnswappable(EquipmentSlot.HEAD));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1705 */     WITHER_SKELETON_SKULL = register(Blocks.WITHER_SKELETON_SKULL, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.WITHER_SKELETON_WALL_SKULL, Direction.DOWN, Waypoint.disableTracking(settings)), (new Item.Settings()).rarity(Rarity.RARE).equippableUnswappable(EquipmentSlot.HEAD));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1710 */     PLAYER_HEAD = register(Blocks.PLAYER_HEAD, (block, settings) -> new PlayerHeadItem(block, Blocks.PLAYER_WALL_HEAD, Waypoint.disableTracking(settings)), (new Item.Settings()).rarity(Rarity.UNCOMMON).equippableUnswappable(EquipmentSlot.HEAD));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1715 */     ZOMBIE_HEAD = register(Blocks.ZOMBIE_HEAD, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.ZOMBIE_WALL_HEAD, Direction.DOWN, Waypoint.disableTracking(settings)), (new Item.Settings()).rarity(Rarity.UNCOMMON).equippableUnswappable(EquipmentSlot.HEAD));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1720 */     CREEPER_HEAD = register(Blocks.CREEPER_HEAD, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.CREEPER_WALL_HEAD, Direction.DOWN, Waypoint.disableTracking(settings)), (new Item.Settings()).rarity(Rarity.UNCOMMON).equippableUnswappable(EquipmentSlot.HEAD));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1725 */     DRAGON_HEAD = register(Blocks.DRAGON_HEAD, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.DRAGON_WALL_HEAD, Direction.DOWN, Waypoint.disableTracking(settings)), (new Item.Settings()).rarity(Rarity.EPIC).equippableUnswappable(EquipmentSlot.HEAD));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1730 */     PIGLIN_HEAD = register(Blocks.PIGLIN_HEAD, (block, settings) -> new VerticallyAttachableBlockItem(block, Blocks.PIGLIN_WALL_HEAD, Direction.DOWN, Waypoint.disableTracking(settings)), (new Item.Settings()).rarity(Rarity.UNCOMMON).equippableUnswappable(EquipmentSlot.HEAD)); } public static final Item NETHER_STAR = register("nether_star", (new Item.Settings()).rarity(Rarity.RARE).<Boolean>component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.valueOf(true)).component(DataComponentTypes.DAMAGE_RESISTANT, new DamageResistantComponent(DamageTypeTags.IS_EXPLOSION))), PUMPKIN_PIE = register("pumpkin_pie", (new Item.Settings()).food(FoodComponents.PUMPKIN_PIE)), FIREWORK_ROCKET = register("firework_rocket", FireworkRocketItem::new, (new Item.Settings()).component(DataComponentTypes.FIREWORKS, new FireworksComponent(1, List.of()))), FIREWORK_STAR = register("firework_star"), ENCHANTED_BOOK = register("enchanted_book", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).<ItemEnchantmentsComponent>component(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT).component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.valueOf(true))), NETHER_BRICK = register("nether_brick"), RESIN_BRICK = register("resin_brick", (new Item.Settings()).trimMaterial(ArmorTrimMaterials.RESIN)), PRISMARINE_SHARD = register("prismarine_shard"), PRISMARINE_CRYSTALS = register("prismarine_crystals"), RABBIT = register("rabbit", (new Item.Settings()).food(FoodComponents.RABBIT)), COOKED_RABBIT = register("cooked_rabbit", (new Item.Settings()).food(FoodComponents.COOKED_RABBIT)), RABBIT_STEW = register("rabbit_stew", (new Item.Settings()).maxCount(1).food(FoodComponents.RABBIT_STEW).useRemainder(BOWL)), RABBIT_FOOT = register("rabbit_foot"), RABBIT_HIDE = register("rabbit_hide"), ARMOR_STAND = register("armor_stand", ArmorStandItem::new, (new Item.Settings()).maxCount(16)), IRON_HORSE_ARMOR = register("iron_horse_armor", (new Item.Settings()).horseArmor(ArmorMaterials.IRON)), GOLDEN_HORSE_ARMOR = register("golden_horse_armor", (new Item.Settings()).horseArmor(ArmorMaterials.GOLD)), DIAMOND_HORSE_ARMOR = register("diamond_horse_armor", (new Item.Settings()).horseArmor(ArmorMaterials.DIAMOND)), LEATHER_HORSE_ARMOR = register("leather_horse_armor", (new Item.Settings()).horseArmor(ArmorMaterials.LEATHER)), LEAD = register("lead", LeadItem::new), NAME_TAG = register("name_tag", NameTagItem::new);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item COMMAND_BLOCK_MINECART;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1770 */   public static final Item MUTTON = register("mutton", (new Item.Settings()).food(FoodComponents.MUTTON)), COOKED_MUTTON = register("cooked_mutton", (new Item.Settings()).food(FoodComponents.COOKED_MUTTON)); public static final Item WHITE_BANNER; public static final Item ORANGE_BANNER; public static final Item MAGENTA_BANNER; public static final Item LIGHT_BLUE_BANNER; public static final Item YELLOW_BANNER; public static final Item LIME_BANNER; public static final Item PINK_BANNER; public static final Item GRAY_BANNER; public static final Item LIGHT_GRAY_BANNER; public static final Item CYAN_BANNER; public static final Item PURPLE_BANNER; public static final Item BLUE_BANNER; public static final Item BROWN_BANNER; public static final Item GREEN_BANNER; public static final Item RED_BANNER; public static final Item BLACK_BANNER; static { COMMAND_BLOCK_MINECART = register("command_block_minecart", settings -> new MinecartItem(EntityType.COMMAND_BLOCK_MINECART, settings), (new Item.Settings()).maxCount(1).rarity(Rarity.EPIC)); }
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 1776 */     WHITE_BANNER = register(Blocks.WHITE_BANNER, (block, settings) -> new BannerItem(block, Blocks.WHITE_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1781 */     ORANGE_BANNER = register(Blocks.ORANGE_BANNER, (block, settings) -> new BannerItem(block, Blocks.ORANGE_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1786 */     MAGENTA_BANNER = register(Blocks.MAGENTA_BANNER, (block, settings) -> new BannerItem(block, Blocks.MAGENTA_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1791 */     LIGHT_BLUE_BANNER = register(Blocks.LIGHT_BLUE_BANNER, (block, settings) -> new BannerItem(block, Blocks.LIGHT_BLUE_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1796 */     YELLOW_BANNER = register(Blocks.YELLOW_BANNER, (block, settings) -> new BannerItem(block, Blocks.YELLOW_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1801 */     LIME_BANNER = register(Blocks.LIME_BANNER, (block, settings) -> new BannerItem(block, Blocks.LIME_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1806 */     PINK_BANNER = register(Blocks.PINK_BANNER, (block, settings) -> new BannerItem(block, Blocks.PINK_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1811 */     GRAY_BANNER = register(Blocks.GRAY_BANNER, (block, settings) -> new BannerItem(block, Blocks.GRAY_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1816 */     LIGHT_GRAY_BANNER = register(Blocks.LIGHT_GRAY_BANNER, (block, settings) -> new BannerItem(block, Blocks.LIGHT_GRAY_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1821 */     CYAN_BANNER = register(Blocks.CYAN_BANNER, (block, settings) -> new BannerItem(block, Blocks.CYAN_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1826 */     PURPLE_BANNER = register(Blocks.PURPLE_BANNER, (block, settings) -> new BannerItem(block, Blocks.PURPLE_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1831 */     BLUE_BANNER = register(Blocks.BLUE_BANNER, (block, settings) -> new BannerItem(block, Blocks.BLUE_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1836 */     BROWN_BANNER = register(Blocks.BROWN_BANNER, (block, settings) -> new BannerItem(block, Blocks.BROWN_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1841 */     GREEN_BANNER = register(Blocks.GREEN_BANNER, (block, settings) -> new BannerItem(block, Blocks.GREEN_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1846 */     RED_BANNER = register(Blocks.RED_BANNER, (block, settings) -> new BannerItem(block, Blocks.RED_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1851 */     BLACK_BANNER = register(Blocks.BLACK_BANNER, (block, settings) -> new BannerItem(block, Blocks.BLACK_WALL_BANNER, settings), (new Item.Settings()).maxCount(16).component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT)); } public static final Item END_CRYSTAL = register("end_crystal", EndCrystalItem::new, (new Item.Settings()).component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.valueOf(true))), CHORUS_FRUIT = register("chorus_fruit", (new Item.Settings()).food(FoodComponents.CHORUS_FRUIT, ConsumableComponents.CHORUS_FRUIT).useCooldown(1.0F)), POPPED_CHORUS_FRUIT = register("popped_chorus_fruit"), TORCHFLOWER_SEEDS = register("torchflower_seeds", createBlockItemWithUniqueName(Blocks.TORCHFLOWER_CROP)), PITCHER_POD = register("pitcher_pod", createBlockItemWithUniqueName(Blocks.PITCHER_CROP)), BEETROOT = register("beetroot", (new Item.Settings()).food(FoodComponents.BEETROOT)), BEETROOT_SEEDS = register("beetroot_seeds", createBlockItemWithUniqueName(Blocks.BEETROOTS)), BEETROOT_SOUP = register("beetroot_soup", (new Item.Settings()).maxCount(1).food(FoodComponents.BEETROOT_SOUP).useRemainder(BOWL)), DRAGON_BREATH = register("dragon_breath", (new Item.Settings()).recipeRemainder(GLASS_BOTTLE).rarity(Rarity.UNCOMMON)), SPLASH_POTION = register("splash_potion", SplashPotionItem::new, (new Item.Settings()).maxCount(1).component(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)), SPECTRAL_ARROW = register("spectral_arrow", SpectralArrowItem::new), TIPPED_ARROW = register("tipped_arrow", TippedArrowItem::new, (new Item.Settings()).<PotionContentsComponent>component(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT).component(DataComponentTypes.POTION_DURATION_SCALE, Float.valueOf(0.125F))), LINGERING_POTION = register("lingering_potion", LingeringPotionItem::new, (new Item.Settings()).maxCount(1).<PotionContentsComponent>component(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT).component(DataComponentTypes.POTION_DURATION_SCALE, Float.valueOf(0.25F))), SHIELD = register("shield", ShieldItem::new, (new Item.Settings()).maxDamage(336).<BannerPatternsComponent>component(DataComponentTypes.BANNER_PATTERNS, BannerPatternsComponent.DEFAULT).repairable(ItemTags.WOODEN_TOOL_MATERIALS).equippableUnswappable(EquipmentSlot.OFFHAND).<BlocksAttacksComponent>component(DataComponentTypes.BLOCKS_ATTACKS, new BlocksAttacksComponent(0.25F, 1.0F, List.of(new BlocksAttacksComponent.DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F)), new BlocksAttacksComponent.ItemDamage(3.0F, 1.0F, 1.0F), Optional.of(DamageTypeTags.BYPASSES_SHIELD), Optional.of(SoundEvents.ITEM_SHIELD_BLOCK), Optional.of(SoundEvents.ITEM_SHIELD_BREAK))).component(DataComponentTypes.BREAK_SOUND, SoundEvents.ITEM_SHIELD_BREAK)), TOTEM_OF_UNDYING = register("totem_of_undying", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).component(DataComponentTypes.DEATH_PROTECTION, DeathProtectionComponent.TOTEM_OF_UNDYING)), SHULKER_SHELL = register("shulker_shell"), IRON_NUGGET = register("iron_nugget"), KNOWLEDGE_BOOK = register("knowledge_book", KnowledgeBookItem::new, (new Item.Settings()).maxCount(1).rarity(Rarity.EPIC).component(DataComponentTypes.RECIPES, List.of())), DEBUG_STICK = register("debug_stick", DebugStickItem::new, (new Item.Settings()).maxCount(1).rarity(Rarity.EPIC).<DebugStickStateComponent>component(DataComponentTypes.DEBUG_STICK_STATE, DebugStickStateComponent.DEFAULT).component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.valueOf(true))), MUSIC_DISC_13 = register("music_disc_13", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.THIRTEEN)), MUSIC_DISC_CAT = register("music_disc_cat", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.CAT)), MUSIC_DISC_BLOCKS = register("music_disc_blocks", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.BLOCKS)), MUSIC_DISC_CHIRP = register("music_disc_chirp", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.CHIRP)), MUSIC_DISC_CREATOR = register("music_disc_creator", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(JukeboxSongs.CREATOR)), MUSIC_DISC_CREATOR_MUSIC_BOX = register("music_disc_creator_music_box", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.CREATOR_MUSIC_BOX)), MUSIC_DISC_FAR = register("music_disc_far", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.FAR)), MUSIC_DISC_LAVA_CHICKEN = register("music_disc_lava_chicken", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(JukeboxSongs.LAVA_CHICKEN)), MUSIC_DISC_MALL = register("music_disc_mall", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.MALL)), MUSIC_DISC_MELLOHI = register("music_disc_mellohi", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.MELLOHI)), MUSIC_DISC_STAL = register("music_disc_stal", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.STAL)), MUSIC_DISC_STRAD = register("music_disc_strad", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.STRAD)), MUSIC_DISC_WARD = register("music_disc_ward", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.WARD)), MUSIC_DISC_11 = register("music_disc_11", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.ELEVEN)), MUSIC_DISC_WAIT = register("music_disc_wait", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.WAIT)), MUSIC_DISC_OTHERSIDE = register("music_disc_otherside", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(JukeboxSongs.OTHERSIDE)), MUSIC_DISC_RELIC = register("music_disc_relic", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.RELIC)), MUSIC_DISC_5 = register("music_disc_5", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.FIVE)), MUSIC_DISC_PIGSTEP = register("music_disc_pigstep", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(JukeboxSongs.PIGSTEP)), MUSIC_DISC_PRECIPICE = register("music_disc_precipice", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.PRECIPICE)), MUSIC_DISC_TEARS = register("music_disc_tears", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).jukeboxPlayable(JukeboxSongs.TEARS)), DISC_FRAGMENT_5 = register("disc_fragment_5", DiscFragmentItem::new, (new Item.Settings()).rarity(Rarity.UNCOMMON)), TRIDENT = register("trident", TridentItem::new, (new Item.Settings()).rarity(Rarity.RARE).maxDamage(250).attributeModifiers(TridentItem.createAttributeModifiers()).<ToolComponent>component(DataComponentTypes.TOOL, TridentItem.createToolComponent()).enchantable(1).component(DataComponentTypes.WEAPON, new WeaponComponent(1))), NAUTILUS_SHELL = register("nautilus_shell", (new Item.Settings()).rarity(Rarity.UNCOMMON)), HEART_OF_THE_SEA = register("heart_of_the_sea", (new Item.Settings()).rarity(Rarity.UNCOMMON)), CROSSBOW = register("crossbow", CrossbowItem::new, (new Item.Settings()).maxCount(1).maxDamage(465).<ChargedProjectilesComponent>component(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT).enchantable(1)), SUSPICIOUS_STEW = register("suspicious_stew", (new Item.Settings()).maxCount(1).food(FoodComponents.SUSPICIOUS_STEW).<SuspiciousStewEffectsComponent>component(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS, SuspiciousStewEffectsComponent.DEFAULT).useRemainder(BOWL)), LOOM = register(Blocks.LOOM), FLOWER_BANNER_PATTERN = register("flower_banner_pattern", (new Item.Settings()).maxCount(1).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.FLOWER_PATTERN_ITEM)), CREEPER_BANNER_PATTERN = register("creeper_banner_pattern", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.CREEPER_PATTERN_ITEM)), SKULL_BANNER_PATTERN = register("skull_banner_pattern", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.SKULL_PATTERN_ITEM)), MOJANG_BANNER_PATTERN = register("mojang_banner_pattern", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.MOJANG_PATTERN_ITEM)), GLOBE_BANNER_PATTERN = register("globe_banner_pattern", (new Item.Settings()).maxCount(1).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.GLOBE_PATTERN_ITEM)), PIGLIN_BANNER_PATTERN = register("piglin_banner_pattern", (new Item.Settings()).maxCount(1).rarity(Rarity.UNCOMMON).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.PIGLIN_PATTERN_ITEM)), FLOW_BANNER_PATTERN = register("flow_banner_pattern", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.FLOW_PATTERN_ITEM)), GUSTER_BANNER_PATTERN = register("guster_banner_pattern", (new Item.Settings()).maxCount(1).rarity(Rarity.RARE).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.GUSTER_PATTERN_ITEM)), FIELD_MASONED_BANNER_PATTERN = register("field_masoned_banner_pattern", (new Item.Settings()).maxCount(1).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.FIELD_MASONED_PATTERN_ITEM)), BORDURE_INDENTED_BANNER_PATTERN = register("bordure_indented_banner_pattern", (new Item.Settings()).maxCount(1).component(DataComponentTypes.PROVIDES_BANNER_PATTERNS, BannerPatternTags.BORDURE_INDENTED_PATTERN_ITEM)), GOAT_HORN = register("goat_horn", GoatHornItem::new, (new Item.Settings()).rarity(Rarity.UNCOMMON).maxCount(1).component(DataComponentTypes.INSTRUMENT, new InstrumentComponent(Instruments.PONDER_GOAT_HORN))), COMPOSTER = register(Blocks.COMPOSTER);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item BARREL;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item SMOKER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item BLAST_FURNACE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 2056 */     BARREL = register(Blocks.BARREL, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT));
/*      */ 
/*      */     
/* 2059 */     SMOKER = register(Blocks.SMOKER, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT));
/*      */ 
/*      */     
/* 2062 */     BLAST_FURNACE = register(Blocks.BLAST_FURNACE, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); } public static final Item CARTOGRAPHY_TABLE = register(Blocks.CARTOGRAPHY_TABLE), FLETCHING_TABLE = register(Blocks.FLETCHING_TABLE), GRINDSTONE = register(Blocks.GRINDSTONE), SMITHING_TABLE = register(Blocks.SMITHING_TABLE), STONECUTTER = register(Blocks.STONECUTTER), BELL = register(Blocks.BELL), LANTERN = register(Blocks.LANTERN), SOUL_LANTERN = register(Blocks.SOUL_LANTERN), SWEET_BERRIES = register("sweet_berries", createBlockItemWithUniqueName(Blocks.SWEET_BERRY_BUSH), (new Item.Settings()).food(FoodComponents.SWEET_BERRIES)), GLOW_BERRIES = register("glow_berries", createBlockItemWithUniqueName(Blocks.CAVE_VINES), (new Item.Settings()).food(FoodComponents.GLOW_BERRIES));
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item CAMPFIRE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Item SOUL_CAMPFIRE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 2079 */     CAMPFIRE = register(Blocks.CAMPFIRE, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT));
/*      */ 
/*      */     
/* 2082 */     SOUL_CAMPFIRE = register(Blocks.SOUL_CAMPFIRE, settings -> settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)); } public static final Item SHROOMLIGHT = register(Blocks.SHROOMLIGHT), HONEYCOMB = register("honeycomb", HoneycombItem::new), BEE_NEST = register(Blocks.BEE_NEST, (new Item.Settings()).<BeesComponent>component(DataComponentTypes.BEES, BeesComponent.DEFAULT).component(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT.with((Property)BeehiveBlock.HONEY_LEVEL, Integer.valueOf(0)))), BEEHIVE = register(Blocks.BEEHIVE, (new Item.Settings()).<BeesComponent>component(DataComponentTypes.BEES, BeesComponent.DEFAULT).component(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT.with((Property)BeehiveBlock.HONEY_LEVEL, Integer.valueOf(0)))), HONEY_BOTTLE = register("honey_bottle", (new Item.Settings()).recipeRemainder(GLASS_BOTTLE).food(FoodComponents.HONEY_BOTTLE, ConsumableComponents.HONEY_BOTTLE).useRemainder(GLASS_BOTTLE).maxCount(16)), HONEYCOMB_BLOCK = register(Blocks.HONEYCOMB_BLOCK), LODESTONE = register(Blocks.LODESTONE), CRYING_OBSIDIAN = register(Blocks.CRYING_OBSIDIAN), BLACKSTONE = register(Blocks.BLACKSTONE), BLACKSTONE_SLAB = register(Blocks.BLACKSTONE_SLAB), BLACKSTONE_STAIRS = register(Blocks.BLACKSTONE_STAIRS), GILDED_BLACKSTONE = register(Blocks.GILDED_BLACKSTONE), POLISHED_BLACKSTONE = register(Blocks.POLISHED_BLACKSTONE), POLISHED_BLACKSTONE_SLAB = register(Blocks.POLISHED_BLACKSTONE_SLAB), POLISHED_BLACKSTONE_STAIRS = register(Blocks.POLISHED_BLACKSTONE_STAIRS), CHISELED_POLISHED_BLACKSTONE = register(Blocks.CHISELED_POLISHED_BLACKSTONE), POLISHED_BLACKSTONE_BRICKS = register(Blocks.POLISHED_BLACKSTONE_BRICKS), POLISHED_BLACKSTONE_BRICK_SLAB = register(Blocks.POLISHED_BLACKSTONE_BRICK_SLAB), POLISHED_BLACKSTONE_BRICK_STAIRS = register(Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS), CRACKED_POLISHED_BLACKSTONE_BRICKS = register(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS), RESPAWN_ANCHOR = register(Blocks.RESPAWN_ANCHOR), CANDLE = register(Blocks.CANDLE), WHITE_CANDLE = register(Blocks.WHITE_CANDLE), ORANGE_CANDLE = register(Blocks.ORANGE_CANDLE), MAGENTA_CANDLE = register(Blocks.MAGENTA_CANDLE), LIGHT_BLUE_CANDLE = register(Blocks.LIGHT_BLUE_CANDLE), YELLOW_CANDLE = register(Blocks.YELLOW_CANDLE), LIME_CANDLE = register(Blocks.LIME_CANDLE), PINK_CANDLE = register(Blocks.PINK_CANDLE), GRAY_CANDLE = register(Blocks.GRAY_CANDLE), LIGHT_GRAY_CANDLE = register(Blocks.LIGHT_GRAY_CANDLE), CYAN_CANDLE = register(Blocks.CYAN_CANDLE), PURPLE_CANDLE = register(Blocks.PURPLE_CANDLE), BLUE_CANDLE = register(Blocks.BLUE_CANDLE), BROWN_CANDLE = register(Blocks.BROWN_CANDLE), GREEN_CANDLE = register(Blocks.GREEN_CANDLE), RED_CANDLE = register(Blocks.RED_CANDLE), BLACK_CANDLE = register(Blocks.BLACK_CANDLE), SMALL_AMETHYST_BUD = register(Blocks.SMALL_AMETHYST_BUD), MEDIUM_AMETHYST_BUD = register(Blocks.MEDIUM_AMETHYST_BUD), LARGE_AMETHYST_BUD = register(Blocks.LARGE_AMETHYST_BUD), AMETHYST_CLUSTER = register(Blocks.AMETHYST_CLUSTER), POINTED_DRIPSTONE = register(Blocks.POINTED_DRIPSTONE), OCHRE_FROGLIGHT = register(Blocks.OCHRE_FROGLIGHT), VERDANT_FROGLIGHT = register(Blocks.VERDANT_FROGLIGHT), PEARLESCENT_FROGLIGHT = register(Blocks.PEARLESCENT_FROGLIGHT), FROGSPAWN = register(Blocks.FROGSPAWN, PlaceableOnWaterItem::new), ECHO_SHARD = register("echo_shard", (new Item.Settings()).rarity(Rarity.UNCOMMON)), BRUSH = register("brush", BrushItem::new, (new Item.Settings()).maxDamage(64)), NETHERITE_UPGRADE_SMITHING_TEMPLATE = register("netherite_upgrade_smithing_template", SmithingTemplateItem::createNetheriteUpgrade, (new Item.Settings()).rarity(Rarity.UNCOMMON)), SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE = register("sentry_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), DUNE_ARMOR_TRIM_SMITHING_TEMPLATE = register("dune_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), COAST_ARMOR_TRIM_SMITHING_TEMPLATE = register("coast_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), WILD_ARMOR_TRIM_SMITHING_TEMPLATE = register("wild_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), WARD_ARMOR_TRIM_SMITHING_TEMPLATE = register("ward_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.RARE)), EYE_ARMOR_TRIM_SMITHING_TEMPLATE = register("eye_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.RARE)), VEX_ARMOR_TRIM_SMITHING_TEMPLATE = register("vex_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.RARE)), TIDE_ARMOR_TRIM_SMITHING_TEMPLATE = register("tide_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE = register("snout_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), RIB_ARMOR_TRIM_SMITHING_TEMPLATE = register("rib_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE = register("spire_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.RARE)), WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE = register("wayfinder_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE = register("shaper_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE = register("silence_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.EPIC)), RAISER_ARMOR_TRIM_SMITHING_TEMPLATE = register("raiser_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), HOST_ARMOR_TRIM_SMITHING_TEMPLATE = register("host_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), FLOW_ARMOR_TRIM_SMITHING_TEMPLATE = register("flow_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), BOLT_ARMOR_TRIM_SMITHING_TEMPLATE = register("bolt_armor_trim_smithing_template", SmithingTemplateItem::of, (new Item.Settings()).rarity(Rarity.UNCOMMON)), ANGLER_POTTERY_SHERD = register("angler_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), ARCHER_POTTERY_SHERD = register("archer_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), ARMS_UP_POTTERY_SHERD = register("arms_up_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), BLADE_POTTERY_SHERD = register("blade_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), BREWER_POTTERY_SHERD = register("brewer_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), BURN_POTTERY_SHERD = register("burn_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), DANGER_POTTERY_SHERD = register("danger_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), EXPLORER_POTTERY_SHERD = register("explorer_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), FLOW_POTTERY_SHERD = register("flow_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), FRIEND_POTTERY_SHERD = register("friend_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), GUSTER_POTTERY_SHERD = register("guster_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), HEART_POTTERY_SHERD = register("heart_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), HEARTBREAK_POTTERY_SHERD = register("heartbreak_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), HOWL_POTTERY_SHERD = register("howl_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), MINER_POTTERY_SHERD = register("miner_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), MOURNER_POTTERY_SHERD = register("mourner_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), PLENTY_POTTERY_SHERD = register("plenty_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), PRIZE_POTTERY_SHERD = register("prize_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), SCRAPE_POTTERY_SHERD = register("scrape_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), SHEAF_POTTERY_SHERD = register("sheaf_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), SHELTER_POTTERY_SHERD = register("shelter_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), SKULL_POTTERY_SHERD = register("skull_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), SNORT_POTTERY_SHERD = register("snort_pottery_sherd", (new Item.Settings()).rarity(Rarity.UNCOMMON)), COPPER_GRATE = register(Blocks.COPPER_GRATE), EXPOSED_COPPER_GRATE = register(Blocks.EXPOSED_COPPER_GRATE), WEATHERED_COPPER_GRATE = register(Blocks.WEATHERED_COPPER_GRATE), OXIDIZED_COPPER_GRATE = register(Blocks.OXIDIZED_COPPER_GRATE), WAXED_COPPER_GRATE = register(Blocks.WAXED_COPPER_GRATE), WAXED_EXPOSED_COPPER_GRATE = register(Blocks.WAXED_EXPOSED_COPPER_GRATE), WAXED_WEATHERED_COPPER_GRATE = register(Blocks.WAXED_WEATHERED_COPPER_GRATE), WAXED_OXIDIZED_COPPER_GRATE = register(Blocks.WAXED_OXIDIZED_COPPER_GRATE), COPPER_BULB = register(Blocks.COPPER_BULB), EXPOSED_COPPER_BULB = register(Blocks.EXPOSED_COPPER_BULB), WEATHERED_COPPER_BULB = register(Blocks.WEATHERED_COPPER_BULB), OXIDIZED_COPPER_BULB = register(Blocks.OXIDIZED_COPPER_BULB), WAXED_COPPER_BULB = register(Blocks.WAXED_COPPER_BULB), WAXED_EXPOSED_COPPER_BULB = register(Blocks.WAXED_EXPOSED_COPPER_BULB), WAXED_WEATHERED_COPPER_BULB = register(Blocks.WAXED_WEATHERED_COPPER_BULB), WAXED_OXIDIZED_COPPER_BULB = register(Blocks.WAXED_OXIDIZED_COPPER_BULB), TRIAL_SPAWNER = register(Blocks.TRIAL_SPAWNER), TRIAL_KEY = register("trial_key"), OMINOUS_TRIAL_KEY = register("ominous_trial_key"), VAULT = register(Blocks.VAULT), OMINOUS_BOTTLE = register("ominous_bottle", (new Item.Settings()).rarity(Rarity.UNCOMMON).<ConsumableComponent>component(DataComponentTypes.CONSUMABLE, ConsumableComponents.OMINOUS_BOTTLE).component(DataComponentTypes.OMINOUS_BOTTLE_AMPLIFIER, new OminousBottleAmplifierComponent(0)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static Function<Item.Settings, Item> createBlockItemWithUniqueName(Block block) {
/* 2259 */     return settings -> new BlockItem(block, settings.useItemPrefixedTranslationKey());
/*      */   }
/*      */   
/*      */   private static RegistryKey<Item> keyOf(String id) {
/* 2263 */     return RegistryKey.of(RegistryKeys.ITEM, Identifier.ofVanilla(id));
/*      */   }
/*      */   
/*      */   private static RegistryKey<Item> keyOf(RegistryKey<Block> blockKey) {
/* 2267 */     return RegistryKey.of(RegistryKeys.ITEM, blockKey.getValue());
/*      */   }
/*      */   
/*      */   public static Item register(Block block) {
/* 2271 */     return register(block, BlockItem::new);
/*      */   }
/*      */   
/*      */   public static Item register(Block block, Item.Settings settings) {
/* 2275 */     return register(block, BlockItem::new, settings);
/*      */   }
/*      */   
/*      */   public static Item register(Block block, UnaryOperator<Item.Settings> settingsOperator) {
/* 2279 */     return register(block, (blockx, settings) -> new BlockItem(blockx, unaryOperator.apply(settings)));
/*      */   }
/*      */   
/*      */   public static Item register(Block block, Block... blocks) {
/* 2283 */     Item item = register(block);
/*      */     
/* 2285 */     for (Block block2 : blocks) {
/* 2286 */       Item.BLOCK_ITEMS.put(block2, item);
/*      */     }
/*      */     
/* 2289 */     return item;
/*      */   }
/*      */   
/*      */   public static Item register(Block block, BiFunction<Block, Item.Settings, Item> factory) {
/* 2293 */     return register(block, factory, new Item.Settings());
/*      */   }
/*      */ 
/*      */   
/*      */   public static Item register(Block block, BiFunction<Block, Item.Settings, Item> factory, Item.Settings settings) {
/* 2298 */     return register(keyOf(block.getRegistryEntry().registryKey()), itemSettings -> (Item)biFunction.apply(block, itemSettings), settings.useBlockPrefixedTranslationKey());
/*      */   }
/*      */ 
/*      */   
/*      */   public static Item register(String id, Function<Item.Settings, Item> factory) {
/* 2303 */     return register(keyOf(id), factory, new Item.Settings());
/*      */   }
/*      */   
/*      */   public static Item register(String id, Function<Item.Settings, Item> factory, Item.Settings settings) {
/* 2307 */     return register(keyOf(id), factory, settings);
/*      */   }
/*      */   
/*      */   public static Item register(String id, Item.Settings settings) {
/* 2311 */     return register(keyOf(id), Item::new, settings);
/*      */   }
/*      */   
/*      */   public static Item register(String id) {
/* 2315 */     return register(keyOf(id), Item::new, new Item.Settings());
/*      */   }
/*      */   
/*      */   public static Item register(RegistryKey<Item> key, Function<Item.Settings, Item> factory) {
/* 2319 */     return register(key, factory, new Item.Settings());
/*      */   }
/*      */   
/*      */   public static Item register(RegistryKey<Item> key, Function<Item.Settings, Item> factory, Item.Settings settings) {
/* 2323 */     Item item = factory.apply(settings.registryKey(key));
/* 2324 */     if (item instanceof BlockItem) { BlockItem blockItem = (BlockItem)item;
/* 2325 */       blockItem.appendBlocks(Item.BLOCK_ITEMS, item); }
/*      */ 
/*      */     
/* 2328 */     return (Item)Registry.register((Registry)Registries.ITEM, key, item);
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\Items.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */