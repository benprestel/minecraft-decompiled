/*      */ package net.minecraft.block;
/*      */ import com.google.common.collect.UnmodifiableIterator;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.ToIntFunction;
/*      */ import net.minecraft.block.cauldron.CauldronBehavior;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.BlockEntityType;
/*      */ import net.minecraft.block.entity.ShulkerBoxBlockEntity;
/*      */ import net.minecraft.block.enums.BedPart;
/*      */ import net.minecraft.block.enums.NoteBlockInstrument;
/*      */ import net.minecraft.block.enums.SculkSensorPhase;
/*      */ import net.minecraft.block.enums.TrialSpawnerState;
/*      */ import net.minecraft.block.enums.VaultState;
/*      */ import net.minecraft.block.piston.PistonBehavior;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.fluid.Fluids;
/*      */ import net.minecraft.item.ItemKeys;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.particle.TintedParticleEffect;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.sound.BlockSoundGroup;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.state.property.Properties;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.util.ColorCode;
/*      */ import net.minecraft.util.DyeColor;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*      */ import net.minecraft.util.math.intprovider.IntProvider;
/*      */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.biome.Biome;
/*      */ import net.minecraft.world.gen.feature.TreeConfiguredFeatures;
/*      */ import net.minecraft.world.gen.feature.UndergroundConfiguredFeatures;
/*      */ import net.minecraft.world.gen.feature.VegetationConfiguredFeatures;
/*      */ 
/*      */ public class Blocks {
/*      */   private static final AbstractBlock.ContextPredicate SHULKER_BOX_SUFFOCATES_PREDICATE;
/*      */   private static final AbstractBlock.ContextPredicate PISTON_SUFFOCATES_PREDICATE;
/*   47 */   public static final Block AIR = register("air", AirBlock::new, AbstractBlock.Settings.create().replaceable().noCollision().dropsNothing().air()), STONE = register("stone", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), GRANITE = register("granite", AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), POLISHED_GRANITE = register("polished_granite", AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), DIORITE = register("diorite", AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), POLISHED_DIORITE = register("polished_diorite", AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), ANDESITE = register("andesite", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), POLISHED_ANDESITE = register("polished_andesite", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), GRASS_BLOCK = register("grass_block", GrassBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_GREEN).ticksRandomly().strength(0.6F).sounds(BlockSoundGroup.GRASS)), DIRT = register("dirt", AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).strength(0.5F).sounds(BlockSoundGroup.GRAVEL)), COARSE_DIRT = register("coarse_dirt", AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).strength(0.5F).sounds(BlockSoundGroup.GRAVEL)), PODZOL = register("podzol", SnowyBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).strength(0.5F).sounds(BlockSoundGroup.GRAVEL)), COBBLESTONE = register("cobblestone", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), OAK_PLANKS = register("oak_planks", AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), SPRUCE_PLANKS = register("spruce_planks", AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), BIRCH_PLANKS = register("birch_planks", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), JUNGLE_PLANKS = register("jungle_planks", AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), ACACIA_PLANKS = register("acacia_planks", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), CHERRY_PLANKS = register("cherry_planks", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable()), DARK_OAK_PLANKS = register("dark_oak_planks", AbstractBlock.Settings.create().mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), PALE_OAK_WOOD = register("pale_oak_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), PALE_OAK_PLANKS = register("pale_oak_planks", AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), MANGROVE_PLANKS = register("mangrove_planks", AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), BAMBOO_PLANKS = register("bamboo_planks", AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable()), BAMBOO_MOSAIC = register("bamboo_mosaic", AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable()); public static final Block OAK_SAPLING; public static final Block SPRUCE_SAPLING; public static final Block BIRCH_SAPLING; public static final Block JUNGLE_SAPLING; public static final Block ACACIA_SAPLING; public static final Block CHERRY_SAPLING; public static final Block DARK_OAK_SAPLING; public static final Block PALE_OAK_SAPLING; public static final Block MANGROVE_PROPAGULE; static { SHULKER_BOX_SUFFOCATES_PREDICATE = ((state, world, pos) -> { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof ShulkerBoxBlockEntity) { ShulkerBoxBlockEntity shulkerBoxBlockEntity = (ShulkerBoxBlockEntity)blockEntity; return shulkerBoxBlockEntity.suffocates(); }  return true; }); PISTON_SUFFOCATES_PREDICATE = ((state, world, pos) -> !((Boolean)state.get((Property)PistonBlock.EXTENDED)).booleanValue()); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*  171 */     OAK_SAPLING = register("oak_sapling", settings -> new SaplingBlock(SaplingGenerator.OAK, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  182 */     SPRUCE_SAPLING = register("spruce_sapling", settings -> new SaplingBlock(SaplingGenerator.SPRUCE, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  193 */     BIRCH_SAPLING = register("birch_sapling", settings -> new SaplingBlock(SaplingGenerator.BIRCH, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  204 */     JUNGLE_SAPLING = register("jungle_sapling", settings -> new SaplingBlock(SaplingGenerator.JUNGLE, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  215 */     ACACIA_SAPLING = register("acacia_sapling", settings -> new SaplingBlock(SaplingGenerator.ACACIA, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  226 */     CHERRY_SAPLING = register("cherry_sapling", settings -> new SaplingBlock(SaplingGenerator.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MapColor.PINK).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CHERRY_SAPLING).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  237 */     DARK_OAK_SAPLING = register("dark_oak_sapling", settings -> new SaplingBlock(SaplingGenerator.DARK_OAK, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  248 */     PALE_OAK_SAPLING = register("pale_oak_sapling", settings -> new SaplingBlock(SaplingGenerator.PALE_OAK, settings), AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  259 */     MANGROVE_PROPAGULE = register("mangrove_propagule", settings -> new PropaguleBlock(SaplingGenerator.MANGROVE, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block BEDROCK = register("bedrock", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).strength(-1.0F, 3600000.0F).dropsNothing().allowsSpawning(Blocks::never));
/*      */   
/*      */   public static final Block WATER;
/*      */   
/*      */   public static final Block LAVA;
/*      */   
/*      */   public static final Block SAND;
/*      */   public static final Block SUSPICIOUS_SAND;
/*      */   public static final Block RED_SAND;
/*      */   public static final Block GRAVEL;
/*      */   public static final Block SUSPICIOUS_GRAVEL;
/*      */   public static final Block GOLD_ORE;
/*      */   public static final Block DEEPSLATE_GOLD_ORE;
/*      */   public static final Block IRON_ORE;
/*      */   public static final Block DEEPSLATE_IRON_ORE;
/*      */   public static final Block COAL_ORE;
/*      */   public static final Block DEEPSLATE_COAL_ORE;
/*      */   public static final Block NETHER_GOLD_ORE;
/*      */   
/*      */   static
/*      */   {
/*  280 */     WATER = register("water", settings -> new FluidBlock(Fluids.WATER, settings), AbstractBlock.Settings.create().mapColor(MapColor.WATER_BLUE).replaceable().noCollision().strength(100.0F).pistonBehavior(PistonBehavior.DESTROY).dropsNothing().liquid().sounds(BlockSoundGroup.INTENTIONALLY_EMPTY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  300 */     LAVA = register("lava", settings -> new FluidBlock(Fluids.LAVA, settings), AbstractBlock.Settings.create().mapColor(MapColor.BRIGHT_RED).replaceable().noCollision().ticksRandomly().strength(100.0F).luminance(state -> 15).pistonBehavior(PistonBehavior.DESTROY).dropsNothing().liquid().sounds(BlockSoundGroup.INTENTIONALLY_EMPTY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  308 */     SAND = register("sand", settings -> new SandBlock(new ColorCode(14406560), settings), AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  313 */     SUSPICIOUS_SAND = register("suspicious_sand", settings -> new BrushableBlock(SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, settings), AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.SNARE).strength(0.25F).sounds(BlockSoundGroup.SUSPICIOUS_SAND).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  323 */     RED_SAND = register("red_sand", settings -> new SandBlock(new ColorCode(11098145), settings), AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  328 */     GRAVEL = register("gravel", settings -> new ColoredFallingBlock(new ColorCode(-8356741), settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.SNARE).strength(0.6F).sounds(BlockSoundGroup.GRAVEL));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  333 */     SUSPICIOUS_GRAVEL = register("suspicious_gravel", settings -> new BrushableBlock(GRAVEL, SoundEvents.ITEM_BRUSH_BRUSHING_GRAVEL, SoundEvents.ITEM_BRUSH_BRUSHING_GRAVEL, settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.SNARE).strength(0.25F).sounds(BlockSoundGroup.SUSPICIOUS_GRAVEL).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  343 */     GOLD_ORE = register("gold_ore", settings -> new ExperienceDroppingBlock((IntProvider)ConstantIntProvider.create(0), settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  348 */     DEEPSLATE_GOLD_ORE = register("deepslate_gold_ore", settings -> new ExperienceDroppingBlock((IntProvider)ConstantIntProvider.create(0), settings), AbstractBlock.Settings.copyShallow(GOLD_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  353 */     IRON_ORE = register("iron_ore", settings -> new ExperienceDroppingBlock((IntProvider)ConstantIntProvider.create(0), settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  358 */     DEEPSLATE_IRON_ORE = register("deepslate_iron_ore", settings -> new ExperienceDroppingBlock((IntProvider)ConstantIntProvider.create(0), settings), AbstractBlock.Settings.copyShallow(IRON_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  363 */     COAL_ORE = register("coal_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(0, 2), settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  368 */     DEEPSLATE_COAL_ORE = register("deepslate_coal_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(0, 2), settings), AbstractBlock.Settings.copyShallow(COAL_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  373 */     NETHER_GOLD_ORE = register("nether_gold_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(0, 1), settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F).sounds(BlockSoundGroup.NETHER_GOLD_ORE)); } public static final Block OAK_LOG = register("oak_log", PillarBlock::new, createLogSettings(MapColor.OAK_TAN, MapColor.SPRUCE_BROWN, BlockSoundGroup.WOOD)), SPRUCE_LOG = register("spruce_log", PillarBlock::new, createLogSettings(MapColor.SPRUCE_BROWN, MapColor.BROWN, BlockSoundGroup.WOOD)), BIRCH_LOG = register("birch_log", PillarBlock::new, createLogSettings(MapColor.PALE_YELLOW, MapColor.OFF_WHITE, BlockSoundGroup.WOOD)), JUNGLE_LOG = register("jungle_log", PillarBlock::new, createLogSettings(MapColor.DIRT_BROWN, MapColor.SPRUCE_BROWN, BlockSoundGroup.WOOD)), ACACIA_LOG = register("acacia_log", PillarBlock::new, createLogSettings(MapColor.ORANGE, MapColor.STONE_GRAY, BlockSoundGroup.WOOD)), CHERRY_LOG = register("cherry_log", PillarBlock::new, createLogSettings(MapColor.TERRACOTTA_WHITE, MapColor.TERRACOTTA_GRAY, BlockSoundGroup.CHERRY_WOOD)), DARK_OAK_LOG = register("dark_oak_log", PillarBlock::new, createLogSettings(MapColor.BROWN, MapColor.BROWN, BlockSoundGroup.WOOD)), PALE_OAK_LOG = register("pale_oak_log", PillarBlock::new, createLogSettings(PALE_OAK_PLANKS.getDefaultMapColor(), PALE_OAK_WOOD.getDefaultMapColor(), BlockSoundGroup.WOOD)), MANGROVE_LOG = register("mangrove_log", PillarBlock::new, createLogSettings(MapColor.RED, MapColor.SPRUCE_BROWN, BlockSoundGroup.WOOD)), MANGROVE_ROOTS = register("mangrove_roots", MangroveRootsBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(0.7F).sounds(BlockSoundGroup.MANGROVE_ROOTS).nonOpaque().suffocates(Blocks::never).blockVision(Blocks::never).nonOpaque().burnable()), MUDDY_MANGROVE_ROOTS = register("muddy_mangrove_roots", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).strength(0.7F).sounds(BlockSoundGroup.MUDDY_MANGROVE_ROOTS)), BAMBOO_BLOCK = register("bamboo_block", PillarBlock::new, createLogSettings(MapColor.YELLOW, MapColor.DARK_GREEN, BlockSoundGroup.BAMBOO_WOOD)), STRIPPED_SPRUCE_LOG = register("stripped_spruce_log", PillarBlock::new, createLogSettings(MapColor.SPRUCE_BROWN, MapColor.SPRUCE_BROWN, BlockSoundGroup.WOOD)), STRIPPED_BIRCH_LOG = register("stripped_birch_log", PillarBlock::new, createLogSettings(MapColor.PALE_YELLOW, MapColor.PALE_YELLOW, BlockSoundGroup.WOOD)), STRIPPED_JUNGLE_LOG = register("stripped_jungle_log", PillarBlock::new, createLogSettings(MapColor.DIRT_BROWN, MapColor.DIRT_BROWN, BlockSoundGroup.WOOD)), STRIPPED_ACACIA_LOG = register("stripped_acacia_log", PillarBlock::new, createLogSettings(MapColor.ORANGE, MapColor.ORANGE, BlockSoundGroup.WOOD)), STRIPPED_CHERRY_LOG = register("stripped_cherry_log", PillarBlock::new, createLogSettings(MapColor.TERRACOTTA_WHITE, MapColor.TERRACOTTA_PINK, BlockSoundGroup.CHERRY_WOOD)), STRIPPED_DARK_OAK_LOG = register("stripped_dark_oak_log", PillarBlock::new, createLogSettings(MapColor.BROWN, MapColor.BROWN, BlockSoundGroup.WOOD)), STRIPPED_PALE_OAK_LOG = register("stripped_pale_oak_log", PillarBlock::new, createLogSettings(PALE_OAK_PLANKS.getDefaultMapColor(), PALE_OAK_PLANKS.getDefaultMapColor(), BlockSoundGroup.WOOD)), STRIPPED_OAK_LOG = register("stripped_oak_log", PillarBlock::new, createLogSettings(MapColor.OAK_TAN, MapColor.OAK_TAN, BlockSoundGroup.WOOD)), STRIPPED_MANGROVE_LOG = register("stripped_mangrove_log", PillarBlock::new, createLogSettings(MapColor.RED, MapColor.RED, BlockSoundGroup.WOOD)), STRIPPED_BAMBOO_BLOCK = register("stripped_bamboo_block", PillarBlock::new, createLogSettings(MapColor.YELLOW, MapColor.YELLOW, BlockSoundGroup.BAMBOO_WOOD)), OAK_WOOD = register("oak_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), SPRUCE_WOOD = register("spruce_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), BIRCH_WOOD = register("birch_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), JUNGLE_WOOD = register("jungle_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), ACACIA_WOOD = register("acacia_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), CHERRY_WOOD = register("cherry_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable()), DARK_OAK_WOOD = register("dark_oak_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), MANGROVE_WOOD = register("mangrove_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_OAK_WOOD = register("stripped_oak_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_SPRUCE_WOOD = register("stripped_spruce_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_BIRCH_WOOD = register("stripped_birch_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_JUNGLE_WOOD = register("stripped_jungle_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_ACACIA_WOOD = register("stripped_acacia_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_CHERRY_WOOD = register("stripped_cherry_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable()), STRIPPED_DARK_OAK_WOOD = register("stripped_dark_oak_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_PALE_OAK_WOOD = register("stripped_pale_oak_wood", PillarBlock::new, AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable()), STRIPPED_MANGROVE_WOOD = register("stripped_mangrove_wood", PillarBlock::new, createLogSettings(MapColor.RED, MapColor.RED, BlockSoundGroup.WOOD));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block OAK_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SPRUCE_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BIRCH_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block JUNGLE_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ACACIA_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CHERRY_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block DARK_OAK_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block PALE_OAK_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block MANGROVE_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block AZALEA_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block FLOWERING_AZALEA_LEAVES;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*  553 */     OAK_LEAVES = register("oak_leaves", settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
/*      */ 
/*      */     
/*  556 */     SPRUCE_LEAVES = register("spruce_leaves", settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
/*      */ 
/*      */     
/*  559 */     BIRCH_LEAVES = register("birch_leaves", settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
/*      */ 
/*      */     
/*  562 */     JUNGLE_LEAVES = register("jungle_leaves", settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
/*      */ 
/*      */     
/*  565 */     ACACIA_LEAVES = register("acacia_leaves", settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
/*      */ 
/*      */ 
/*      */     
/*  569 */     CHERRY_LEAVES = register("cherry_leaves", settings -> new UntintedParticleLeavesBlock(0.1F, (ParticleEffect)ParticleTypes.CHERRY_LEAVES, settings), AbstractBlock.Settings.create().mapColor(MapColor.PINK).strength(0.2F).ticksRandomly().sounds(BlockSoundGroup.CHERRY_LEAVES).nonOpaque().allowsSpawning(Blocks::canSpawnOnLeaves).suffocates(Blocks::never).blockVision(Blocks::never).burnable().pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  584 */     DARK_OAK_LEAVES = register("dark_oak_leaves", settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
/*      */ 
/*      */ 
/*      */     
/*  588 */     PALE_OAK_LEAVES = register("pale_oak_leaves", settings -> new UntintedParticleLeavesBlock(0.02F, (ParticleEffect)ParticleTypes.PALE_OAK_LEAVES, settings), AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).strength(0.2F).ticksRandomly().sounds(BlockSoundGroup.GRASS).nonOpaque().allowsSpawning(Blocks::canSpawnOnLeaves).suffocates(Blocks::never).blockVision(Blocks::never).burnable().pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  603 */     MANGROVE_LEAVES = register("mangrove_leaves", settings -> new MangroveLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
/*      */ 
/*      */ 
/*      */     
/*  607 */     AZALEA_LEAVES = register("azalea_leaves", settings -> new UntintedParticleLeavesBlock(0.01F, (ParticleEffect)TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, -9399763), settings), createLeavesSettings(BlockSoundGroup.AZALEA_LEAVES));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  612 */     FLOWERING_AZALEA_LEAVES = register("flowering_azalea_leaves", settings -> new UntintedParticleLeavesBlock(0.01F, (ParticleEffect)TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, -9399763), settings), createLeavesSettings(BlockSoundGroup.AZALEA_LEAVES)); } public static final Block SPONGE = register("sponge", SpongeBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).strength(0.6F).sounds(BlockSoundGroup.SPONGE)), WET_SPONGE = register("wet_sponge", WetSpongeBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).strength(0.6F).sounds(BlockSoundGroup.WET_SPONGE)), GLASS = register("glass", TransparentBlock::new, AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque().allowsSpawning(Blocks::never).solidBlock(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block LAPIS_ORE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block DEEPSLATE_LAPIS_ORE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/*  636 */     LAPIS_ORE = register("lapis_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(2, 5), settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  641 */     DEEPSLATE_LAPIS_ORE = register("deepslate_lapis_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(2, 5), settings), AbstractBlock.Settings.copyShallow(LAPIS_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE)); } public static final Block LAPIS_BLOCK = register("lapis_block", AbstractBlock.Settings.create().mapColor(MapColor.LAPIS_BLUE).requiresTool().strength(3.0F, 3.0F)), DISPENSER = register("dispenser", DispenserBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.5F)), SANDSTONE = register("sandstone", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), CHISELED_SANDSTONE = register("chiseled_sandstone", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), CUT_SANDSTONE = register("cut_sandstone", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), NOTE_BLOCK = register("note_block", NoteBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).sounds(BlockSoundGroup.WOOD).strength(0.8F).burnable()), WHITE_BED = registerBedBlock("white_bed", DyeColor.WHITE), ORANGE_BED = registerBedBlock("orange_bed", DyeColor.ORANGE), MAGENTA_BED = registerBedBlock("magenta_bed", DyeColor.MAGENTA), LIGHT_BLUE_BED = registerBedBlock("light_blue_bed", DyeColor.LIGHT_BLUE), YELLOW_BED = registerBedBlock("yellow_bed", DyeColor.YELLOW), LIME_BED = registerBedBlock("lime_bed", DyeColor.LIME), PINK_BED = registerBedBlock("pink_bed", DyeColor.PINK), GRAY_BED = registerBedBlock("gray_bed", DyeColor.GRAY), LIGHT_GRAY_BED = registerBedBlock("light_gray_bed", DyeColor.LIGHT_GRAY), CYAN_BED = registerBedBlock("cyan_bed", DyeColor.CYAN), PURPLE_BED = registerBedBlock("purple_bed", DyeColor.PURPLE), BLUE_BED = registerBedBlock("blue_bed", DyeColor.BLUE), BROWN_BED = registerBedBlock("brown_bed", DyeColor.BROWN), GREEN_BED = registerBedBlock("green_bed", DyeColor.GREEN), RED_BED = registerBedBlock("red_bed", DyeColor.RED), BLACK_BED = registerBedBlock("black_bed", DyeColor.BLACK), POWERED_RAIL = register("powered_rail", PoweredRailBlock::new, AbstractBlock.Settings.create().noCollision().strength(0.7F).sounds(BlockSoundGroup.METAL)), DETECTOR_RAIL = register("detector_rail", DetectorRailBlock::new, AbstractBlock.Settings.create().noCollision().strength(0.7F).sounds(BlockSoundGroup.METAL));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block STICKY_PISTON;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  688 */   public static final Block COBWEB = register("cobweb", CobwebBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WHITE_GRAY).sounds(BlockSoundGroup.COBWEB).solid().noCollision().requiresTool().strength(4.0F).pistonBehavior(PistonBehavior.DESTROY)), SHORT_GRASS = register("short_grass", ShortPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XYZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), FERN = register("fern", ShortPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XYZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), DEAD_BUSH = register("dead_bush", DryVegetationBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).burnable().pistonBehavior(PistonBehavior.DESTROY)), BUSH = register("bush", BushBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).burnable().pistonBehavior(PistonBehavior.DESTROY)), SHORT_DRY_GRASS = register("short_dry_grass", ShortDryGrassBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).burnable().offset(AbstractBlock.OffsetType.XYZ).pistonBehavior(PistonBehavior.DESTROY)), TALL_DRY_GRASS = register("tall_dry_grass", TallDryGrassBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).burnable().offset(AbstractBlock.OffsetType.XYZ).pistonBehavior(PistonBehavior.DESTROY)), SEAGRASS = register("seagrass", SeagrassBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WATER_BLUE).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY)), TALL_SEAGRASS = register("tall_seagrass", TallSeagrassBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WATER_BLUE).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY)); public static final Block PISTON; static { STICKY_PISTON = register("sticky_piston", settings -> new PistonBlock(true, settings), createPistonSettings()); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block DANDELION;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TORCHFLOWER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block POPPY;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BLUE_ORCHID;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ALLIUM;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block AZURE_BLUET;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block RED_TULIP;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ORANGE_TULIP;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  800 */   public static final Block PISTON_HEAD = register("piston_head", PistonHeadBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).strength(1.5F).dropsNothing().pistonBehavior(PistonBehavior.BLOCK)), WHITE_WOOL = register("white_wool", AbstractBlock.Settings.create().mapColor(MapColor.WHITE).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), ORANGE_WOOL = register("orange_wool", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), MAGENTA_WOOL = register("magenta_wool", AbstractBlock.Settings.create().mapColor(MapColor.MAGENTA).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), LIGHT_BLUE_WOOL = register("light_blue_wool", AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), YELLOW_WOOL = register("yellow_wool", AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), LIME_WOOL = register("lime_wool", AbstractBlock.Settings.create().mapColor(MapColor.LIME).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), PINK_WOOL = register("pink_wool", AbstractBlock.Settings.create().mapColor(MapColor.PINK).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), GRAY_WOOL = register("gray_wool", AbstractBlock.Settings.create().mapColor(MapColor.GRAY).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), LIGHT_GRAY_WOOL = register("light_gray_wool", AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), CYAN_WOOL = register("cyan_wool", AbstractBlock.Settings.create().mapColor(MapColor.CYAN).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), PURPLE_WOOL = register("purple_wool", AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), BLUE_WOOL = register("blue_wool", AbstractBlock.Settings.create().mapColor(MapColor.BLUE).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), BROWN_WOOL = register("brown_wool", AbstractBlock.Settings.create().mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), GREEN_WOOL = register("green_wool", AbstractBlock.Settings.create().mapColor(MapColor.GREEN).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), RED_WOOL = register("red_wool", AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), BLACK_WOOL = register("black_wool", AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.GUITAR).strength(0.8F).sounds(BlockSoundGroup.WOOL).burnable()), MOVING_PISTON = register("moving_piston", PistonExtensionBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).solid().strength(-1.0F).dynamicBounds().dropsNothing().nonOpaque().solidBlock(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never).pistonBehavior(PistonBehavior.BLOCK)); public static final Block WHITE_TULIP; public static final Block PINK_TULIP; public static final Block OXEYE_DAISY; public static final Block CORNFLOWER; public static final Block WITHER_ROSE; public static final Block LILY_OF_THE_VALLEY; public static final Block BROWN_MUSHROOM; public static final Block RED_MUSHROOM; static { PISTON = register("piston", settings -> new PistonBlock(false, settings), createPistonSettings()); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*  887 */     DANDELION = register("dandelion", settings -> new FlowerBlock(StatusEffects.SATURATION, 0.35F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  898 */     TORCHFLOWER = register("torchflower", settings -> new FlowerBlock(StatusEffects.NIGHT_VISION, 5.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  909 */     POPPY = register("poppy", settings -> new FlowerBlock(StatusEffects.NIGHT_VISION, 5.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  920 */     BLUE_ORCHID = register("blue_orchid", settings -> new FlowerBlock(StatusEffects.SATURATION, 0.35F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  931 */     ALLIUM = register("allium", settings -> new FlowerBlock(StatusEffects.FIRE_RESISTANCE, 3.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  942 */     AZURE_BLUET = register("azure_bluet", settings -> new FlowerBlock(StatusEffects.BLINDNESS, 11.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  953 */     RED_TULIP = register("red_tulip", settings -> new FlowerBlock(StatusEffects.WEAKNESS, 7.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  964 */     ORANGE_TULIP = register("orange_tulip", settings -> new FlowerBlock(StatusEffects.WEAKNESS, 7.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  975 */     WHITE_TULIP = register("white_tulip", settings -> new FlowerBlock(StatusEffects.WEAKNESS, 7.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  986 */     PINK_TULIP = register("pink_tulip", settings -> new FlowerBlock(StatusEffects.WEAKNESS, 7.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  997 */     OXEYE_DAISY = register("oxeye_daisy", settings -> new FlowerBlock(StatusEffects.REGENERATION, 7.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1008 */     CORNFLOWER = register("cornflower", settings -> new FlowerBlock(StatusEffects.JUMP_BOOST, 5.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1019 */     WITHER_ROSE = register("wither_rose", settings -> new WitherRoseBlock(StatusEffects.WITHER, 7.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1030 */     LILY_OF_THE_VALLEY = register("lily_of_the_valley", settings -> new FlowerBlock(StatusEffects.POISON, 11.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1048 */     BROWN_MUSHROOM = register("brown_mushroom", settings -> new MushroomPlantBlock(TreeConfiguredFeatures.HUGE_BROWN_MUSHROOM, settings), AbstractBlock.Settings.create().mapColor(MapColor.BROWN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).luminance(state -> 1).postProcess(Blocks::always).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1054 */     RED_MUSHROOM = register("red_mushroom", settings -> new MushroomPlantBlock(TreeConfiguredFeatures.HUGE_RED_MUSHROOM, settings), AbstractBlock.Settings.create().mapColor(MapColor.RED).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).postProcess(Blocks::always).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block GOLD_BLOCK = register("gold_block", AbstractBlock.Settings.create().mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BELL).requiresTool().strength(3.0F, 6.0F).sounds(BlockSoundGroup.METAL)), IRON_BLOCK = register("iron_block", AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresTool().strength(5.0F, 6.0F).sounds(BlockSoundGroup.IRON)), BRICKS = register("bricks", AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), TNT = register("tnt", TntBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BRIGHT_RED).breakInstantly().sounds(BlockSoundGroup.GRASS).burnable().solidBlock(Blocks::never)), BOOKSHELF = register("bookshelf", AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(1.5F).sounds(BlockSoundGroup.WOOD).burnable()), CHISELED_BOOKSHELF = register("chiseled_bookshelf", ChiseledBookshelfBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(1.5F).sounds(BlockSoundGroup.CHISELED_BOOKSHELF).burnable()), MOSSY_COBBLESTONE = register("mossy_cobblestone", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), OBSIDIAN = register("obsidian", AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(50.0F, 1200.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TORCH;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block WALL_TORCH;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 1114 */     TORCH = register("torch", settings -> new TorchBlock(ParticleTypes.FLAME, settings), AbstractBlock.Settings.create().noCollision().breakInstantly().luminance(state -> 14).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1119 */     WALL_TORCH = register("wall_torch", settings -> new WallTorchBlock(ParticleTypes.FLAME, settings), copyLootTable(TORCH, true).noCollision().breakInstantly().luminance(state -> 14).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1129 */   public static final Block FIRE = register("fire", FireBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BRIGHT_RED).replaceable().noCollision().breakInstantly().luminance(state -> 15).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1141 */   public static final Block SOUL_FIRE = register("soul_fire", SoulFireBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE).replaceable().noCollision().breakInstantly().luminance(state -> 10).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), SPAWNER = register("spawner", SpawnerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(5.0F).sounds(BlockSoundGroup.SPAWNER).nonOpaque()), CREAKING_HEART = register("creaking_heart", CreakingHeartBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).strength(10.0F).sounds(BlockSoundGroup.CREAKING_HEART)), OAK_STAIRS = registerOldStairsBlock("oak_stairs", OAK_PLANKS);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CHEST;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1164 */   public static final Block REDSTONE_WIRE = register("redstone_wire", RedstoneWireBlock::new, AbstractBlock.Settings.create().noCollision().breakInstantly().pistonBehavior(PistonBehavior.DESTROY)); public static final Block DIAMOND_ORE; public static final Block DEEPSLATE_DIAMOND_ORE; static { CHEST = register("chest", settings -> new ChestBlock((), settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable()); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 1172 */     DIAMOND_ORE = register("diamond_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(3, 7), settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1177 */     DEEPSLATE_DIAMOND_ORE = register("deepslate_diamond_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(3, 7), settings), AbstractBlock.Settings.copyShallow(DIAMOND_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE)); } public static final Block DIAMOND_BLOCK = register("diamond_block", AbstractBlock.Settings.create().mapColor(MapColor.DIAMOND_BLUE).requiresTool().strength(5.0F, 6.0F).sounds(BlockSoundGroup.METAL)), CRAFTING_TABLE = register("crafting_table", CraftingTableBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block WHEAT;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1192 */   public static final Block FARMLAND = register("farmland", FarmlandBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).ticksRandomly().strength(0.6F).sounds(BlockSoundGroup.GRAVEL).blockVision(Blocks::always).suffocates(Blocks::always)), FURNACE = register("furnace", FurnaceBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.5F).luminance(createLightLevelFromLitBlockState(13))); public static final Block OAK_SIGN; public static final Block SPRUCE_SIGN; public static final Block BIRCH_SIGN; public static final Block ACACIA_SIGN; public static final Block CHERRY_SIGN; public static final Block JUNGLE_SIGN; public static final Block DARK_OAK_SIGN; public static final Block PALE_OAK_SIGN; public static final Block MANGROVE_SIGN; public static final Block BAMBOO_SIGN; public static final Block OAK_DOOR; static { WHEAT = register("wheat", CropBlock::new, AbstractBlock.Settings.create().mapColor(state -> (((Integer)state.get((Property)CropBlock.AGE)).intValue() >= 6) ? MapColor.YELLOW : MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 1222 */     OAK_SIGN = register("oak_sign", settings -> new SignBlock(WoodType.OAK, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1227 */     SPRUCE_SIGN = register("spruce_sign", settings -> new SignBlock(WoodType.SPRUCE, settings), AbstractBlock.Settings.create().mapColor(SPRUCE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1238 */     BIRCH_SIGN = register("birch_sign", settings -> new SignBlock(WoodType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1243 */     ACACIA_SIGN = register("acacia_sign", settings -> new SignBlock(WoodType.ACACIA, settings), AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1248 */     CHERRY_SIGN = register("cherry_sign", settings -> new SignBlock(WoodType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(CHERRY_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1259 */     JUNGLE_SIGN = register("jungle_sign", settings -> new SignBlock(WoodType.JUNGLE, settings), AbstractBlock.Settings.create().mapColor(JUNGLE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1270 */     DARK_OAK_SIGN = register("dark_oak_sign", settings -> new SignBlock(WoodType.DARK_OAK, settings), AbstractBlock.Settings.create().mapColor(DARK_OAK_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1281 */     PALE_OAK_SIGN = register("pale_oak_sign", settings -> new SignBlock(WoodType.PALE_OAK, settings), AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1292 */     MANGROVE_SIGN = register("mangrove_sign", settings -> new SignBlock(WoodType.MANGROVE, settings), AbstractBlock.Settings.create().mapColor(MANGROVE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1303 */     BAMBOO_SIGN = register("bamboo_sign", settings -> new SignBlock(WoodType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(BAMBOO_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1314 */     OAK_DOOR = register("oak_door", settings -> new DoorBlock(BlockSetType.OAK, settings), AbstractBlock.Settings.create().mapColor(OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY)); } public static final Block LADDER = register("ladder", LadderBlock::new, AbstractBlock.Settings.create().notSolid().strength(0.4F).sounds(BlockSoundGroup.LADDER).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)), RAIL = register("rail", RailBlock::new, AbstractBlock.Settings.create().noCollision().strength(0.7F).sounds(BlockSoundGroup.METAL)), COBBLESTONE_STAIRS = registerOldStairsBlock("cobblestone_stairs", COBBLESTONE);
/*      */   public static final Block OAK_WALL_SIGN; public static final Block SPRUCE_WALL_SIGN;
/*      */   public static final Block BIRCH_WALL_SIGN;
/*      */   public static final Block ACACIA_WALL_SIGN;
/*      */   public static final Block CHERRY_WALL_SIGN;
/*      */   public static final Block JUNGLE_WALL_SIGN;
/*      */   public static final Block DARK_OAK_WALL_SIGN;
/*      */   public static final Block PALE_OAK_WALL_SIGN;
/*      */   public static final Block MANGROVE_WALL_SIGN;
/*      */   public static final Block BAMBOO_WALL_SIGN;
/*      */   public static final Block OAK_HANGING_SIGN;
/*      */   public static final Block SPRUCE_HANGING_SIGN;
/*      */   public static final Block BIRCH_HANGING_SIGN;
/*      */   public static final Block ACACIA_HANGING_SIGN;
/*      */   public static final Block CHERRY_HANGING_SIGN;
/*      */   public static final Block JUNGLE_HANGING_SIGN;
/*      */   public static final Block DARK_OAK_HANGING_SIGN;
/*      */   
/* 1332 */   static { OAK_WALL_SIGN = register("oak_wall_sign", settings -> new WallSignBlock(WoodType.OAK, settings), copyLootTable(OAK_SIGN, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1337 */     SPRUCE_WALL_SIGN = register("spruce_wall_sign", settings -> new WallSignBlock(WoodType.SPRUCE, settings), copyLootTable(SPRUCE_SIGN, true).mapColor(SPRUCE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1348 */     BIRCH_WALL_SIGN = register("birch_wall_sign", settings -> new WallSignBlock(WoodType.BIRCH, settings), copyLootTable(BIRCH_SIGN, true).mapColor(MapColor.PALE_YELLOW).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1353 */     ACACIA_WALL_SIGN = register("acacia_wall_sign", settings -> new WallSignBlock(WoodType.ACACIA, settings), copyLootTable(ACACIA_SIGN, true).mapColor(MapColor.ORANGE).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1358 */     CHERRY_WALL_SIGN = register("cherry_wall_sign", settings -> new WallSignBlock(WoodType.CHERRY, settings), copyLootTable(CHERRY_SIGN, true).mapColor(CHERRY_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1369 */     JUNGLE_WALL_SIGN = register("jungle_wall_sign", settings -> new WallSignBlock(WoodType.JUNGLE, settings), copyLootTable(JUNGLE_SIGN, true).mapColor(JUNGLE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1380 */     DARK_OAK_WALL_SIGN = register("dark_oak_wall_sign", settings -> new WallSignBlock(WoodType.DARK_OAK, settings), copyLootTable(DARK_OAK_SIGN, true).mapColor(DARK_OAK_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1391 */     PALE_OAK_WALL_SIGN = register("pale_oak_wall_sign", settings -> new WallSignBlock(WoodType.PALE_OAK, settings), copyLootTable(PALE_OAK_SIGN, true).mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1402 */     MANGROVE_WALL_SIGN = register("mangrove_wall_sign", settings -> new WallSignBlock(WoodType.MANGROVE, settings), copyLootTable(MANGROVE_SIGN, true).mapColor(MANGROVE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1413 */     BAMBOO_WALL_SIGN = register("bamboo_wall_sign", settings -> new WallSignBlock(WoodType.BAMBOO, settings), copyLootTable(BAMBOO_SIGN, true).mapColor(BAMBOO_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1424 */     OAK_HANGING_SIGN = register("oak_hanging_sign", settings -> new HangingSignBlock(WoodType.OAK, settings), AbstractBlock.Settings.create().mapColor(OAK_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1429 */     SPRUCE_HANGING_SIGN = register("spruce_hanging_sign", settings -> new HangingSignBlock(WoodType.SPRUCE, settings), AbstractBlock.Settings.create().mapColor(SPRUCE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1440 */     BIRCH_HANGING_SIGN = register("birch_hanging_sign", settings -> new HangingSignBlock(WoodType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1445 */     ACACIA_HANGING_SIGN = register("acacia_hanging_sign", settings -> new HangingSignBlock(WoodType.ACACIA, settings), AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1450 */     CHERRY_HANGING_SIGN = register("cherry_hanging_sign", settings -> new HangingSignBlock(WoodType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_PINK).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1455 */     JUNGLE_HANGING_SIGN = register("jungle_hanging_sign", settings -> new HangingSignBlock(WoodType.JUNGLE, settings), AbstractBlock.Settings.create().mapColor(JUNGLE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1466 */     DARK_OAK_HANGING_SIGN = register("dark_oak_hanging_sign", settings -> new HangingSignBlock(WoodType.DARK_OAK, settings), AbstractBlock.Settings.create().mapColor(DARK_OAK_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1477 */     PALE_OAK_HANGING_SIGN = register("pale_oak_hanging_sign", settings -> new HangingSignBlock(WoodType.PALE_OAK, settings), AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1488 */     CRIMSON_HANGING_SIGN = register("crimson_hanging_sign", settings -> new HangingSignBlock(WoodType.CRIMSON, settings), AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1493 */     WARPED_HANGING_SIGN = register("warped_hanging_sign", settings -> new HangingSignBlock(WoodType.WARPED, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_AQUA).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1498 */     MANGROVE_HANGING_SIGN = register("mangrove_hanging_sign", settings -> new HangingSignBlock(WoodType.MANGROVE, settings), AbstractBlock.Settings.create().mapColor(MANGROVE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1509 */     BAMBOO_HANGING_SIGN = register("bamboo_hanging_sign", settings -> new HangingSignBlock(WoodType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1514 */     OAK_WALL_HANGING_SIGN = register("oak_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.OAK, settings), copyLootTable(OAK_HANGING_SIGN, true).mapColor(OAK_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1525 */     SPRUCE_WALL_HANGING_SIGN = register("spruce_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.SPRUCE, settings), copyLootTable(SPRUCE_HANGING_SIGN, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1530 */     BIRCH_WALL_HANGING_SIGN = register("birch_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.BIRCH, settings), copyLootTable(BIRCH_HANGING_SIGN, true).mapColor(MapColor.PALE_YELLOW).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1535 */     ACACIA_WALL_HANGING_SIGN = register("acacia_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.ACACIA, settings), copyLootTable(ACACIA_HANGING_SIGN, true).mapColor(MapColor.ORANGE).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1540 */     CHERRY_WALL_HANGING_SIGN = register("cherry_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.CHERRY, settings), copyLootTable(CHERRY_HANGING_SIGN, true).mapColor(MapColor.TERRACOTTA_PINK).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1551 */     JUNGLE_WALL_HANGING_SIGN = register("jungle_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.JUNGLE, settings), copyLootTable(JUNGLE_HANGING_SIGN, true).mapColor(JUNGLE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1562 */     DARK_OAK_WALL_HANGING_SIGN = register("dark_oak_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.DARK_OAK, settings), copyLootTable(DARK_OAK_HANGING_SIGN, true).mapColor(DARK_OAK_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1573 */     PALE_OAK_WALL_HANGING_SIGN = register("pale_oak_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.PALE_OAK, settings), copyLootTable(PALE_OAK_HANGING_SIGN, true).mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1584 */     MANGROVE_WALL_HANGING_SIGN = register("mangrove_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.MANGROVE, settings), copyLootTable(MANGROVE_HANGING_SIGN, true).mapColor(MANGROVE_LOG.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1595 */     CRIMSON_WALL_HANGING_SIGN = register("crimson_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.CRIMSON, settings), copyLootTable(CRIMSON_HANGING_SIGN, true).mapColor(MapColor.DULL_PINK).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1600 */     WARPED_WALL_HANGING_SIGN = register("warped_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.WARPED, settings), copyLootTable(WARPED_HANGING_SIGN, true).mapColor(MapColor.DARK_AQUA).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1605 */     BAMBOO_WALL_HANGING_SIGN = register("bamboo_wall_hanging_sign", settings -> new WallHangingSignBlock(WoodType.BAMBOO, settings), copyLootTable(BAMBOO_HANGING_SIGN, true).mapColor(MapColor.YELLOW).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).burnable()); } public static final Block PALE_OAK_HANGING_SIGN; public static final Block CRIMSON_HANGING_SIGN; public static final Block WARPED_HANGING_SIGN; public static final Block MANGROVE_HANGING_SIGN; public static final Block BAMBOO_HANGING_SIGN; public static final Block OAK_WALL_HANGING_SIGN; public static final Block SPRUCE_WALL_HANGING_SIGN; public static final Block BIRCH_WALL_HANGING_SIGN; public static final Block ACACIA_WALL_HANGING_SIGN; public static final Block CHERRY_WALL_HANGING_SIGN; public static final Block JUNGLE_WALL_HANGING_SIGN; public static final Block DARK_OAK_WALL_HANGING_SIGN; public static final Block PALE_OAK_WALL_HANGING_SIGN; public static final Block MANGROVE_WALL_HANGING_SIGN; public static final Block CRIMSON_WALL_HANGING_SIGN; public static final Block WARPED_WALL_HANGING_SIGN; public static final Block BAMBOO_WALL_HANGING_SIGN; public static final Block LEVER = register("lever", LeverBlock::new, AbstractBlock.Settings.create().noCollision().strength(0.5F).sounds(BlockSoundGroup.STONE).pistonBehavior(PistonBehavior.DESTROY)); public static final Block STONE_PRESSURE_PLATE; public static final Block IRON_DOOR; public static final Block OAK_PRESSURE_PLATE; public static final Block SPRUCE_PRESSURE_PLATE; public static final Block BIRCH_PRESSURE_PLATE; public static final Block JUNGLE_PRESSURE_PLATE;
/*      */   public static final Block ACACIA_PRESSURE_PLATE;
/*      */   public static final Block CHERRY_PRESSURE_PLATE;
/*      */   public static final Block DARK_OAK_PRESSURE_PLATE;
/*      */   public static final Block PALE_OAK_PRESSURE_PLATE;
/*      */   public static final Block MANGROVE_PRESSURE_PLATE;
/*      */   public static final Block BAMBOO_PRESSURE_PLATE;
/*      */   
/* 1613 */   static { STONE_PRESSURE_PLATE = register("stone_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.STONE, settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1624 */     IRON_DOOR = register("iron_door", settings -> new DoorBlock(BlockSetType.IRON, settings), AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).strength(5.0F).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1629 */     OAK_PRESSURE_PLATE = register("oak_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.OAK, settings), AbstractBlock.Settings.create().mapColor(OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1641 */     SPRUCE_PRESSURE_PLATE = register("spruce_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.SPRUCE, settings), AbstractBlock.Settings.create().mapColor(SPRUCE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1653 */     BIRCH_PRESSURE_PLATE = register("birch_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BIRCH_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1665 */     JUNGLE_PRESSURE_PLATE = register("jungle_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.JUNGLE, settings), AbstractBlock.Settings.create().mapColor(JUNGLE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1677 */     ACACIA_PRESSURE_PLATE = register("acacia_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.ACACIA, settings), AbstractBlock.Settings.create().mapColor(ACACIA_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1689 */     CHERRY_PRESSURE_PLATE = register("cherry_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(CHERRY_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1701 */     DARK_OAK_PRESSURE_PLATE = register("dark_oak_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.DARK_OAK, settings), AbstractBlock.Settings.create().mapColor(DARK_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1713 */     PALE_OAK_PRESSURE_PLATE = register("pale_oak_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.PALE_OAK, settings), AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1725 */     MANGROVE_PRESSURE_PLATE = register("mangrove_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.MANGROVE, settings), AbstractBlock.Settings.create().mapColor(MANGROVE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1737 */     BAMBOO_PRESSURE_PLATE = register("bamboo_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(BAMBOO_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY)); } public static final Block REDSTONE_ORE = register("redstone_ore", RedstoneOreBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().ticksRandomly().luminance(createLightLevelFromLitBlockState(9)).strength(3.0F, 3.0F)), DEEPSLATE_REDSTONE_ORE = register("deepslate_redstone_ore", RedstoneOreBlock::new, AbstractBlock.Settings.copyShallow(REDSTONE_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE)), REDSTONE_TORCH = register("redstone_torch", RedstoneTorchBlock::new, AbstractBlock.Settings.create().noCollision().breakInstantly().luminance(createLightLevelFromLitBlockState(7)).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY)), REDSTONE_WALL_TORCH = register("redstone_wall_torch", WallRedstoneTorchBlock::new, copyLootTable(REDSTONE_TORCH, true).noCollision().breakInstantly().luminance(createLightLevelFromLitBlockState(7)).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block STONE_BUTTON;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SNOW;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ICE;
/*      */ 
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
/* 1783 */     STONE_BUTTON = register("stone_button", settings -> new ButtonBlock(BlockSetType.STONE, 20, settings), createButtonSettings());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1795 */     SNOW = register("snow", SnowBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WHITE).replaceable().notSolid().ticksRandomly().strength(0.1F).requiresTool().sounds(BlockSoundGroup.SNOW).blockVision((state, world, pos) -> (((Integer)state.get((Property)SnowBlock.LAYERS)).intValue() >= 8)).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1808 */     ICE = register("ice", IceBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).slipperiness(0.98F).ticksRandomly().strength(0.5F).sounds(BlockSoundGroup.GLASS).nonOpaque().allowsSpawning((state, world, pos, entityType) -> (entityType == EntityType.POLAR_BEAR)).solidBlock(Blocks::never)); } public static final Block SNOW_BLOCK = register("snow_block", AbstractBlock.Settings.create().mapColor(MapColor.WHITE).requiresTool().strength(0.2F).sounds(BlockSoundGroup.SNOW)), CACTUS = register("cactus", CactusBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).ticksRandomly().strength(0.4F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), CACTUS_FLOWER = register("cactus_flower", CactusFlowerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PINK).noCollision().breakInstantly().burnable().sounds(BlockSoundGroup.CACTUS_FLOWER).pistonBehavior(PistonBehavior.DESTROY)), CLAY = register("clay", AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE_GRAY).instrument(NoteBlockInstrument.FLUTE).strength(0.6F).sounds(BlockSoundGroup.GRAVEL)), SUGAR_CANE = register("sugar_cane", SugarCaneBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY)), JUKEBOX = register("jukebox", JukeboxBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 6.0F).sounds(BlockSoundGroup.WOOD).burnable()), OAK_FENCE = register("oak_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), NETHERRACK = register("netherrack", NetherrackBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.4F).sounds(BlockSoundGroup.NETHERRACK)), SOUL_SAND = register("soul_sand", SoulSandBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.COW_BELL).strength(0.5F).velocityMultiplier(0.4F).sounds(BlockSoundGroup.SOUL_SAND).allowsSpawning(Blocks::always).solidBlock(Blocks::always).blockVision(Blocks::always).suffocates(Blocks::always)), SOUL_SOIL = register("soul_soil", AbstractBlock.Settings.create().mapColor(MapColor.BROWN).strength(0.5F).sounds(BlockSoundGroup.SOUL_SOIL)), BASALT = register("basalt", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F).sounds(BlockSoundGroup.BASALT)), POLISHED_BASALT = register("polished_basalt", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F).sounds(BlockSoundGroup.BASALT));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SOUL_TORCH;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SOUL_WALL_TORCH;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 1921 */     SOUL_TORCH = register("soul_torch", settings -> new TorchBlock(ParticleTypes.SOUL_FIRE_FLAME, settings), AbstractBlock.Settings.create().noCollision().breakInstantly().luminance(state -> 10).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1926 */     SOUL_WALL_TORCH = register("soul_wall_torch", settings -> new WallTorchBlock(ParticleTypes.SOUL_FIRE_FLAME, settings), copyLootTable(SOUL_TORCH, true).noCollision().breakInstantly().luminance(state -> 10).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1935 */   public static final Block GLOWSTONE = register("glowstone", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.PLING).strength(0.3F).sounds(BlockSoundGroup.GLASS).luminance(state -> 15).solidBlock(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1946 */   public static final Block NETHER_PORTAL = register("nether_portal", NetherPortalBlock::new, AbstractBlock.Settings.create().noCollision().ticksRandomly().strength(-1.0F).sounds(BlockSoundGroup.GLASS).luminance(state -> 11).pistonBehavior(PistonBehavior.BLOCK)), CARVED_PUMPKIN = register("carved_pumpkin", CarvedPumpkinBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).strength(1.0F).sounds(BlockSoundGroup.WOOD).allowsSpawning(Blocks::always).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1966 */   public static final Block JACK_O_LANTERN = register("jack_o_lantern", CarvedPumpkinBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).strength(1.0F).sounds(BlockSoundGroup.WOOD).luminance(state -> 15).allowsSpawning(Blocks::always).pistonBehavior(PistonBehavior.DESTROY)), CAKE = register("cake", CakeBlock::new, AbstractBlock.Settings.create().solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), REPEATER = register("repeater", RepeaterBlock::new, AbstractBlock.Settings.create().breakInstantly().sounds(BlockSoundGroup.STONE).pistonBehavior(PistonBehavior.DESTROY)), WHITE_STAINED_GLASS = registerStainedGlassBlock("white_stained_glass", DyeColor.WHITE), ORANGE_STAINED_GLASS = registerStainedGlassBlock("orange_stained_glass", DyeColor.ORANGE), MAGENTA_STAINED_GLASS = registerStainedGlassBlock("magenta_stained_glass", DyeColor.MAGENTA), LIGHT_BLUE_STAINED_GLASS = registerStainedGlassBlock("light_blue_stained_glass", DyeColor.LIGHT_BLUE), YELLOW_STAINED_GLASS = registerStainedGlassBlock("yellow_stained_glass", DyeColor.YELLOW), LIME_STAINED_GLASS = registerStainedGlassBlock("lime_stained_glass", DyeColor.LIME), PINK_STAINED_GLASS = registerStainedGlassBlock("pink_stained_glass", DyeColor.PINK), GRAY_STAINED_GLASS = registerStainedGlassBlock("gray_stained_glass", DyeColor.GRAY), LIGHT_GRAY_STAINED_GLASS = registerStainedGlassBlock("light_gray_stained_glass", DyeColor.LIGHT_GRAY), CYAN_STAINED_GLASS = registerStainedGlassBlock("cyan_stained_glass", DyeColor.CYAN), PURPLE_STAINED_GLASS = registerStainedGlassBlock("purple_stained_glass", DyeColor.PURPLE), BLUE_STAINED_GLASS = registerStainedGlassBlock("blue_stained_glass", DyeColor.BLUE), BROWN_STAINED_GLASS = registerStainedGlassBlock("brown_stained_glass", DyeColor.BROWN), GREEN_STAINED_GLASS = registerStainedGlassBlock("green_stained_glass", DyeColor.GREEN), RED_STAINED_GLASS = registerStainedGlassBlock("red_stained_glass", DyeColor.RED), BLACK_STAINED_GLASS = registerStainedGlassBlock("black_stained_glass", DyeColor.BLACK);
/*      */ 
/*      */   
/*      */   public static final Block OAK_TRAPDOOR;
/*      */ 
/*      */   
/*      */   public static final Block SPRUCE_TRAPDOOR;
/*      */ 
/*      */   
/*      */   public static final Block BIRCH_TRAPDOOR;
/*      */   
/*      */   public static final Block JUNGLE_TRAPDOOR;
/*      */   
/*      */   public static final Block ACACIA_TRAPDOOR;
/*      */   
/*      */   public static final Block CHERRY_TRAPDOOR;
/*      */   
/*      */   public static final Block DARK_OAK_TRAPDOOR;
/*      */   
/*      */   public static final Block PALE_OAK_TRAPDOOR;
/*      */   
/*      */   public static final Block MANGROVE_TRAPDOOR;
/*      */   
/*      */   public static final Block BAMBOO_TRAPDOOR;
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 1994 */     OAK_TRAPDOOR = register("oak_trapdoor", settings -> new TrapdoorBlock(BlockSetType.OAK, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2005 */     SPRUCE_TRAPDOOR = register("spruce_trapdoor", settings -> new TrapdoorBlock(BlockSetType.SPRUCE, settings), AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2016 */     BIRCH_TRAPDOOR = register("birch_trapdoor", settings -> new TrapdoorBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2027 */     JUNGLE_TRAPDOOR = register("jungle_trapdoor", settings -> new TrapdoorBlock(BlockSetType.JUNGLE, settings), AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2038 */     ACACIA_TRAPDOOR = register("acacia_trapdoor", settings -> new TrapdoorBlock(BlockSetType.ACACIA, settings), AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2049 */     CHERRY_TRAPDOOR = register("cherry_trapdoor", settings -> new TrapdoorBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2060 */     DARK_OAK_TRAPDOOR = register("dark_oak_trapdoor", settings -> new TrapdoorBlock(BlockSetType.DARK_OAK, settings), AbstractBlock.Settings.create().mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2071 */     PALE_OAK_TRAPDOOR = register("pale_oak_trapdoor", settings -> new TrapdoorBlock(BlockSetType.PALE_OAK, settings), AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2082 */     MANGROVE_TRAPDOOR = register("mangrove_trapdoor", settings -> new TrapdoorBlock(BlockSetType.MANGROVE, settings), AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2093 */     BAMBOO_TRAPDOOR = register("bamboo_trapdoor", settings -> new TrapdoorBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable()); } public static final Block STONE_BRICKS = register("stone_bricks", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), MOSSY_STONE_BRICKS = register("mossy_stone_bricks", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), CRACKED_STONE_BRICKS = register("cracked_stone_bricks", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), CHISELED_STONE_BRICKS = register("chiseled_stone_bricks", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), PACKED_MUD = register("packed_mud", AbstractBlock.Settings.copyShallow(DIRT).strength(1.0F, 3.0F).sounds(BlockSoundGroup.PACKED_MUD)), MUD_BRICKS = register("mud_bricks", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 3.0F).sounds(BlockSoundGroup.MUD_BRICKS));
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block INFESTED_STONE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block INFESTED_COBBLESTONE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block INFESTED_STONE_BRICKS;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block INFESTED_MOSSY_STONE_BRICKS;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block INFESTED_CRACKED_STONE_BRICKS;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block INFESTED_CHISELED_STONE_BRICKS;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 2128 */     INFESTED_STONE = register("infested_stone", settings -> new InfestedBlock(STONE, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE_GRAY));
/*      */ 
/*      */     
/* 2131 */     INFESTED_COBBLESTONE = register("infested_cobblestone", settings -> new InfestedBlock(COBBLESTONE, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE_GRAY));
/*      */ 
/*      */     
/* 2134 */     INFESTED_STONE_BRICKS = register("infested_stone_bricks", settings -> new InfestedBlock(STONE_BRICKS, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE_GRAY));
/*      */ 
/*      */ 
/*      */     
/* 2138 */     INFESTED_MOSSY_STONE_BRICKS = register("infested_mossy_stone_bricks", settings -> new InfestedBlock(MOSSY_STONE_BRICKS, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE_GRAY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2143 */     INFESTED_CRACKED_STONE_BRICKS = register("infested_cracked_stone_bricks", settings -> new InfestedBlock(CRACKED_STONE_BRICKS, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE_GRAY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2148 */     INFESTED_CHISELED_STONE_BRICKS = register("infested_chiseled_stone_bricks", settings -> new InfestedBlock(CHISELED_STONE_BRICKS, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE_GRAY)); } public static final Block BROWN_MUSHROOM_BLOCK = register("brown_mushroom_block", MushroomBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASS).strength(0.2F).sounds(BlockSoundGroup.WOOD).burnable()), RED_MUSHROOM_BLOCK = register("red_mushroom_block", MushroomBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASS).strength(0.2F).sounds(BlockSoundGroup.WOOD).burnable()), MUSHROOM_STEM = register("mushroom_stem", MushroomBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WHITE_GRAY).instrument(NoteBlockInstrument.BASS).strength(0.2F).sounds(BlockSoundGroup.WOOD).burnable()), IRON_BARS = register("iron_bars", PaneBlock::new, AbstractBlock.Settings.create().requiresTool().strength(5.0F, 6.0F).sounds(BlockSoundGroup.IRON).nonOpaque()), CHAIN = register("chain", ChainBlock::new, AbstractBlock.Settings.create().solid().requiresTool().strength(5.0F, 6.0F).sounds(BlockSoundGroup.CHAIN).nonOpaque()), GLASS_PANE = register("glass_pane", PaneBlock::new, AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque()), PUMPKIN = register(BlockKeys.PUMPKIN, PumpkinBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.DIDGERIDOO).strength(1.0F).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY)), MELON = register(BlockKeys.MELON, AbstractBlock.Settings.create().mapColor(MapColor.LIME).strength(1.0F).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ATTACHED_PUMPKIN_STEM;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ATTACHED_MELON_STEM;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block PUMPKIN_STEM;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block MELON_STEM;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 2190 */     ATTACHED_PUMPKIN_STEM = register(BlockKeys.ATTACHED_PUMPKIN_STEM, settings -> new AttachedStemBlock(BlockKeys.PUMPKIN_STEM, BlockKeys.PUMPKIN, ItemKeys.PUMPKIN_SEEDS, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2200 */     ATTACHED_MELON_STEM = register(BlockKeys.ATTACHED_MELON_STEM, settings -> new AttachedStemBlock(BlockKeys.MELON_STEM, BlockKeys.MELON, ItemKeys.MELON_SEEDS, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2210 */     PUMPKIN_STEM = register(BlockKeys.PUMPKIN_STEM, settings -> new StemBlock(BlockKeys.PUMPKIN, BlockKeys.ATTACHED_PUMPKIN_STEM, ItemKeys.PUMPKIN_SEEDS, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.STEM).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2221 */     MELON_STEM = register(BlockKeys.MELON_STEM, settings -> new StemBlock(BlockKeys.MELON, BlockKeys.ATTACHED_MELON_STEM, ItemKeys.MELON_SEEDS, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.STEM).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block VINE = register("vine", VineBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).replaceable().noCollision().ticksRandomly().strength(0.2F).sounds(BlockSoundGroup.VINE).burnable().pistonBehavior(PistonBehavior.DESTROY)), GLOW_LICHEN = register("glow_lichen", GlowLichenBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LICHEN_GREEN).replaceable().noCollision().strength(0.2F).sounds(BlockSoundGroup.GLOW_LICHEN).luminance(GlowLichenBlock.getLuminanceSupplier(7)).burnable().pistonBehavior(PistonBehavior.DESTROY)), RESIN_CLUMP = register("resin_clump", MultifaceBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).replaceable().noCollision().sounds(BlockSoundGroup.RESIN).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block OAK_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2269 */   public static final Block BRICK_STAIRS = registerOldStairsBlock("brick_stairs", BRICKS), STONE_BRICK_STAIRS = registerOldStairsBlock("stone_brick_stairs", STONE_BRICKS), MUD_BRICK_STAIRS = registerOldStairsBlock("mud_brick_stairs", MUD_BRICKS), MYCELIUM = register("mycelium", MyceliumBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).ticksRandomly().strength(0.6F).sounds(BlockSoundGroup.GRASS)), LILY_PAD = register("lily_pad", LilyPadBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).breakInstantly().sounds(BlockSoundGroup.LILY_PAD).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)), RESIN_BLOCK = register("resin_block", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).sounds(BlockSoundGroup.RESIN)), RESIN_BRICKS = register("resin_bricks", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().sounds(BlockSoundGroup.RESIN_BRICKS).strength(1.5F, 6.0F)), RESIN_BRICK_STAIRS = registerOldStairsBlock("resin_brick_stairs", RESIN_BRICKS); public static final Block RESIN_BRICK_SLAB; public static final Block RESIN_BRICK_WALL; static { OAK_FENCE_GATE = register("oak_fence_gate", settings -> new FenceGateBlock(WoodType.OAK, settings), AbstractBlock.Settings.create().mapColor(OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable()); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 2303 */     RESIN_BRICK_SLAB = register("resin_brick_slab", settings -> new SlabBlock(settings), AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().sounds(BlockSoundGroup.RESIN_BRICKS).strength(1.5F, 6.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2313 */     RESIN_BRICK_WALL = register("resin_brick_wall", settings -> new WallBlock(settings), AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().sounds(BlockSoundGroup.RESIN_BRICKS).strength(1.5F, 6.0F)); } public static final Block CHISELED_RESIN_BRICKS = register("chiseled_resin_bricks", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().sounds(BlockSoundGroup.RESIN_BRICKS).strength(1.5F, 6.0F)), NETHER_BRICKS = register("nether_bricks", AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.NETHER_BRICKS)), NETHER_BRICK_FENCE = register("nether_brick_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.NETHER_BRICKS)), NETHER_BRICK_STAIRS = registerOldStairsBlock("nether_brick_stairs", NETHER_BRICKS), NETHER_WART = register("nether_wart", NetherWartBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.RED).noCollision().ticksRandomly().sounds(BlockSoundGroup.NETHER_WART).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2363 */   public static final Block ENCHANTING_TABLE = register("enchanting_table", EnchantingTableBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().luminance(state -> 7).strength(5.0F, 1200.0F));
/*      */ 
/*      */   
/* 2366 */   public static final Block BREWING_STAND = register("brewing_stand", BrewingStandBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).strength(0.5F).luminance(state -> 1).nonOpaque()), CAULDRON = register("cauldron", CauldronBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).requiresTool().strength(2.0F).nonOpaque());
/*      */ 
/*      */   
/*      */   public static final Block WATER_CAULDRON;
/*      */ 
/*      */   
/*      */   static {
/* 2373 */     WATER_CAULDRON = register("water_cauldron", settings -> new LeveledCauldronBlock(Biome.Precipitation.RAIN, CauldronBehavior.WATER_CAULDRON_BEHAVIOR, settings), AbstractBlock.Settings.copyShallow(CAULDRON));
/*      */   }
/*      */ 
/*      */   
/* 2377 */   public static final Block LAVA_CAULDRON = register("lava_cauldron", LavaCauldronBlock::new, AbstractBlock.Settings.copyShallow(CAULDRON).luminance(state -> 15));
/*      */   public static final Block POWDER_SNOW_CAULDRON;
/*      */   
/*      */   static {
/* 2381 */     POWDER_SNOW_CAULDRON = register("powder_snow_cauldron", settings -> new LeveledCauldronBlock(Biome.Precipitation.SNOW, CauldronBehavior.POWDER_SNOW_CAULDRON_BEHAVIOR, settings), AbstractBlock.Settings.copyShallow(CAULDRON));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2390 */   public static final Block END_PORTAL = register("end_portal", EndPortalBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).noCollision().luminance(state -> 15).strength(-1.0F, 3600000.0F).dropsNothing().pistonBehavior(PistonBehavior.BLOCK));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2402 */   public static final Block END_PORTAL_FRAME = register("end_portal_frame", EndPortalFrameBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GREEN).instrument(NoteBlockInstrument.BASEDRUM).sounds(BlockSoundGroup.GLASS).luminance(state -> 1).strength(-1.0F, 3600000.0F).dropsNothing()), END_STONE = register("end_stone", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 9.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2412 */   public static final Block DRAGON_EGG = register("dragon_egg", DragonEggBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).strength(3.0F, 9.0F).luminance(state -> 1).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)), REDSTONE_LAMP = register("redstone_lamp", RedstoneLampBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).luminance(createLightLevelFromLitBlockState(15)).strength(0.3F).sounds(BlockSoundGroup.GLASS).allowsSpawning(Blocks::always)), COCOA = register("cocoa", CocoaBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).ticksRandomly().strength(0.2F, 3.0F).sounds(BlockSoundGroup.WOOD).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)), SANDSTONE_STAIRS = registerOldStairsBlock("sandstone_stairs", SANDSTONE);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block EMERALD_ORE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block DEEPSLATE_EMERALD_ORE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 2438 */     EMERALD_ORE = register("emerald_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(3, 7), settings), AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2443 */     DEEPSLATE_EMERALD_ORE = register("deepslate_emerald_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(3, 7), settings), AbstractBlock.Settings.copyShallow(EMERALD_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2449 */   public static final Block ENDER_CHEST = register("ender_chest", EnderChestBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).strength(22.5F, 600.0F).luminance(state -> 7)), TRIPWIRE_HOOK = register("tripwire_hook", TripwireHookBlock::new, AbstractBlock.Settings.create().noCollision().sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */   
/*      */   public static final Block TRIPWIRE;
/*      */ 
/*      */   
/* 2455 */   public static final Block EMERALD_BLOCK = register("emerald_block", AbstractBlock.Settings.create().mapColor(MapColor.EMERALD_GREEN).instrument(NoteBlockInstrument.BIT).requiresTool().strength(5.0F, 6.0F).sounds(BlockSoundGroup.METAL)), SPRUCE_STAIRS = registerOldStairsBlock("spruce_stairs", SPRUCE_PLANKS), BIRCH_STAIRS = registerOldStairsBlock("birch_stairs", BIRCH_PLANKS), JUNGLE_STAIRS = registerOldStairsBlock("jungle_stairs", JUNGLE_PLANKS); public static final Block COMMAND_BLOCK; static { TRIPWIRE = register("tripwire", settings -> new TripwireBlock(TRIPWIRE_HOOK, settings), AbstractBlock.Settings.create().noCollision().pistonBehavior(PistonBehavior.DESTROY)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 2471 */     COMMAND_BLOCK = register("command_block", settings -> new CommandBlock(false, settings), AbstractBlock.Settings.create().mapColor(MapColor.BROWN).requiresTool().strength(-1.0F, 3600000.0F).dropsNothing());
/*      */   }
/*      */   public static final Block FLOWER_POT; public static final Block POTTED_TORCHFLOWER; public static final Block POTTED_OAK_SAPLING; public static final Block POTTED_SPRUCE_SAPLING; public static final Block POTTED_BIRCH_SAPLING; public static final Block POTTED_JUNGLE_SAPLING; public static final Block POTTED_ACACIA_SAPLING; public static final Block POTTED_CHERRY_SAPLING;
/*      */   public static final Block POTTED_DARK_OAK_SAPLING;
/*      */   public static final Block POTTED_PALE_OAK_SAPLING;
/*      */   public static final Block POTTED_MANGROVE_PROPAGULE;
/*      */   public static final Block POTTED_FERN;
/*      */   public static final Block POTTED_DANDELION;
/*      */   public static final Block POTTED_POPPY;
/*      */   public static final Block POTTED_BLUE_ORCHID;
/* 2481 */   public static final Block BEACON = register("beacon", BeaconBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.HAT).strength(3.0F).luminance(state -> 15).nonOpaque().solidBlock(Blocks::never)), COBBLESTONE_WALL = register("cobblestone_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(COBBLESTONE).solid()), MOSSY_COBBLESTONE_WALL = register("mossy_cobblestone_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(COBBLESTONE).solid()); public static final Block POTTED_ALLIUM; public static final Block POTTED_AZURE_BLUET; public static final Block POTTED_RED_TULIP; public static final Block POTTED_ORANGE_TULIP; public static final Block POTTED_WHITE_TULIP; public static final Block POTTED_PINK_TULIP; public static final Block POTTED_OXEYE_DAISY; public static final Block POTTED_CORNFLOWER; public static final Block POTTED_LILY_OF_THE_VALLEY; public static final Block POTTED_WITHER_ROSE; public static final Block POTTED_RED_MUSHROOM;
/*      */   public static final Block POTTED_BROWN_MUSHROOM;
/*      */   public static final Block POTTED_DEAD_BUSH;
/*      */   public static final Block POTTED_CACTUS;
/*      */   
/*      */   static {
/* 2487 */     FLOWER_POT = register("flower_pot", settings -> new FlowerPotBlock(AIR, settings), createFlowerPotSettings());
/* 2488 */     POTTED_TORCHFLOWER = register("potted_torchflower", settings -> new FlowerPotBlock(TORCHFLOWER, settings), createFlowerPotSettings());
/* 2489 */     POTTED_OAK_SAPLING = register("potted_oak_sapling", settings -> new FlowerPotBlock(OAK_SAPLING, settings), createFlowerPotSettings());
/*      */     
/* 2491 */     POTTED_SPRUCE_SAPLING = register("potted_spruce_sapling", settings -> new FlowerPotBlock(SPRUCE_SAPLING, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2494 */     POTTED_BIRCH_SAPLING = register("potted_birch_sapling", settings -> new FlowerPotBlock(BIRCH_SAPLING, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2497 */     POTTED_JUNGLE_SAPLING = register("potted_jungle_sapling", settings -> new FlowerPotBlock(JUNGLE_SAPLING, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2500 */     POTTED_ACACIA_SAPLING = register("potted_acacia_sapling", settings -> new FlowerPotBlock(ACACIA_SAPLING, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2503 */     POTTED_CHERRY_SAPLING = register("potted_cherry_sapling", settings -> new FlowerPotBlock(CHERRY_SAPLING, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2506 */     POTTED_DARK_OAK_SAPLING = register("potted_dark_oak_sapling", settings -> new FlowerPotBlock(DARK_OAK_SAPLING, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2509 */     POTTED_PALE_OAK_SAPLING = register("potted_pale_oak_sapling", settings -> new FlowerPotBlock(PALE_OAK_SAPLING, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2512 */     POTTED_MANGROVE_PROPAGULE = register("potted_mangrove_propagule", settings -> new FlowerPotBlock(MANGROVE_PROPAGULE, settings), createFlowerPotSettings());
/*      */     
/* 2514 */     POTTED_FERN = register("potted_fern", settings -> new FlowerPotBlock(FERN, settings), createFlowerPotSettings());
/* 2515 */     POTTED_DANDELION = register("potted_dandelion", settings -> new FlowerPotBlock(DANDELION, settings), createFlowerPotSettings());
/* 2516 */     POTTED_POPPY = register("potted_poppy", settings -> new FlowerPotBlock(POPPY, settings), createFlowerPotSettings());
/* 2517 */     POTTED_BLUE_ORCHID = register("potted_blue_orchid", settings -> new FlowerPotBlock(BLUE_ORCHID, settings), createFlowerPotSettings());
/* 2518 */     POTTED_ALLIUM = register("potted_allium", settings -> new FlowerPotBlock(ALLIUM, settings), createFlowerPotSettings());
/* 2519 */     POTTED_AZURE_BLUET = register("potted_azure_bluet", settings -> new FlowerPotBlock(AZURE_BLUET, settings), createFlowerPotSettings());
/* 2520 */     POTTED_RED_TULIP = register("potted_red_tulip", settings -> new FlowerPotBlock(RED_TULIP, settings), createFlowerPotSettings());
/*      */     
/* 2522 */     POTTED_ORANGE_TULIP = register("potted_orange_tulip", settings -> new FlowerPotBlock(ORANGE_TULIP, settings), createFlowerPotSettings());
/*      */     
/* 2524 */     POTTED_WHITE_TULIP = register("potted_white_tulip", settings -> new FlowerPotBlock(WHITE_TULIP, settings), createFlowerPotSettings());
/* 2525 */     POTTED_PINK_TULIP = register("potted_pink_tulip", settings -> new FlowerPotBlock(PINK_TULIP, settings), createFlowerPotSettings());
/* 2526 */     POTTED_OXEYE_DAISY = register("potted_oxeye_daisy", settings -> new FlowerPotBlock(OXEYE_DAISY, settings), createFlowerPotSettings());
/* 2527 */     POTTED_CORNFLOWER = register("potted_cornflower", settings -> new FlowerPotBlock(CORNFLOWER, settings), createFlowerPotSettings());
/*      */     
/* 2529 */     POTTED_LILY_OF_THE_VALLEY = register("potted_lily_of_the_valley", settings -> new FlowerPotBlock(LILY_OF_THE_VALLEY, settings), createFlowerPotSettings());
/*      */     
/* 2531 */     POTTED_WITHER_ROSE = register("potted_wither_rose", settings -> new FlowerPotBlock(WITHER_ROSE, settings), createFlowerPotSettings());
/*      */     
/* 2533 */     POTTED_RED_MUSHROOM = register("potted_red_mushroom", settings -> new FlowerPotBlock(RED_MUSHROOM, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 2536 */     POTTED_BROWN_MUSHROOM = register("potted_brown_mushroom", settings -> new FlowerPotBlock(BROWN_MUSHROOM, settings), createFlowerPotSettings());
/*      */     
/* 2538 */     POTTED_DEAD_BUSH = register("potted_dead_bush", settings -> new FlowerPotBlock(DEAD_BUSH, settings), createFlowerPotSettings());
/* 2539 */     POTTED_CACTUS = register("potted_cactus", settings -> new FlowerPotBlock(CACTUS, settings), createFlowerPotSettings()); } public static final Block CARROTS = register("carrots", CarrotsBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)), POTATOES = register("potatoes", PotatoesBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY));
/*      */   
/*      */   public static final Block OAK_BUTTON;
/*      */   
/*      */   public static final Block SPRUCE_BUTTON;
/*      */   
/*      */   public static final Block BIRCH_BUTTON;
/*      */   
/*      */   public static final Block JUNGLE_BUTTON;
/*      */   
/*      */   public static final Block ACACIA_BUTTON;
/*      */   
/*      */   public static final Block CHERRY_BUTTON;
/*      */   
/*      */   public static final Block DARK_OAK_BUTTON;
/*      */   public static final Block PALE_OAK_BUTTON;
/*      */   public static final Block MANGROVE_BUTTON;
/*      */   public static final Block BAMBOO_BUTTON;
/*      */   public static final Block SKELETON_SKULL;
/*      */   public static final Block SKELETON_WALL_SKULL;
/*      */   
/*      */   static
/*      */   {
/* 2562 */     OAK_BUTTON = register("oak_button", settings -> new ButtonBlock(BlockSetType.OAK, 30, settings), createButtonSettings());
/* 2563 */     SPRUCE_BUTTON = register("spruce_button", settings -> new ButtonBlock(BlockSetType.SPRUCE, 30, settings), createButtonSettings());
/* 2564 */     BIRCH_BUTTON = register("birch_button", settings -> new ButtonBlock(BlockSetType.BIRCH, 30, settings), createButtonSettings());
/* 2565 */     JUNGLE_BUTTON = register("jungle_button", settings -> new ButtonBlock(BlockSetType.JUNGLE, 30, settings), createButtonSettings());
/* 2566 */     ACACIA_BUTTON = register("acacia_button", settings -> new ButtonBlock(BlockSetType.ACACIA, 30, settings), createButtonSettings());
/* 2567 */     CHERRY_BUTTON = register("cherry_button", settings -> new ButtonBlock(BlockSetType.CHERRY, 30, settings), createButtonSettings());
/*      */     
/* 2569 */     DARK_OAK_BUTTON = register("dark_oak_button", settings -> new ButtonBlock(BlockSetType.DARK_OAK, 30, settings), createButtonSettings());
/*      */ 
/*      */     
/* 2572 */     PALE_OAK_BUTTON = register("pale_oak_button", settings -> new ButtonBlock(BlockSetType.PALE_OAK, 30, settings), createButtonSettings());
/*      */ 
/*      */     
/* 2575 */     MANGROVE_BUTTON = register("mangrove_button", settings -> new ButtonBlock(BlockSetType.MANGROVE, 30, settings), createButtonSettings());
/*      */     
/* 2577 */     BAMBOO_BUTTON = register("bamboo_button", settings -> new ButtonBlock(BlockSetType.BAMBOO, 30, settings), createButtonSettings());
/*      */ 
/*      */     
/* 2580 */     SKELETON_SKULL = register("skeleton_skull", settings -> new SkullBlock(SkullBlock.Type.SKELETON, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.SKELETON).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2585 */     SKELETON_WALL_SKULL = register("skeleton_wall_skull", settings -> new WallSkullBlock(SkullBlock.Type.SKELETON, settings), copyLootTable(SKELETON_SKULL, true).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block WITHER_SKELETON_SKULL = register("wither_skeleton_skull", WitherSkullBlock::new, AbstractBlock.Settings.create().instrument(NoteBlockInstrument.WITHER_SKELETON).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY)), WITHER_SKELETON_WALL_SKULL = register("wither_skeleton_wall_skull", WallWitherSkullBlock::new, copyLootTable(WITHER_SKELETON_SKULL, true).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ZOMBIE_HEAD;
/*      */ 
/*      */   
/*      */   public static final Block ZOMBIE_WALL_HEAD;
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 2598 */     ZOMBIE_HEAD = register("zombie_head", settings -> new SkullBlock(SkullBlock.Type.ZOMBIE, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.ZOMBIE).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2603 */     ZOMBIE_WALL_HEAD = register("zombie_wall_head", settings -> new WallSkullBlock(SkullBlock.Type.ZOMBIE, settings), copyLootTable(ZOMBIE_HEAD, true).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block PLAYER_HEAD = register("player_head", PlayerSkullBlock::new, AbstractBlock.Settings.create().instrument(NoteBlockInstrument.CUSTOM_HEAD).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY)), PLAYER_WALL_HEAD = register("player_wall_head", WallPlayerSkullBlock::new, copyLootTable(PLAYER_HEAD, true).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */   
/*      */   public static final Block CREEPER_HEAD;
/*      */   
/*      */   public static final Block CREEPER_WALL_HEAD;
/*      */   
/*      */   public static final Block DRAGON_HEAD;
/*      */   
/*      */   public static final Block DRAGON_WALL_HEAD;
/*      */   public static final Block PIGLIN_HEAD;
/*      */   
/*      */   static
/*      */   {
/* 2616 */     CREEPER_HEAD = register("creeper_head", settings -> new SkullBlock(SkullBlock.Type.CREEPER, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.CREEPER).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2621 */     CREEPER_WALL_HEAD = register("creeper_wall_head", settings -> new WallSkullBlock(SkullBlock.Type.CREEPER, settings), copyLootTable(CREEPER_HEAD, true).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2626 */     DRAGON_HEAD = register("dragon_head", settings -> new SkullBlock(SkullBlock.Type.DRAGON, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.DRAGON).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2631 */     DRAGON_WALL_HEAD = register("dragon_wall_head", settings -> new WallSkullBlock(SkullBlock.Type.DRAGON, settings), copyLootTable(DRAGON_HEAD, true).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2636 */     PIGLIN_HEAD = register("piglin_head", settings -> new SkullBlock(SkullBlock.Type.PIGLIN, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.PIGLIN).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block PIGLIN_WALL_HEAD = register("piglin_wall_head", WallPiglinHeadBlock::new, copyLootTable(PIGLIN_HEAD, true).strength(1.0F).pistonBehavior(PistonBehavior.DESTROY)), ANVIL = register("anvil", AnvilBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).requiresTool().strength(5.0F, 1200.0F).sounds(BlockSoundGroup.ANVIL).pistonBehavior(PistonBehavior.BLOCK)), CHIPPED_ANVIL = register("chipped_anvil", AnvilBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).requiresTool().strength(5.0F, 1200.0F).sounds(BlockSoundGroup.ANVIL).pistonBehavior(PistonBehavior.BLOCK)), DAMAGED_ANVIL = register("damaged_anvil", AnvilBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).requiresTool().strength(5.0F, 1200.0F).sounds(BlockSoundGroup.ANVIL).pistonBehavior(PistonBehavior.BLOCK)), TRAPPED_CHEST = register("trapped_chest", TrappedChestBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block LIGHT_WEIGHTED_PRESSURE_PLATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block HEAVY_WEIGHTED_PRESSURE_PLATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 2679 */     LIGHT_WEIGHTED_PRESSURE_PLATE = register("light_weighted_pressure_plate", settings -> new WeightedPressurePlateBlock(15, BlockSetType.GOLD, settings), AbstractBlock.Settings.create().mapColor(MapColor.GOLD).solid().noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2684 */     HEAVY_WEIGHTED_PRESSURE_PLATE = register("heavy_weighted_pressure_plate", settings -> new WeightedPressurePlateBlock(150, BlockSetType.IRON, settings), AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).solid().noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block COMPARATOR = register("comparator", ComparatorBlock::new, AbstractBlock.Settings.create().breakInstantly().sounds(BlockSoundGroup.STONE).pistonBehavior(PistonBehavior.DESTROY)), DAYLIGHT_DETECTOR = register("daylight_detector", DaylightDetectorBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(0.2F).sounds(BlockSoundGroup.WOOD).burnable()), REDSTONE_BLOCK = register("redstone_block", RedstoneBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BRIGHT_RED).requiresTool().strength(5.0F, 6.0F).sounds(BlockSoundGroup.METAL).solidBlock(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block NETHER_QUARTZ_ORE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2702 */   public static final Block HOPPER = register("hopper", HopperBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).requiresTool().strength(3.0F, 4.8F).sounds(BlockSoundGroup.METAL).nonOpaque()), QUARTZ_BLOCK = register("quartz_block", AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), CHISELED_QUARTZ_BLOCK = register("chiseled_quartz_block", AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), QUARTZ_PILLAR = register("quartz_pillar", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), QUARTZ_STAIRS = registerOldStairsBlock("quartz_stairs", QUARTZ_BLOCK), ACTIVATOR_RAIL = register("activator_rail", PoweredRailBlock::new, AbstractBlock.Settings.create().noCollision().strength(0.7F).sounds(BlockSoundGroup.METAL)), DROPPER = register("dropper", DropperBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.5F)), WHITE_TERRACOTTA = register("white_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), ORANGE_TERRACOTTA = register("orange_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), MAGENTA_TERRACOTTA = register("magenta_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), LIGHT_BLUE_TERRACOTTA = register("light_blue_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), YELLOW_TERRACOTTA = register("yellow_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), LIME_TERRACOTTA = register("lime_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIME).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), PINK_TERRACOTTA = register("pink_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), GRAY_TERRACOTTA = register("gray_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), LIGHT_GRAY_TERRACOTTA = register("light_gray_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), CYAN_TERRACOTTA = register("cyan_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), PURPLE_TERRACOTTA = register("purple_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), BLUE_TERRACOTTA = register("blue_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), BROWN_TERRACOTTA = register("brown_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), GREEN_TERRACOTTA = register("green_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), RED_TERRACOTTA = register("red_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), BLACK_TERRACOTTA = register("black_terracotta", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)); public static final Block WHITE_STAINED_GLASS_PANE; public static final Block ORANGE_STAINED_GLASS_PANE; public static final Block MAGENTA_STAINED_GLASS_PANE; public static final Block LIGHT_BLUE_STAINED_GLASS_PANE; public static final Block YELLOW_STAINED_GLASS_PANE; public static final Block LIME_STAINED_GLASS_PANE; public static final Block PINK_STAINED_GLASS_PANE; public static final Block GRAY_STAINED_GLASS_PANE; public static final Block LIGHT_GRAY_STAINED_GLASS_PANE; public static final Block CYAN_STAINED_GLASS_PANE; public static final Block PURPLE_STAINED_GLASS_PANE; public static final Block BLUE_STAINED_GLASS_PANE; public static final Block BROWN_STAINED_GLASS_PANE; public static final Block GREEN_STAINED_GLASS_PANE; public static final Block RED_STAINED_GLASS_PANE; public static final Block BLACK_STAINED_GLASS_PANE; static { NETHER_QUARTZ_ORE = register("nether_quartz_ore", settings -> new ExperienceDroppingBlock((IntProvider)UniformIntProvider.create(2, 5), settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 3.0F).sounds(BlockSoundGroup.NETHER_ORE)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 2801 */     WHITE_STAINED_GLASS_PANE = register("white_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.WHITE, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2806 */     ORANGE_STAINED_GLASS_PANE = register("orange_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.ORANGE, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2811 */     MAGENTA_STAINED_GLASS_PANE = register("magenta_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.MAGENTA, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2816 */     LIGHT_BLUE_STAINED_GLASS_PANE = register("light_blue_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.LIGHT_BLUE, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2821 */     YELLOW_STAINED_GLASS_PANE = register("yellow_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.YELLOW, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2826 */     LIME_STAINED_GLASS_PANE = register("lime_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.LIME, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2831 */     PINK_STAINED_GLASS_PANE = register("pink_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.PINK, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2836 */     GRAY_STAINED_GLASS_PANE = register("gray_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.GRAY, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2841 */     LIGHT_GRAY_STAINED_GLASS_PANE = register("light_gray_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.LIGHT_GRAY, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2846 */     CYAN_STAINED_GLASS_PANE = register("cyan_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.CYAN, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2851 */     PURPLE_STAINED_GLASS_PANE = register("purple_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.PURPLE, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2856 */     BLUE_STAINED_GLASS_PANE = register("blue_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.BLUE, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2861 */     BROWN_STAINED_GLASS_PANE = register("brown_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.BROWN, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2866 */     GREEN_STAINED_GLASS_PANE = register("green_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.GREEN, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2871 */     RED_STAINED_GLASS_PANE = register("red_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.RED, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2876 */     BLACK_STAINED_GLASS_PANE = register("black_stained_glass_pane", settings -> new StainedGlassPaneBlock(DyeColor.BLACK, settings), AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque()); } public static final Block ACACIA_STAIRS = registerOldStairsBlock("acacia_stairs", ACACIA_PLANKS), CHERRY_STAIRS = registerOldStairsBlock("cherry_stairs", CHERRY_PLANKS), DARK_OAK_STAIRS = registerOldStairsBlock("dark_oak_stairs", DARK_OAK_PLANKS), PALE_OAK_STAIRS = registerOldStairsBlock("pale_oak_stairs", PALE_OAK_PLANKS), MANGROVE_STAIRS = registerOldStairsBlock("mangrove_stairs", MANGROVE_PLANKS), BAMBOO_STAIRS = registerOldStairsBlock("bamboo_stairs", BAMBOO_PLANKS), BAMBOO_MOSAIC_STAIRS = registerOldStairsBlock("bamboo_mosaic_stairs", BAMBOO_MOSAIC), SLIME_BLOCK = register("slime_block", SlimeBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_GREEN).slipperiness(0.8F).sounds(BlockSoundGroup.SLIME).nonOpaque()), BARRIER = register("barrier", BarrierBlock::new, AbstractBlock.Settings.create().strength(-1.0F, 3600000.8F).mapColor(createMapColorFromWaterloggedBlockState(MapColor.CLEAR)).dropsNothing().nonOpaque().allowsSpawning(Blocks::never).noBlockBreakParticles().pistonBehavior(PistonBehavior.BLOCK)), LIGHT = register("light", LightBlock::new, AbstractBlock.Settings.create().replaceable().strength(-1.0F, 3600000.8F).mapColor(createMapColorFromWaterloggedBlockState(MapColor.CLEAR)).dropsNothing().nonOpaque().luminance(LightBlock.STATE_TO_LUMINANCE));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block IRON_TRAPDOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2914 */   public static final Block PRISMARINE = register("prismarine", AbstractBlock.Settings.create().mapColor(MapColor.CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), PRISMARINE_BRICKS = register("prismarine_bricks", AbstractBlock.Settings.create().mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), DARK_PRISMARINE = register("dark_prismarine", AbstractBlock.Settings.create().mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), PRISMARINE_STAIRS = registerOldStairsBlock("prismarine_stairs", PRISMARINE), PRISMARINE_BRICK_STAIRS = registerOldStairsBlock("prismarine_brick_stairs", PRISMARINE_BRICKS), DARK_PRISMARINE_STAIRS = registerOldStairsBlock("dark_prismarine_stairs", DARK_PRISMARINE), PRISMARINE_SLAB = register("prismarine_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), PRISMARINE_BRICK_SLAB = register("prismarine_brick_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), DARK_PRISMARINE_SLAB = register("dark_prismarine_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIAMOND_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)); static { IRON_TRAPDOOR = register("iron_trapdoor", settings -> new TrapdoorBlock(BlockSetType.IRON, settings), AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).requiresTool().strength(5.0F).nonOpaque().allowsSpawning(Blocks::never)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 2953 */   public static final Block SEA_LANTERN = register("sea_lantern", AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).luminance(state -> 15).solidBlock(Blocks::never)), HAY_BLOCK = register("hay_block", HayBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BANJO).strength(0.5F).sounds(BlockSoundGroup.GRASS)); public static final Block WHITE_CARPET; public static final Block ORANGE_CARPET; public static final Block MAGENTA_CARPET; public static final Block LIGHT_BLUE_CARPET; public static final Block YELLOW_CARPET; public static final Block LIME_CARPET; public static final Block PINK_CARPET; public static final Block GRAY_CARPET;
/*      */   public static final Block LIGHT_GRAY_CARPET;
/*      */   public static final Block CYAN_CARPET;
/*      */   public static final Block PURPLE_CARPET;
/*      */   public static final Block BLUE_CARPET;
/*      */   public static final Block BROWN_CARPET;
/*      */   public static final Block GREEN_CARPET;
/*      */   public static final Block RED_CARPET;
/*      */   public static final Block BLACK_CARPET;
/*      */   
/* 2963 */   static { WHITE_CARPET = register("white_carpet", settings -> new DyedCarpetBlock(DyeColor.WHITE, settings), AbstractBlock.Settings.create().mapColor(MapColor.WHITE).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2968 */     ORANGE_CARPET = register("orange_carpet", settings -> new DyedCarpetBlock(DyeColor.ORANGE, settings), AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2973 */     MAGENTA_CARPET = register("magenta_carpet", settings -> new DyedCarpetBlock(DyeColor.MAGENTA, settings), AbstractBlock.Settings.create().mapColor(MapColor.MAGENTA).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2978 */     LIGHT_BLUE_CARPET = register("light_blue_carpet", settings -> new DyedCarpetBlock(DyeColor.LIGHT_BLUE, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_BLUE).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2983 */     YELLOW_CARPET = register("yellow_carpet", settings -> new DyedCarpetBlock(DyeColor.YELLOW, settings), AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2988 */     LIME_CARPET = register("lime_carpet", settings -> new DyedCarpetBlock(DyeColor.LIME, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIME).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2993 */     PINK_CARPET = register("pink_carpet", settings -> new DyedCarpetBlock(DyeColor.PINK, settings), AbstractBlock.Settings.create().mapColor(MapColor.PINK).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2998 */     GRAY_CARPET = register("gray_carpet", settings -> new DyedCarpetBlock(DyeColor.GRAY, settings), AbstractBlock.Settings.create().mapColor(MapColor.GRAY).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3003 */     LIGHT_GRAY_CARPET = register("light_gray_carpet", settings -> new DyedCarpetBlock(DyeColor.LIGHT_GRAY, settings), AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3008 */     CYAN_CARPET = register("cyan_carpet", settings -> new DyedCarpetBlock(DyeColor.CYAN, settings), AbstractBlock.Settings.create().mapColor(MapColor.CYAN).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3013 */     PURPLE_CARPET = register("purple_carpet", settings -> new DyedCarpetBlock(DyeColor.PURPLE, settings), AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3018 */     BLUE_CARPET = register("blue_carpet", settings -> new DyedCarpetBlock(DyeColor.BLUE, settings), AbstractBlock.Settings.create().mapColor(MapColor.BLUE).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3023 */     BROWN_CARPET = register("brown_carpet", settings -> new DyedCarpetBlock(DyeColor.BROWN, settings), AbstractBlock.Settings.create().mapColor(MapColor.BROWN).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3028 */     GREEN_CARPET = register("green_carpet", settings -> new DyedCarpetBlock(DyeColor.GREEN, settings), AbstractBlock.Settings.create().mapColor(MapColor.GREEN).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3033 */     RED_CARPET = register("red_carpet", settings -> new DyedCarpetBlock(DyeColor.RED, settings), AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3038 */     BLACK_CARPET = register("black_carpet", settings -> new DyedCarpetBlock(DyeColor.BLACK, settings), AbstractBlock.Settings.create().mapColor(MapColor.BLACK).strength(0.1F).sounds(BlockSoundGroup.WOOL).burnable()); } public static final Block TERRACOTTA = register("terracotta", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.25F, 4.2F)), COAL_BLOCK = register("coal_block", AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(5.0F, 6.0F)), PACKED_ICE = register("packed_ice", AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).instrument(NoteBlockInstrument.CHIME).slipperiness(0.98F).strength(0.5F).sounds(BlockSoundGroup.GLASS)), SUNFLOWER = register("sunflower", TallFlowerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), LILAC = register("lilac", TallFlowerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), ROSE_BUSH = register("rose_bush", TallFlowerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), PEONY = register("peony", TallFlowerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), TALL_GRASS = register("tall_grass", TallPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), LARGE_FERN = register("large_fern", TallPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */   
/*      */   public static final Block WHITE_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block ORANGE_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block MAGENTA_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block LIGHT_BLUE_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block YELLOW_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block LIME_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block PINK_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block GRAY_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block LIGHT_GRAY_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block CYAN_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block PURPLE_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block BLUE_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block BROWN_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block GREEN_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block RED_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block BLACK_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block WHITE_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block ORANGE_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block MAGENTA_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block LIGHT_BLUE_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block YELLOW_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block LIME_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block PINK_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block GRAY_WALL_BANNER;
/*      */ 
/*      */   
/*      */   public static final Block LIGHT_GRAY_WALL_BANNER;
/*      */   
/*      */   public static final Block CYAN_WALL_BANNER;
/*      */   
/*      */   public static final Block PURPLE_WALL_BANNER;
/*      */   
/*      */   public static final Block BLUE_WALL_BANNER;
/*      */   
/*      */   public static final Block BROWN_WALL_BANNER;
/*      */   
/*      */   public static final Block GREEN_WALL_BANNER;
/*      */   
/*      */   public static final Block RED_WALL_BANNER;
/*      */   
/*      */   public static final Block BLACK_WALL_BANNER;
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 3132 */     WHITE_BANNER = register("white_banner", settings -> new BannerBlock(DyeColor.WHITE, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3144 */     ORANGE_BANNER = register("orange_banner", settings -> new BannerBlock(DyeColor.ORANGE, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3156 */     MAGENTA_BANNER = register("magenta_banner", settings -> new BannerBlock(DyeColor.MAGENTA, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3168 */     LIGHT_BLUE_BANNER = register("light_blue_banner", settings -> new BannerBlock(DyeColor.LIGHT_BLUE, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3180 */     YELLOW_BANNER = register("yellow_banner", settings -> new BannerBlock(DyeColor.YELLOW, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3192 */     LIME_BANNER = register("lime_banner", settings -> new BannerBlock(DyeColor.LIME, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3204 */     PINK_BANNER = register("pink_banner", settings -> new BannerBlock(DyeColor.PINK, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3216 */     GRAY_BANNER = register("gray_banner", settings -> new BannerBlock(DyeColor.GRAY, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3228 */     LIGHT_GRAY_BANNER = register("light_gray_banner", settings -> new BannerBlock(DyeColor.LIGHT_GRAY, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3240 */     CYAN_BANNER = register("cyan_banner", settings -> new BannerBlock(DyeColor.CYAN, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3252 */     PURPLE_BANNER = register("purple_banner", settings -> new BannerBlock(DyeColor.PURPLE, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3264 */     BLUE_BANNER = register("blue_banner", settings -> new BannerBlock(DyeColor.BLUE, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3276 */     BROWN_BANNER = register("brown_banner", settings -> new BannerBlock(DyeColor.BROWN, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3288 */     GREEN_BANNER = register("green_banner", settings -> new BannerBlock(DyeColor.GREEN, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3300 */     RED_BANNER = register("red_banner", settings -> new BannerBlock(DyeColor.RED, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3312 */     BLACK_BANNER = register("black_banner", settings -> new BannerBlock(DyeColor.BLACK, settings), AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3324 */     WHITE_WALL_BANNER = register("white_wall_banner", settings -> new WallBannerBlock(DyeColor.WHITE, settings), copyLootTable(WHITE_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3336 */     ORANGE_WALL_BANNER = register("orange_wall_banner", settings -> new WallBannerBlock(DyeColor.ORANGE, settings), copyLootTable(ORANGE_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3348 */     MAGENTA_WALL_BANNER = register("magenta_wall_banner", settings -> new WallBannerBlock(DyeColor.MAGENTA, settings), copyLootTable(MAGENTA_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3360 */     LIGHT_BLUE_WALL_BANNER = register("light_blue_wall_banner", settings -> new WallBannerBlock(DyeColor.LIGHT_BLUE, settings), copyLootTable(LIGHT_BLUE_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3372 */     YELLOW_WALL_BANNER = register("yellow_wall_banner", settings -> new WallBannerBlock(DyeColor.YELLOW, settings), copyLootTable(YELLOW_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3384 */     LIME_WALL_BANNER = register("lime_wall_banner", settings -> new WallBannerBlock(DyeColor.LIME, settings), copyLootTable(LIME_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3396 */     PINK_WALL_BANNER = register("pink_wall_banner", settings -> new WallBannerBlock(DyeColor.PINK, settings), copyLootTable(PINK_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3408 */     GRAY_WALL_BANNER = register("gray_wall_banner", settings -> new WallBannerBlock(DyeColor.GRAY, settings), copyLootTable(GRAY_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3420 */     LIGHT_GRAY_WALL_BANNER = register("light_gray_wall_banner", settings -> new WallBannerBlock(DyeColor.LIGHT_GRAY, settings), copyLootTable(LIGHT_GRAY_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3432 */     CYAN_WALL_BANNER = register("cyan_wall_banner", settings -> new WallBannerBlock(DyeColor.CYAN, settings), copyLootTable(CYAN_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3444 */     PURPLE_WALL_BANNER = register("purple_wall_banner", settings -> new WallBannerBlock(DyeColor.PURPLE, settings), copyLootTable(PURPLE_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3456 */     BLUE_WALL_BANNER = register("blue_wall_banner", settings -> new WallBannerBlock(DyeColor.BLUE, settings), copyLootTable(BLUE_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3468 */     BROWN_WALL_BANNER = register("brown_wall_banner", settings -> new WallBannerBlock(DyeColor.BROWN, settings), copyLootTable(BROWN_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3480 */     GREEN_WALL_BANNER = register("green_wall_banner", settings -> new WallBannerBlock(DyeColor.GREEN, settings), copyLootTable(GREEN_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3492 */     RED_WALL_BANNER = register("red_wall_banner", settings -> new WallBannerBlock(DyeColor.RED, settings), copyLootTable(RED_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3504 */     BLACK_WALL_BANNER = register("black_wall_banner", settings -> new WallBannerBlock(DyeColor.BLACK, settings), copyLootTable(BLACK_BANNER, true).mapColor(MapColor.OAK_TAN).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).sounds(BlockSoundGroup.WOOD).burnable()); } public static final Block RED_SANDSTONE = register("red_sandstone", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), CHISELED_RED_SANDSTONE = register("chiseled_red_sandstone", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), CUT_RED_SANDSTONE = register("cut_red_sandstone", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.8F)), RED_SANDSTONE_STAIRS = registerOldStairsBlock("red_sandstone_stairs", RED_SANDSTONE), OAK_SLAB = register("oak_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), SPRUCE_SLAB = register("spruce_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), BIRCH_SLAB = register("birch_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), JUNGLE_SLAB = register("jungle_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), ACACIA_SLAB = register("acacia_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), CHERRY_SLAB = register("cherry_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable()), DARK_OAK_SLAB = register("dark_oak_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), PALE_OAK_SLAB = register("pale_oak_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), MANGROVE_SLAB = register("mangrove_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable()), BAMBOO_SLAB = register("bamboo_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable()), BAMBOO_MOSAIC_SLAB = register("bamboo_mosaic_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable()), STONE_SLAB = register("stone_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), SMOOTH_STONE_SLAB = register("smooth_stone_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), SANDSTONE_SLAB = register("sandstone_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), CUT_SANDSTONE_SLAB = register("cut_sandstone_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), PETRIFIED_OAK_SLAB = register("petrified_oak_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), COBBLESTONE_SLAB = register("cobblestone_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), BRICK_SLAB = register("brick_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), STONE_BRICK_SLAB = register("stone_brick_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), MUD_BRICK_SLAB = register("mud_brick_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 3.0F).sounds(BlockSoundGroup.MUD_BRICKS)), NETHER_BRICK_SLAB = register("nether_brick_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.NETHER_BRICKS)), QUARTZ_SLAB = register("quartz_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), RED_SANDSTONE_SLAB = register("red_sandstone_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), CUT_RED_SANDSTONE_SLAB = register("cut_red_sandstone_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), PURPUR_SLAB = register("purpur_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), SMOOTH_STONE = register("smooth_stone", AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), SMOOTH_SANDSTONE = register("smooth_sandstone", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), SMOOTH_QUARTZ = register("smooth_quartz", AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F)), SMOOTH_RED_SANDSTONE = register("smooth_red_sandstone", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SPRUCE_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BIRCH_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block JUNGLE_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ACACIA_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CHERRY_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block DARK_OAK_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block PALE_OAK_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block MANGROVE_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BAMBOO_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 3710 */     SPRUCE_FENCE_GATE = register("spruce_fence_gate", settings -> new FenceGateBlock(WoodType.SPRUCE, settings), AbstractBlock.Settings.create().mapColor(SPRUCE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3715 */     BIRCH_FENCE_GATE = register("birch_fence_gate", settings -> new FenceGateBlock(WoodType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BIRCH_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3720 */     JUNGLE_FENCE_GATE = register("jungle_fence_gate", settings -> new FenceGateBlock(WoodType.JUNGLE, settings), AbstractBlock.Settings.create().mapColor(JUNGLE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3725 */     ACACIA_FENCE_GATE = register("acacia_fence_gate", settings -> new FenceGateBlock(WoodType.ACACIA, settings), AbstractBlock.Settings.create().mapColor(ACACIA_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3730 */     CHERRY_FENCE_GATE = register("cherry_fence_gate", settings -> new FenceGateBlock(WoodType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(CHERRY_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3735 */     DARK_OAK_FENCE_GATE = register("dark_oak_fence_gate", settings -> new FenceGateBlock(WoodType.DARK_OAK, settings), AbstractBlock.Settings.create().mapColor(DARK_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3740 */     PALE_OAK_FENCE_GATE = register("pale_oak_fence_gate", settings -> new FenceGateBlock(WoodType.PALE_OAK, settings), AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3745 */     MANGROVE_FENCE_GATE = register("mangrove_fence_gate", settings -> new FenceGateBlock(WoodType.MANGROVE, settings), AbstractBlock.Settings.create().mapColor(MANGROVE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3750 */     BAMBOO_FENCE_GATE = register("bamboo_fence_gate", settings -> new FenceGateBlock(WoodType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(BAMBOO_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable()); } public static final Block SPRUCE_FENCE = register("spruce_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(SPRUCE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD)), BIRCH_FENCE = register("birch_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(BIRCH_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD)), JUNGLE_FENCE = register("jungle_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(JUNGLE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD)), ACACIA_FENCE = register("acacia_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(ACACIA_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD)), CHERRY_FENCE = register("cherry_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(CHERRY_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.CHERRY_WOOD)), DARK_OAK_FENCE = register("dark_oak_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(DARK_OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD)), PALE_OAK_FENCE = register("pale_oak_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD)), MANGROVE_FENCE = register("mangrove_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(MANGROVE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD)), BAMBOO_FENCE = register("bamboo_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(BAMBOO_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SPRUCE_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BIRCH_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block JUNGLE_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ACACIA_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CHERRY_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block DARK_OAK_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block PALE_OAK_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block MANGROVE_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BAMBOO_DOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 3845 */     SPRUCE_DOOR = register("spruce_door", settings -> new DoorBlock(BlockSetType.SPRUCE, settings), AbstractBlock.Settings.create().mapColor(SPRUCE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3856 */     BIRCH_DOOR = register("birch_door", settings -> new DoorBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BIRCH_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3867 */     JUNGLE_DOOR = register("jungle_door", settings -> new DoorBlock(BlockSetType.JUNGLE, settings), AbstractBlock.Settings.create().mapColor(JUNGLE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3878 */     ACACIA_DOOR = register("acacia_door", settings -> new DoorBlock(BlockSetType.ACACIA, settings), AbstractBlock.Settings.create().mapColor(ACACIA_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3889 */     CHERRY_DOOR = register("cherry_door", settings -> new DoorBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(CHERRY_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3900 */     DARK_OAK_DOOR = register("dark_oak_door", settings -> new DoorBlock(BlockSetType.DARK_OAK, settings), AbstractBlock.Settings.create().mapColor(DARK_OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3911 */     PALE_OAK_DOOR = register("pale_oak_door", settings -> new DoorBlock(BlockSetType.PALE_OAK, settings), AbstractBlock.Settings.create().mapColor(PALE_OAK_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3922 */     MANGROVE_DOOR = register("mangrove_door", settings -> new DoorBlock(BlockSetType.MANGROVE, settings), AbstractBlock.Settings.create().mapColor(MANGROVE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3933 */     BAMBOO_DOOR = register("bamboo_door", settings -> new DoorBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(BAMBOO_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 3943 */   public static final Block END_ROD = register("end_rod", EndRodBlock::new, AbstractBlock.Settings.create().notSolid().breakInstantly().luminance(state -> 14).sounds(BlockSoundGroup.WOOD).nonOpaque()), CHORUS_PLANT = register("chorus_plant", ChorusPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).notSolid().strength(0.4F).sounds(BlockSoundGroup.WOOD).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CHORUS_FLOWER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 3958 */   public static final Block PURPUR_BLOCK = register("purpur_block", AbstractBlock.Settings.create().mapColor(MapColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), PURPUR_PILLAR = register("purpur_pillar", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), PURPUR_STAIRS = registerOldStairsBlock("purpur_stairs", PURPUR_BLOCK), END_STONE_BRICKS = register("end_stone_bricks", AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 9.0F)), TORCHFLOWER_CROP = register("torchflower_crop", TorchflowerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)), PITCHER_CROP = register("pitcher_crop", PitcherCropBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)), PITCHER_PLANT = register("pitcher_plant", TallPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.CROP).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), BEETROOTS = register("beetroots", BeetrootsBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.CROP).pistonBehavior(PistonBehavior.DESTROY)), DIRT_PATH = register("dirt_path", DirtPathBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).strength(0.65F).sounds(BlockSoundGroup.GRASS).blockVision(Blocks::always).suffocates(Blocks::always)); static { CHORUS_FLOWER = register("chorus_flower", settings -> new ChorusFlowerBlock(CHORUS_PLANT, settings), AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).notSolid().ticksRandomly().strength(0.4F).sounds(BlockSoundGroup.WOOD).nonOpaque().allowsSpawning(Blocks::never).pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 4044 */   public static final Block END_GATEWAY = register("end_gateway", EndGatewayBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).noCollision().luminance(state -> 15).strength(-1.0F, 3600000.0F).dropsNothing().pistonBehavior(PistonBehavior.BLOCK));
/*      */   public static final Block REPEATING_COMMAND_BLOCK;
/*      */   public static final Block CHAIN_COMMAND_BLOCK;
/*      */   public static final Block FROSTED_ICE;
/*      */   public static final Block MAGMA_BLOCK;
/*      */   
/*      */   static {
/* 4051 */     REPEATING_COMMAND_BLOCK = register("repeating_command_block", settings -> new CommandBlock(false, settings), AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).requiresTool().strength(-1.0F, 3600000.0F).dropsNothing());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4056 */     CHAIN_COMMAND_BLOCK = register("chain_command_block", settings -> new CommandBlock(true, settings), AbstractBlock.Settings.create().mapColor(MapColor.GREEN).requiresTool().strength(-1.0F, 3600000.0F).dropsNothing());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4068 */     FROSTED_ICE = register("frosted_ice", FrostedIceBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).slipperiness(0.98F).strength(0.5F).sounds(BlockSoundGroup.GLASS).nonOpaque().allowsSpawning((state, world, pos, entityType) -> (entityType == EntityType.POLAR_BEAR)).solidBlock(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4080 */     MAGMA_BLOCK = register("magma_block", MagmaBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().luminance(state -> 3).strength(0.5F).allowsSpawning((state, world, pos, entityType) -> entityType.isFireImmune()).postProcess(Blocks::always).emissiveLighting(Blocks::always)); } public static final Block NETHER_WART_BLOCK = register("nether_wart_block", AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(1.0F).sounds(BlockSoundGroup.WART_BLOCK)), RED_NETHER_BRICKS = register("red_nether_bricks", AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.NETHER_BRICKS)), BONE_BLOCK = register("bone_block", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(NoteBlockInstrument.XYLOPHONE).requiresTool().strength(2.0F).sounds(BlockSoundGroup.BONE)), STRUCTURE_VOID = register("structure_void", StructureVoidBlock::new, AbstractBlock.Settings.create().replaceable().noCollision().dropsNothing().noBlockBreakParticles().pistonBehavior(PistonBehavior.DESTROY)), OBSERVER = register("observer", ObserverBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).strength(3.0F).requiresTool().solidBlock(Blocks::never));
/*      */ 
/*      */   
/*      */   public static final Block SHULKER_BOX;
/*      */ 
/*      */   
/*      */   public static final Block WHITE_SHULKER_BOX;
/*      */   
/*      */   public static final Block ORANGE_SHULKER_BOX;
/*      */   
/*      */   public static final Block MAGENTA_SHULKER_BOX;
/*      */   
/*      */   public static final Block LIGHT_BLUE_SHULKER_BOX;
/*      */   
/*      */   public static final Block YELLOW_SHULKER_BOX;
/*      */   
/*      */   public static final Block LIME_SHULKER_BOX;
/*      */   
/*      */   public static final Block PINK_SHULKER_BOX;
/*      */   
/*      */   public static final Block GRAY_SHULKER_BOX;
/*      */   
/*      */   public static final Block LIGHT_GRAY_SHULKER_BOX;
/*      */   
/*      */   public static final Block CYAN_SHULKER_BOX;
/*      */   
/*      */   public static final Block PURPLE_SHULKER_BOX;
/*      */   
/*      */   public static final Block BLUE_SHULKER_BOX;
/*      */   
/*      */   public static final Block BROWN_SHULKER_BOX;
/*      */   
/*      */   public static final Block GREEN_SHULKER_BOX;
/*      */   
/*      */   public static final Block RED_SHULKER_BOX;
/*      */   
/*      */   public static final Block BLACK_SHULKER_BOX;
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 4121 */     SHULKER_BOX = register("shulker_box", settings -> new ShulkerBoxBlock(null, settings), createShulkerBoxSettings(MapColor.PURPLE));
/*      */     
/* 4123 */     WHITE_SHULKER_BOX = register("white_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.WHITE, settings), createShulkerBoxSettings(MapColor.WHITE));
/*      */ 
/*      */     
/* 4126 */     ORANGE_SHULKER_BOX = register("orange_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.ORANGE, settings), createShulkerBoxSettings(MapColor.ORANGE));
/*      */ 
/*      */     
/* 4129 */     MAGENTA_SHULKER_BOX = register("magenta_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.MAGENTA, settings), createShulkerBoxSettings(MapColor.MAGENTA));
/*      */ 
/*      */     
/* 4132 */     LIGHT_BLUE_SHULKER_BOX = register("light_blue_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.LIGHT_BLUE, settings), createShulkerBoxSettings(MapColor.LIGHT_BLUE));
/*      */ 
/*      */     
/* 4135 */     YELLOW_SHULKER_BOX = register("yellow_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.YELLOW, settings), createShulkerBoxSettings(MapColor.YELLOW));
/*      */ 
/*      */     
/* 4138 */     LIME_SHULKER_BOX = register("lime_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.LIME, settings), createShulkerBoxSettings(MapColor.LIME));
/*      */ 
/*      */     
/* 4141 */     PINK_SHULKER_BOX = register("pink_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.PINK, settings), createShulkerBoxSettings(MapColor.PINK));
/*      */ 
/*      */     
/* 4144 */     GRAY_SHULKER_BOX = register("gray_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.GRAY, settings), createShulkerBoxSettings(MapColor.GRAY));
/*      */ 
/*      */     
/* 4147 */     LIGHT_GRAY_SHULKER_BOX = register("light_gray_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.LIGHT_GRAY, settings), createShulkerBoxSettings(MapColor.LIGHT_GRAY));
/*      */ 
/*      */     
/* 4150 */     CYAN_SHULKER_BOX = register("cyan_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.CYAN, settings), createShulkerBoxSettings(MapColor.CYAN));
/*      */ 
/*      */     
/* 4153 */     PURPLE_SHULKER_BOX = register("purple_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.PURPLE, settings), createShulkerBoxSettings(MapColor.TERRACOTTA_PURPLE));
/*      */ 
/*      */     
/* 4156 */     BLUE_SHULKER_BOX = register("blue_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.BLUE, settings), createShulkerBoxSettings(MapColor.BLUE));
/*      */ 
/*      */     
/* 4159 */     BROWN_SHULKER_BOX = register("brown_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.BROWN, settings), createShulkerBoxSettings(MapColor.BROWN));
/*      */ 
/*      */     
/* 4162 */     GREEN_SHULKER_BOX = register("green_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.GREEN, settings), createShulkerBoxSettings(MapColor.GREEN));
/*      */ 
/*      */     
/* 4165 */     RED_SHULKER_BOX = register("red_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.RED, settings), createShulkerBoxSettings(MapColor.RED));
/*      */ 
/*      */     
/* 4168 */     BLACK_SHULKER_BOX = register("black_shulker_box", settings -> new ShulkerBoxBlock(DyeColor.BLACK, settings), createShulkerBoxSettings(MapColor.BLACK)); } public static final Block WHITE_GLAZED_TERRACOTTA = register("white_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), ORANGE_GLAZED_TERRACOTTA = register("orange_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), MAGENTA_GLAZED_TERRACOTTA = register("magenta_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), LIGHT_BLUE_GLAZED_TERRACOTTA = register("light_blue_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), YELLOW_GLAZED_TERRACOTTA = register("yellow_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), LIME_GLAZED_TERRACOTTA = register("lime_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.LIME).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), PINK_GLAZED_TERRACOTTA = register("pink_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), GRAY_GLAZED_TERRACOTTA = register("gray_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), LIGHT_GRAY_GLAZED_TERRACOTTA = register("light_gray_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), CYAN_GLAZED_TERRACOTTA = register("cyan_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), PURPLE_GLAZED_TERRACOTTA = register("purple_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), BLUE_GLAZED_TERRACOTTA = register("blue_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), BROWN_GLAZED_TERRACOTTA = register("brown_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), GREEN_GLAZED_TERRACOTTA = register("green_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), RED_GLAZED_TERRACOTTA = register("red_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), BLACK_GLAZED_TERRACOTTA = register("black_glazed_terracotta", GlazedTerracottaBlock::new, AbstractBlock.Settings.create().mapColor(DyeColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.4F).pistonBehavior(PistonBehavior.PUSH_ONLY)), WHITE_CONCRETE = register("white_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), ORANGE_CONCRETE = register("orange_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), MAGENTA_CONCRETE = register("magenta_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), LIGHT_BLUE_CONCRETE = register("light_blue_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), YELLOW_CONCRETE = register("yellow_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), LIME_CONCRETE = register("lime_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.LIME).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), PINK_CONCRETE = register("pink_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), GRAY_CONCRETE = register("gray_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), LIGHT_GRAY_CONCRETE = register("light_gray_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), CYAN_CONCRETE = register("cyan_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), PURPLE_CONCRETE = register("purple_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), BLUE_CONCRETE = register("blue_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), BROWN_CONCRETE = register("brown_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), GREEN_CONCRETE = register("green_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), RED_CONCRETE = register("red_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F)), BLACK_CONCRETE = register("black_concrete", AbstractBlock.Settings.create().mapColor(DyeColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.8F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block WHITE_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block ORANGE_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block MAGENTA_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block LIGHT_BLUE_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block YELLOW_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block LIME_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block PINK_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block GRAY_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block LIGHT_GRAY_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CYAN_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block PURPLE_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BLUE_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BROWN_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block GREEN_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block RED_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BLACK_CONCRETE_POWDER;
/*      */ 
/*      */ 
/*      */ 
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
/* 4380 */     WHITE_CONCRETE_POWDER = register("white_concrete_powder", settings -> new ConcretePowderBlock(WHITE_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.WHITE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4385 */     ORANGE_CONCRETE_POWDER = register("orange_concrete_powder", settings -> new ConcretePowderBlock(ORANGE_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.ORANGE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4390 */     MAGENTA_CONCRETE_POWDER = register("magenta_concrete_powder", settings -> new ConcretePowderBlock(MAGENTA_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.MAGENTA).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4395 */     LIGHT_BLUE_CONCRETE_POWDER = register("light_blue_concrete_powder", settings -> new ConcretePowderBlock(LIGHT_BLUE_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_BLUE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4400 */     YELLOW_CONCRETE_POWDER = register("yellow_concrete_powder", settings -> new ConcretePowderBlock(YELLOW_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.YELLOW).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4405 */     LIME_CONCRETE_POWDER = register("lime_concrete_powder", settings -> new ConcretePowderBlock(LIME_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.LIME).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4410 */     PINK_CONCRETE_POWDER = register("pink_concrete_powder", settings -> new ConcretePowderBlock(PINK_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.PINK).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4415 */     GRAY_CONCRETE_POWDER = register("gray_concrete_powder", settings -> new ConcretePowderBlock(GRAY_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.GRAY).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4420 */     LIGHT_GRAY_CONCRETE_POWDER = register("light_gray_concrete_powder", settings -> new ConcretePowderBlock(LIGHT_GRAY_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_GRAY).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4425 */     CYAN_CONCRETE_POWDER = register("cyan_concrete_powder", settings -> new ConcretePowderBlock(CYAN_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.CYAN).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4430 */     PURPLE_CONCRETE_POWDER = register("purple_concrete_powder", settings -> new ConcretePowderBlock(PURPLE_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.PURPLE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4435 */     BLUE_CONCRETE_POWDER = register("blue_concrete_powder", settings -> new ConcretePowderBlock(BLUE_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.BLUE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4440 */     BROWN_CONCRETE_POWDER = register("brown_concrete_powder", settings -> new ConcretePowderBlock(BROWN_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.BROWN).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4445 */     GREEN_CONCRETE_POWDER = register("green_concrete_powder", settings -> new ConcretePowderBlock(GREEN_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.GREEN).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4450 */     RED_CONCRETE_POWDER = register("red_concrete_powder", settings -> new ConcretePowderBlock(RED_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.RED).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4455 */     BLACK_CONCRETE_POWDER = register("black_concrete_powder", settings -> new ConcretePowderBlock(BLACK_CONCRETE, settings), AbstractBlock.Settings.create().mapColor(DyeColor.BLACK).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND)); } public static final Block KELP = register("kelp", KelpBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WATER_BLUE).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY)), KELP_PLANT = register("kelp_plant", KelpPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WATER_BLUE).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY)), DRIED_KELP_BLOCK = register("dried_kelp_block", AbstractBlock.Settings.create().mapColor(MapColor.GREEN).strength(0.5F, 2.5F).sounds(BlockSoundGroup.GRASS)), TURTLE_EGG = register("turtle_egg", TurtleEggBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).solid().strength(0.5F).sounds(BlockSoundGroup.METAL).ticksRandomly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY)), SNIFFER_EGG = register("sniffer_egg", SnifferEggBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(0.5F).sounds(BlockSoundGroup.METAL).nonOpaque()), DRIED_GHAST = register("dried_ghast", DriedGhastBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().breakInstantly().sounds(BlockSoundGroup.DRIED_GHAST).nonOpaque().ticksRandomly()), DEAD_TUBE_CORAL_BLOCK = register("dead_tube_coral_block", AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), DEAD_BRAIN_CORAL_BLOCK = register("dead_brain_coral_block", AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), DEAD_BUBBLE_CORAL_BLOCK = register("dead_bubble_coral_block", AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), DEAD_FIRE_CORAL_BLOCK = register("dead_fire_coral_block", AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), DEAD_HORN_CORAL_BLOCK = register("dead_horn_coral_block", AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TUBE_CORAL_BLOCK;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BRAIN_CORAL_BLOCK;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BUBBLE_CORAL_BLOCK;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block FIRE_CORAL_BLOCK;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block HORN_CORAL_BLOCK;
/*      */ 
/*      */ 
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
/* 4524 */     TUBE_CORAL_BLOCK = register("tube_coral_block", settings -> new CoralBlockBlock(DEAD_TUBE_CORAL_BLOCK, settings), AbstractBlock.Settings.create().mapColor(MapColor.BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.CORAL));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4534 */     BRAIN_CORAL_BLOCK = register("brain_coral_block", settings -> new CoralBlockBlock(DEAD_BRAIN_CORAL_BLOCK, settings), AbstractBlock.Settings.create().mapColor(MapColor.PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.CORAL));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4544 */     BUBBLE_CORAL_BLOCK = register("bubble_coral_block", settings -> new CoralBlockBlock(DEAD_BUBBLE_CORAL_BLOCK, settings), AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.CORAL));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4554 */     FIRE_CORAL_BLOCK = register("fire_coral_block", settings -> new CoralBlockBlock(DEAD_FIRE_CORAL_BLOCK, settings), AbstractBlock.Settings.create().mapColor(MapColor.RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.CORAL));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4564 */     HORN_CORAL_BLOCK = register("horn_coral_block", settings -> new CoralBlockBlock(DEAD_HORN_CORAL_BLOCK, settings), AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F).sounds(BlockSoundGroup.CORAL)); } public static final Block DEAD_TUBE_CORAL = register("dead_tube_coral", DeadCoralBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_BRAIN_CORAL = register("dead_brain_coral", DeadCoralBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_BUBBLE_CORAL = register("dead_bubble_coral", DeadCoralBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_FIRE_CORAL = register("dead_fire_coral", DeadCoralBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_HORN_CORAL = register("dead_horn_coral", DeadCoralBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TUBE_CORAL;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BRAIN_CORAL;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BUBBLE_CORAL;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block FIRE_CORAL;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block HORN_CORAL;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 4599 */     TUBE_CORAL = register("tube_coral", settings -> new CoralBlock(DEAD_TUBE_CORAL, settings), AbstractBlock.Settings.create().mapColor(MapColor.BLUE).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4609 */     BRAIN_CORAL = register("brain_coral", settings -> new CoralBlock(DEAD_BRAIN_CORAL, settings), AbstractBlock.Settings.create().mapColor(MapColor.PINK).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4619 */     BUBBLE_CORAL = register("bubble_coral", settings -> new CoralBlock(DEAD_BUBBLE_CORAL, settings), AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4629 */     FIRE_CORAL = register("fire_coral", settings -> new CoralBlock(DEAD_FIRE_CORAL, settings), AbstractBlock.Settings.create().mapColor(MapColor.RED).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4639 */     HORN_CORAL = register("horn_coral", settings -> new CoralBlock(DEAD_HORN_CORAL, settings), AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block DEAD_TUBE_CORAL_FAN = register("dead_tube_coral_fan", DeadCoralFanBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_BRAIN_CORAL_FAN = register("dead_brain_coral_fan", DeadCoralFanBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_BUBBLE_CORAL_FAN = register("dead_bubble_coral_fan", DeadCoralFanBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_FIRE_CORAL_FAN = register("dead_fire_coral_fan", DeadCoralFanBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_HORN_CORAL_FAN = register("dead_horn_coral_fan", DeadCoralFanBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TUBE_CORAL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BRAIN_CORAL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BUBBLE_CORAL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block FIRE_CORAL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block HORN_CORAL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 4674 */     TUBE_CORAL_FAN = register("tube_coral_fan", settings -> new CoralFanBlock(DEAD_TUBE_CORAL_FAN, settings), AbstractBlock.Settings.create().mapColor(MapColor.BLUE).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4684 */     BRAIN_CORAL_FAN = register("brain_coral_fan", settings -> new CoralFanBlock(DEAD_BRAIN_CORAL_FAN, settings), AbstractBlock.Settings.create().mapColor(MapColor.PINK).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4694 */     BUBBLE_CORAL_FAN = register("bubble_coral_fan", settings -> new CoralFanBlock(DEAD_BUBBLE_CORAL_FAN, settings), AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4704 */     FIRE_CORAL_FAN = register("fire_coral_fan", settings -> new CoralFanBlock(DEAD_FIRE_CORAL_FAN, settings), AbstractBlock.Settings.create().mapColor(MapColor.RED).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4714 */     HORN_CORAL_FAN = register("horn_coral_fan", settings -> new CoralFanBlock(DEAD_HORN_CORAL_FAN, settings), AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block DEAD_TUBE_CORAL_WALL_FAN = register("dead_tube_coral_wall_fan", DeadCoralWallFanBlock::new, copyLootTable(DEAD_TUBE_CORAL_FAN, false).mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_BRAIN_CORAL_WALL_FAN = register("dead_brain_coral_wall_fan", DeadCoralWallFanBlock::new, copyLootTable(DEAD_BRAIN_CORAL_FAN, false).mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_BUBBLE_CORAL_WALL_FAN = register("dead_bubble_coral_wall_fan", DeadCoralWallFanBlock::new, copyLootTable(DEAD_BUBBLE_CORAL_FAN, false).mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_FIRE_CORAL_WALL_FAN = register("dead_fire_coral_wall_fan", DeadCoralWallFanBlock::new, copyLootTable(DEAD_FIRE_CORAL_FAN, false).mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly()), DEAD_HORN_CORAL_WALL_FAN = register("dead_horn_coral_wall_fan", DeadCoralWallFanBlock::new, copyLootTable(DEAD_HORN_CORAL_FAN, false).mapColor(MapColor.GRAY).solid().instrument(NoteBlockInstrument.BASEDRUM).requiresTool().noCollision().breakInstantly());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TUBE_CORAL_WALL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BRAIN_CORAL_WALL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block BUBBLE_CORAL_WALL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block FIRE_CORAL_WALL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block HORN_CORAL_WALL_FAN;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SEA_PICKLE;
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
/* 4779 */     TUBE_CORAL_WALL_FAN = register("tube_coral_wall_fan", settings -> new CoralWallFanBlock(DEAD_TUBE_CORAL_WALL_FAN, settings), copyLootTable(TUBE_CORAL_FAN, false).mapColor(MapColor.BLUE).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4789 */     BRAIN_CORAL_WALL_FAN = register("brain_coral_wall_fan", settings -> new CoralWallFanBlock(DEAD_BRAIN_CORAL_WALL_FAN, settings), copyLootTable(BRAIN_CORAL_FAN, false).mapColor(MapColor.PINK).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4799 */     BUBBLE_CORAL_WALL_FAN = register("bubble_coral_wall_fan", settings -> new CoralWallFanBlock(DEAD_BUBBLE_CORAL_WALL_FAN, settings), copyLootTable(BUBBLE_CORAL_FAN, false).mapColor(MapColor.PURPLE).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4809 */     FIRE_CORAL_WALL_FAN = register("fire_coral_wall_fan", settings -> new CoralWallFanBlock(DEAD_FIRE_CORAL_WALL_FAN, settings), copyLootTable(FIRE_CORAL_FAN, false).mapColor(MapColor.RED).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4819 */     HORN_CORAL_WALL_FAN = register("horn_coral_wall_fan", settings -> new CoralWallFanBlock(DEAD_HORN_CORAL_WALL_FAN, settings), copyLootTable(HORN_CORAL_FAN, false).mapColor(MapColor.YELLOW).noCollision().breakInstantly().sounds(BlockSoundGroup.WET_GRASS).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4832 */     SEA_PICKLE = register("sea_pickle", SeaPickleBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GREEN).luminance(state -> SeaPickleBlock.isDry(state) ? 0 : (3 + 3 * ((Integer)state.get((Property)SeaPickleBlock.PICKLES)).intValue())).sounds(BlockSoundGroup.SLIME).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)); } public static final Block BLUE_ICE = register("blue_ice", TranslucentBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).strength(2.8F).slipperiness(0.989F).sounds(BlockSoundGroup.GLASS));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 4845 */   public static final Block CONDUIT = register("conduit", ConduitBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIAMOND_BLUE).solid().instrument(NoteBlockInstrument.HAT).strength(3.0F).luminance(state -> 15).nonOpaque()), BAMBOO_SAPLING = register("bamboo_sapling", BambooShootBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).solid().ticksRandomly().breakInstantly().noCollision().strength(1.0F).sounds(BlockSoundGroup.BAMBOO_SAPLING).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), BAMBOO = register("bamboo", BambooBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).solid().ticksRandomly().breakInstantly().strength(1.0F).sounds(BlockSoundGroup.BAMBOO).nonOpaque().dynamicBounds().offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block POTTED_BAMBOO;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 4879 */   public static final Block VOID_AIR = register("void_air", AirBlock::new, AbstractBlock.Settings.create().replaceable().noCollision().dropsNothing().air()), CAVE_AIR = register("cave_air", AirBlock::new, AbstractBlock.Settings.create().replaceable().noCollision().dropsNothing().air()), BUBBLE_COLUMN = register("bubble_column", BubbleColumnBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WATER_BLUE).replaceable().noCollision().dropsNothing().pistonBehavior(PistonBehavior.DESTROY).liquid().sounds(BlockSoundGroup.INTENTIONALLY_EMPTY)), POLISHED_GRANITE_STAIRS = registerOldStairsBlock("polished_granite_stairs", POLISHED_GRANITE), SMOOTH_RED_SANDSTONE_STAIRS = registerOldStairsBlock("smooth_red_sandstone_stairs", SMOOTH_RED_SANDSTONE), MOSSY_STONE_BRICK_STAIRS = registerOldStairsBlock("mossy_stone_brick_stairs", MOSSY_STONE_BRICKS), POLISHED_DIORITE_STAIRS = registerOldStairsBlock("polished_diorite_stairs", POLISHED_DIORITE), MOSSY_COBBLESTONE_STAIRS = registerOldStairsBlock("mossy_cobblestone_stairs", MOSSY_COBBLESTONE), END_STONE_BRICK_STAIRS = registerOldStairsBlock("end_stone_brick_stairs", END_STONE_BRICKS), STONE_STAIRS = registerOldStairsBlock("stone_stairs", STONE), SMOOTH_SANDSTONE_STAIRS = registerOldStairsBlock("smooth_sandstone_stairs", SMOOTH_SANDSTONE), SMOOTH_QUARTZ_STAIRS = registerOldStairsBlock("smooth_quartz_stairs", SMOOTH_QUARTZ), GRANITE_STAIRS = registerOldStairsBlock("granite_stairs", GRANITE), ANDESITE_STAIRS = registerOldStairsBlock("andesite_stairs", ANDESITE), RED_NETHER_BRICK_STAIRS = registerOldStairsBlock("red_nether_brick_stairs", RED_NETHER_BRICKS), POLISHED_ANDESITE_STAIRS = registerOldStairsBlock("polished_andesite_stairs", POLISHED_ANDESITE), DIORITE_STAIRS = registerOldStairsBlock("diorite_stairs", DIORITE), POLISHED_GRANITE_SLAB = register("polished_granite_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_GRANITE)), SMOOTH_RED_SANDSTONE_SLAB = register("smooth_red_sandstone_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(SMOOTH_RED_SANDSTONE)), MOSSY_STONE_BRICK_SLAB = register("mossy_stone_brick_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(MOSSY_STONE_BRICKS)), POLISHED_DIORITE_SLAB = register("polished_diorite_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_DIORITE)), MOSSY_COBBLESTONE_SLAB = register("mossy_cobblestone_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(MOSSY_COBBLESTONE)), END_STONE_BRICK_SLAB = register("end_stone_brick_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(END_STONE_BRICKS)), SMOOTH_SANDSTONE_SLAB = register("smooth_sandstone_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(SMOOTH_SANDSTONE)), SMOOTH_QUARTZ_SLAB = register("smooth_quartz_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(SMOOTH_QUARTZ)), GRANITE_SLAB = register("granite_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(GRANITE)), ANDESITE_SLAB = register("andesite_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(ANDESITE)), RED_NETHER_BRICK_SLAB = register("red_nether_brick_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(RED_NETHER_BRICKS)), POLISHED_ANDESITE_SLAB = register("polished_andesite_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_ANDESITE)), DIORITE_SLAB = register("diorite_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(DIORITE)), BRICK_WALL = register("brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(BRICKS).solid()), PRISMARINE_WALL = register("prismarine_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(PRISMARINE).solid()), RED_SANDSTONE_WALL = register("red_sandstone_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(RED_SANDSTONE).solid()), MOSSY_STONE_BRICK_WALL = register("mossy_stone_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(MOSSY_STONE_BRICKS).solid()), GRANITE_WALL = register("granite_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(GRANITE).solid()), STONE_BRICK_WALL = register("stone_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(STONE_BRICKS).solid()), MUD_BRICK_WALL = register("mud_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(MUD_BRICKS).solid()), NETHER_BRICK_WALL = register("nether_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(NETHER_BRICKS).solid()), ANDESITE_WALL = register("andesite_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(ANDESITE).solid()), RED_NETHER_BRICK_WALL = register("red_nether_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(RED_NETHER_BRICKS).solid()), SANDSTONE_WALL = register("sandstone_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(SANDSTONE).solid()), END_STONE_BRICK_WALL = register("end_stone_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(END_STONE_BRICKS).solid()), DIORITE_WALL = register("diorite_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(DIORITE).solid()), SCAFFOLDING = register("scaffolding", ScaffoldingBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).noCollision().sounds(BlockSoundGroup.SCAFFOLDING).dynamicBounds().allowsSpawning(Blocks::never).pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never)), LOOM = register("loom", LoomBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable()), BARREL = register("barrel", BarrelBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable()), SMOKER = register("smoker", SmokerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.5F).luminance(createLightLevelFromLitBlockState(13))), BLAST_FURNACE = register("blast_furnace", BlastFurnaceBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.5F).luminance(createLightLevelFromLitBlockState(13))), CARTOGRAPHY_TABLE = register("cartography_table", CartographyTableBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable()), FLETCHING_TABLE = register("fletching_table", FletchingTableBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable()), GRINDSTONE = register("grindstone", GrindstoneBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.STONE).pistonBehavior(PistonBehavior.BLOCK)), LECTERN = register("lectern", LecternBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable()), SMITHING_TABLE = register("smithing_table", SmithingTableBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.5F).sounds(BlockSoundGroup.WOOD).burnable()), STONECUTTER = register("stonecutter", StonecutterBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.5F)), BELL = register("bell", BellBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GOLD).solid().strength(5.0F).sounds(BlockSoundGroup.ANVIL).pistonBehavior(PistonBehavior.DESTROY)); static { POTTED_BAMBOO = register("potted_bamboo", settings -> new FlowerPotBlock(BAMBOO, settings), createFlowerPotSettings()); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5030 */   public static final Block LANTERN = register("lantern", LanternBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).solid().strength(3.5F).sounds(BlockSoundGroup.LANTERN).luminance(state -> 15).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5042 */   public static final Block SOUL_LANTERN = register("soul_lantern", LanternBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).solid().strength(3.5F).sounds(BlockSoundGroup.LANTERN).luminance(state -> 10).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
/*      */   public static final Block CAMPFIRE;
/*      */   public static final Block SOUL_CAMPFIRE;
/*      */   
/*      */   static
/*      */   {
/* 5048 */     CAMPFIRE = register("campfire", settings -> new CampfireBlock(true, 1, settings), AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).luminance(createLightLevelFromLitBlockState(15)).nonOpaque().burnable());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5060 */     SOUL_CAMPFIRE = register("soul_campfire", settings -> new CampfireBlock(false, 2, settings), AbstractBlock.Settings.create().mapColor(MapColor.SPRUCE_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).luminance(createLightLevelFromLitBlockState(10)).nonOpaque().burnable()); } public static final Block SWEET_BERRY_BUSH = register("sweet_berry_bush", SweetBerryBushBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).ticksRandomly().noCollision().sounds(BlockSoundGroup.SWEET_BERRY_BUSH).pistonBehavior(PistonBehavior.DESTROY)), WARPED_STEM = register("warped_stem", PillarBlock::new, createNetherStemSettings(MapColor.DARK_AQUA)), STRIPPED_WARPED_STEM = register("stripped_warped_stem", PillarBlock::new, createNetherStemSettings(MapColor.DARK_AQUA)), WARPED_HYPHAE = register("warped_hyphae", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_DULL_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.NETHER_STEM)), STRIPPED_WARPED_HYPHAE = register("stripped_warped_hyphae", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_DULL_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.NETHER_STEM)), WARPED_NYLIUM = register("warped_nylium", NyliumBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TEAL).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.4F).sounds(BlockSoundGroup.NYLIUM).ticksRandomly());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block WARPED_FUNGUS;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5105 */   public static final Block WARPED_WART_BLOCK = register("warped_wart_block", AbstractBlock.Settings.create().mapColor(MapColor.BRIGHT_TEAL).strength(1.0F).sounds(BlockSoundGroup.WART_BLOCK)), WARPED_ROOTS = register("warped_roots", RootsBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.CYAN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.ROOTS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY)), NETHER_SPROUTS = register("nether_sprouts", SproutsBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.CYAN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.NETHER_SPROUTS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY)), CRIMSON_STEM = register("crimson_stem", PillarBlock::new, createNetherStemSettings(MapColor.DULL_PINK)), STRIPPED_CRIMSON_STEM = register("stripped_crimson_stem", PillarBlock::new, createNetherStemSettings(MapColor.DULL_PINK)), CRIMSON_HYPHAE = register("crimson_hyphae", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_CRIMSON).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.NETHER_STEM)), STRIPPED_CRIMSON_HYPHAE = register("stripped_crimson_hyphae", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_CRIMSON).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.NETHER_STEM)), CRIMSON_NYLIUM = register("crimson_nylium", NyliumBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DULL_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(0.4F).sounds(BlockSoundGroup.NYLIUM).ticksRandomly()); public static final Block CRIMSON_FUNGUS; static { WARPED_FUNGUS = register("warped_fungus", settings -> new FungusBlock(TreeConfiguredFeatures.WARPED_FUNGUS_PLANTED, WARPED_NYLIUM, settings), AbstractBlock.Settings.create().mapColor(MapColor.CYAN).breakInstantly().noCollision().sounds(BlockSoundGroup.FUNGUS).pistonBehavior(PistonBehavior.DESTROY)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 5160 */     CRIMSON_FUNGUS = register("crimson_fungus", settings -> new FungusBlock(TreeConfiguredFeatures.CRIMSON_FUNGUS_PLANTED, CRIMSON_NYLIUM, settings), AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).breakInstantly().noCollision().sounds(BlockSoundGroup.FUNGUS).pistonBehavior(PistonBehavior.DESTROY));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5169 */   public static final Block SHROOMLIGHT = register("shroomlight", AbstractBlock.Settings.create().mapColor(MapColor.RED).strength(1.0F).sounds(BlockSoundGroup.SHROOMLIGHT).luminance(state -> 15)), WEEPING_VINES = register("weeping_vines", WeepingVinesBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).ticksRandomly().noCollision().breakInstantly().sounds(BlockSoundGroup.WEEPING_VINES).pistonBehavior(PistonBehavior.DESTROY)), WEEPING_VINES_PLANT = register("weeping_vines_plant", WeepingVinesPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).noCollision().breakInstantly().sounds(BlockSoundGroup.WEEPING_VINES).pistonBehavior(PistonBehavior.DESTROY)), TWISTING_VINES = register("twisting_vines", TwistingVinesBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.CYAN).ticksRandomly().noCollision().breakInstantly().sounds(BlockSoundGroup.WEEPING_VINES).pistonBehavior(PistonBehavior.DESTROY)), TWISTING_VINES_PLANT = register("twisting_vines_plant", TwistingVinesPlantBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.CYAN).noCollision().breakInstantly().sounds(BlockSoundGroup.WEEPING_VINES).pistonBehavior(PistonBehavior.DESTROY)), CRIMSON_ROOTS = register("crimson_roots", RootsBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.ROOTS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY)), CRIMSON_PLANKS = register("crimson_planks", AbstractBlock.Settings.create().mapColor(MapColor.DULL_PINK).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD)), WARPED_PLANKS = register("warped_planks", AbstractBlock.Settings.create().mapColor(MapColor.DARK_AQUA).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD)), CRIMSON_SLAB = register("crimson_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD)), WARPED_SLAB = register("warped_slab", SlabBlock::new, AbstractBlock.Settings.create().mapColor(WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CRIMSON_PRESSURE_PLATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block WARPED_PRESSURE_PLATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 5253 */     CRIMSON_PRESSURE_PLATE = register("crimson_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.CRIMSON, settings), AbstractBlock.Settings.create().mapColor(CRIMSON_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5264 */     WARPED_PRESSURE_PLATE = register("warped_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.WARPED, settings), AbstractBlock.Settings.create().mapColor(WARPED_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY)); } public static final Block CRIMSON_FENCE = register("crimson_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD)), WARPED_FENCE = register("warped_fence", FenceBlock::new, AbstractBlock.Settings.create().mapColor(WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.NETHER_WOOD));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CRIMSON_TRAPDOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block WARPED_TRAPDOOR;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block CRIMSON_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block WARPED_FENCE_GATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 5293 */     CRIMSON_TRAPDOOR = register("crimson_trapdoor", settings -> new TrapdoorBlock(BlockSetType.CRIMSON, settings), AbstractBlock.Settings.create().mapColor(CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5303 */     WARPED_TRAPDOOR = register("warped_trapdoor", settings -> new TrapdoorBlock(BlockSetType.WARPED, settings), AbstractBlock.Settings.create().mapColor(WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5313 */     CRIMSON_FENCE_GATE = register("crimson_fence_gate", settings -> new FenceGateBlock(WoodType.CRIMSON, settings), AbstractBlock.Settings.create().mapColor(CRIMSON_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5318 */     WARPED_FENCE_GATE = register("warped_fence_gate", settings -> new FenceGateBlock(WoodType.WARPED, settings), AbstractBlock.Settings.create().mapColor(WARPED_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F)); } public static final Block CRIMSON_STAIRS = registerOldStairsBlock("crimson_stairs", CRIMSON_PLANKS), WARPED_STAIRS = registerOldStairsBlock("warped_stairs", WARPED_PLANKS); public static final Block CRIMSON_BUTTON; public static final Block WARPED_BUTTON; public static final Block CRIMSON_DOOR; public static final Block WARPED_DOOR; public static final Block CRIMSON_SIGN;
/*      */   public static final Block WARPED_SIGN;
/*      */   public static final Block CRIMSON_WALL_SIGN;
/*      */   public static final Block WARPED_WALL_SIGN;
/*      */   
/* 5323 */   static { CRIMSON_BUTTON = register("crimson_button", settings -> new ButtonBlock(BlockSetType.CRIMSON, 30, settings), createButtonSettings());
/* 5324 */     WARPED_BUTTON = register("warped_button", settings -> new ButtonBlock(BlockSetType.WARPED, 30, settings), createButtonSettings());
/*      */ 
/*      */     
/* 5327 */     CRIMSON_DOOR = register("crimson_door", settings -> new DoorBlock(BlockSetType.CRIMSON, settings), AbstractBlock.Settings.create().mapColor(CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5337 */     WARPED_DOOR = register("warped_door", settings -> new DoorBlock(BlockSetType.WARPED, settings), AbstractBlock.Settings.create().mapColor(WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5347 */     CRIMSON_SIGN = register("crimson_sign", settings -> new SignBlock(WoodType.CRIMSON, settings), AbstractBlock.Settings.create().mapColor(CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5352 */     WARPED_SIGN = register("warped_sign", settings -> new SignBlock(WoodType.WARPED, settings), AbstractBlock.Settings.create().mapColor(WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5357 */     CRIMSON_WALL_SIGN = register("crimson_wall_sign", settings -> new WallSignBlock(WoodType.CRIMSON, settings), copyLootTable(CRIMSON_SIGN, true).mapColor(CRIMSON_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5362 */     WARPED_WALL_SIGN = register("warped_wall_sign", settings -> new WallSignBlock(WoodType.WARPED, settings), copyLootTable(WARPED_SIGN, true).mapColor(WARPED_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).solid().noCollision().strength(1.0F)); } public static final Block STRUCTURE_BLOCK = register("structure_block", StructureBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).requiresTool().strength(-1.0F, 3600000.0F).dropsNothing()), JIGSAW = register("jigsaw", JigsawBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).requiresTool().strength(-1.0F, 3600000.0F).dropsNothing()), TEST_BLOCK = register("test_block", TestBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).strength(-1.0F, 3600000.0F).dropsNothing()), TEST_INSTANCE_BLOCK = register("test_instance_block", TestInstanceBlock::new, AbstractBlock.Settings.create().nonOpaque().strength(-1.0F, 3600000.0F).dropsNothing().blockVision(Blocks::never)), COMPOSTER = register("composter", ComposterBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(0.6F).sounds(BlockSoundGroup.WOOD).burnable()), TARGET = register("target", TargetBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OFF_WHITE).strength(0.5F).sounds(BlockSoundGroup.GRASS)), BEE_NEST = register("bee_nest", BeehiveBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BASS).strength(0.3F).sounds(BlockSoundGroup.WOOD).burnable()), BEEHIVE = register("beehive", BeehiveBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(0.6F).sounds(BlockSoundGroup.WOOD).burnable()), HONEY_BLOCK = register("honey_block", HoneyBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).velocityMultiplier(0.4F).jumpVelocityMultiplier(0.5F).nonOpaque().sounds(BlockSoundGroup.HONEY)), HONEYCOMB_BLOCK = register("honeycomb_block", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).strength(0.6F).sounds(BlockSoundGroup.CORAL)), NETHERITE_BLOCK = register("netherite_block", AbstractBlock.Settings.create().mapColor(MapColor.BLACK).requiresTool().strength(50.0F, 1200.0F).sounds(BlockSoundGroup.NETHERITE)), ANCIENT_DEBRIS = register("ancient_debris", AbstractBlock.Settings.create().mapColor(MapColor.BLACK).requiresTool().strength(30.0F, 1200.0F).sounds(BlockSoundGroup.ANCIENT_DEBRIS));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5421 */   public static final Block CRYING_OBSIDIAN = register("crying_obsidian", CryingObsidianBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(50.0F, 1200.0F).luminance(state -> 10));
/*      */   
/*      */   public static final Block RESPAWN_ANCHOR;
/*      */   public static final Block POTTED_CRIMSON_FUNGUS;
/*      */   public static final Block POTTED_WARPED_FUNGUS;
/*      */   public static final Block POTTED_CRIMSON_ROOTS;
/*      */   public static final Block POTTED_WARPED_ROOTS;
/*      */   
/*      */   static
/*      */   {
/* 5431 */     RESPAWN_ANCHOR = register("respawn_anchor", RespawnAnchorBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(50.0F, 1200.0F).luminance(state -> RespawnAnchorBlock.getLightLevel(state, 15)));
/*      */ 
/*      */     
/* 5434 */     POTTED_CRIMSON_FUNGUS = register("potted_crimson_fungus", settings -> new FlowerPotBlock(CRIMSON_FUNGUS, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 5437 */     POTTED_WARPED_FUNGUS = register("potted_warped_fungus", settings -> new FlowerPotBlock(WARPED_FUNGUS, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 5440 */     POTTED_CRIMSON_ROOTS = register("potted_crimson_roots", settings -> new FlowerPotBlock(CRIMSON_ROOTS, settings), createFlowerPotSettings());
/*      */ 
/*      */     
/* 5443 */     POTTED_WARPED_ROOTS = register("potted_warped_roots", settings -> new FlowerPotBlock(WARPED_ROOTS, settings), createFlowerPotSettings()); } public static final Block LODESTONE = register("lodestone", AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).requiresTool().strength(3.5F).sounds(BlockSoundGroup.LODESTONE).pistonBehavior(PistonBehavior.BLOCK)), BLACKSTONE = register("blackstone", AbstractBlock.Settings.create().mapColor(MapColor.BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(1.5F, 6.0F)), BLACKSTONE_STAIRS = registerOldStairsBlock("blackstone_stairs", BLACKSTONE), BLACKSTONE_WALL = register("blackstone_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(BLACKSTONE).solid()), BLACKSTONE_SLAB = register("blackstone_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(BLACKSTONE).strength(2.0F, 6.0F)), POLISHED_BLACKSTONE = register("polished_blackstone", AbstractBlock.Settings.copyShallow(BLACKSTONE).strength(2.0F, 6.0F)), POLISHED_BLACKSTONE_BRICKS = register("polished_blackstone_bricks", AbstractBlock.Settings.copyShallow(POLISHED_BLACKSTONE).strength(1.5F, 6.0F)), CRACKED_POLISHED_BLACKSTONE_BRICKS = register("cracked_polished_blackstone_bricks", AbstractBlock.Settings.copyShallow(POLISHED_BLACKSTONE_BRICKS)), CHISELED_POLISHED_BLACKSTONE = register("chiseled_polished_blackstone", AbstractBlock.Settings.copyShallow(POLISHED_BLACKSTONE).strength(1.5F, 6.0F)), POLISHED_BLACKSTONE_BRICK_SLAB = register("polished_blackstone_brick_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_BLACKSTONE_BRICKS).strength(2.0F, 6.0F)), POLISHED_BLACKSTONE_BRICK_STAIRS = registerOldStairsBlock("polished_blackstone_brick_stairs", POLISHED_BLACKSTONE_BRICKS), POLISHED_BLACKSTONE_BRICK_WALL = register("polished_blackstone_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_BLACKSTONE_BRICKS).solid()), GILDED_BLACKSTONE = register("gilded_blackstone", AbstractBlock.Settings.copyShallow(BLACKSTONE).sounds(BlockSoundGroup.GILDED_BLACKSTONE)), POLISHED_BLACKSTONE_STAIRS = registerOldStairsBlock("polished_blackstone_stairs", POLISHED_BLACKSTONE), POLISHED_BLACKSTONE_SLAB = register("polished_blackstone_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_BLACKSTONE));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block POLISHED_BLACKSTONE_PRESSURE_PLATE;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block POLISHED_BLACKSTONE_BUTTON;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/* 5486 */     POLISHED_BLACKSTONE_PRESSURE_PLATE = register("polished_blackstone_pressure_plate", settings -> new PressurePlateBlock(BlockSetType.POLISHED_BLACKSTONE, settings), AbstractBlock.Settings.create().mapColor(MapColor.BLACK).solid().instrument(NoteBlockInstrument.BASEDRUM).noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5496 */     POLISHED_BLACKSTONE_BUTTON = register("polished_blackstone_button", settings -> new ButtonBlock(BlockSetType.STONE, 20, settings), createButtonSettings()); } public static final Block POLISHED_BLACKSTONE_WALL = register("polished_blackstone_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_BLACKSTONE).solid()), CHISELED_NETHER_BRICKS = register("chiseled_nether_bricks", AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.NETHER_BRICKS)), CRACKED_NETHER_BRICKS = register("cracked_nether_bricks", AbstractBlock.Settings.create().mapColor(MapColor.DARK_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(2.0F, 6.0F).sounds(BlockSoundGroup.NETHER_BRICKS)), QUARTZ_BRICKS = register("quartz_bricks", AbstractBlock.Settings.copyShallow(QUARTZ_BLOCK)), CANDLE = register("candle", CandleBlock::new, createCandleSettings(MapColor.PALE_YELLOW)), WHITE_CANDLE = register("white_candle", CandleBlock::new, createCandleSettings(MapColor.WHITE_GRAY)), ORANGE_CANDLE = register("orange_candle", CandleBlock::new, createCandleSettings(MapColor.ORANGE)), MAGENTA_CANDLE = register("magenta_candle", CandleBlock::new, createCandleSettings(MapColor.MAGENTA)), LIGHT_BLUE_CANDLE = register("light_blue_candle", CandleBlock::new, createCandleSettings(MapColor.LIGHT_BLUE)), YELLOW_CANDLE = register("yellow_candle", CandleBlock::new, createCandleSettings(MapColor.YELLOW)), LIME_CANDLE = register("lime_candle", CandleBlock::new, createCandleSettings(MapColor.LIME)), PINK_CANDLE = register("pink_candle", CandleBlock::new, createCandleSettings(MapColor.PINK)), GRAY_CANDLE = register("gray_candle", CandleBlock::new, createCandleSettings(MapColor.GRAY)), LIGHT_GRAY_CANDLE = register("light_gray_candle", CandleBlock::new, createCandleSettings(MapColor.LIGHT_GRAY)), CYAN_CANDLE = register("cyan_candle", CandleBlock::new, createCandleSettings(MapColor.CYAN)), PURPLE_CANDLE = register("purple_candle", CandleBlock::new, createCandleSettings(MapColor.PURPLE)), BLUE_CANDLE = register("blue_candle", CandleBlock::new, createCandleSettings(MapColor.BLUE)), BROWN_CANDLE = register("brown_candle", CandleBlock::new, createCandleSettings(MapColor.BROWN)), GREEN_CANDLE = register("green_candle", CandleBlock::new, createCandleSettings(MapColor.GREEN)), RED_CANDLE = register("red_candle", CandleBlock::new, createCandleSettings(MapColor.RED)), BLACK_CANDLE = register("black_candle", CandleBlock::new, createCandleSettings(MapColor.BLACK));
/*      */ 
/*      */   
/*      */   public static final Block CANDLE_CAKE;
/*      */ 
/*      */   
/*      */   public static final Block WHITE_CANDLE_CAKE;
/*      */ 
/*      */   
/*      */   public static final Block ORANGE_CANDLE_CAKE;
/*      */   
/*      */   public static final Block MAGENTA_CANDLE_CAKE;
/*      */   
/*      */   public static final Block LIGHT_BLUE_CANDLE_CAKE;
/*      */   
/*      */   public static final Block YELLOW_CANDLE_CAKE;
/*      */   
/*      */   public static final Block LIME_CANDLE_CAKE;
/*      */   
/*      */   public static final Block PINK_CANDLE_CAKE;
/*      */   
/*      */   public static final Block GRAY_CANDLE_CAKE;
/*      */   
/*      */   public static final Block LIGHT_GRAY_CANDLE_CAKE;
/*      */   
/*      */   public static final Block CYAN_CANDLE_CAKE;
/*      */   
/*      */   public static final Block PURPLE_CANDLE_CAKE;
/*      */   
/*      */   public static final Block BLUE_CANDLE_CAKE;
/*      */   
/*      */   public static final Block BROWN_CANDLE_CAKE;
/*      */   
/*      */   public static final Block GREEN_CANDLE_CAKE;
/*      */   
/*      */   public static final Block RED_CANDLE_CAKE;
/*      */   
/*      */   public static final Block BLACK_CANDLE_CAKE;
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 5538 */     CANDLE_CAKE = register("candle_cake", settings -> new CandleCakeBlock(CANDLE, settings), AbstractBlock.Settings.copyShallow(CAKE).luminance(createLightLevelFromLitBlockState(3)));
/*      */ 
/*      */     
/* 5541 */     WHITE_CANDLE_CAKE = register("white_candle_cake", settings -> new CandleCakeBlock(WHITE_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5544 */     ORANGE_CANDLE_CAKE = register("orange_candle_cake", settings -> new CandleCakeBlock(ORANGE_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5547 */     MAGENTA_CANDLE_CAKE = register("magenta_candle_cake", settings -> new CandleCakeBlock(MAGENTA_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5550 */     LIGHT_BLUE_CANDLE_CAKE = register("light_blue_candle_cake", settings -> new CandleCakeBlock(LIGHT_BLUE_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5553 */     YELLOW_CANDLE_CAKE = register("yellow_candle_cake", settings -> new CandleCakeBlock(YELLOW_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5556 */     LIME_CANDLE_CAKE = register("lime_candle_cake", settings -> new CandleCakeBlock(LIME_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5559 */     PINK_CANDLE_CAKE = register("pink_candle_cake", settings -> new CandleCakeBlock(PINK_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5562 */     GRAY_CANDLE_CAKE = register("gray_candle_cake", settings -> new CandleCakeBlock(GRAY_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5565 */     LIGHT_GRAY_CANDLE_CAKE = register("light_gray_candle_cake", settings -> new CandleCakeBlock(LIGHT_GRAY_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5568 */     CYAN_CANDLE_CAKE = register("cyan_candle_cake", settings -> new CandleCakeBlock(CYAN_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5571 */     PURPLE_CANDLE_CAKE = register("purple_candle_cake", settings -> new CandleCakeBlock(PURPLE_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5574 */     BLUE_CANDLE_CAKE = register("blue_candle_cake", settings -> new CandleCakeBlock(BLUE_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5577 */     BROWN_CANDLE_CAKE = register("brown_candle_cake", settings -> new CandleCakeBlock(BROWN_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5580 */     GREEN_CANDLE_CAKE = register("green_candle_cake", settings -> new CandleCakeBlock(GREEN_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5583 */     RED_CANDLE_CAKE = register("red_candle_cake", settings -> new CandleCakeBlock(RED_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE));
/*      */ 
/*      */     
/* 5586 */     BLACK_CANDLE_CAKE = register("black_candle_cake", settings -> new CandleCakeBlock(BLACK_CANDLE, settings), AbstractBlock.Settings.copyShallow(CANDLE_CAKE)); } public static final Block AMETHYST_BLOCK = register("amethyst_block", AmethystBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).strength(1.5F).sounds(BlockSoundGroup.AMETHYST_BLOCK).requiresTool()), BUDDING_AMETHYST = register("budding_amethyst", BuddingAmethystBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).ticksRandomly().strength(1.5F).sounds(BlockSoundGroup.AMETHYST_BLOCK).requiresTool().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block AMETHYST_CLUSTER;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block LARGE_AMETHYST_BUD;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block MEDIUM_AMETHYST_BUD;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block SMALL_AMETHYST_BUD;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 5613 */     AMETHYST_CLUSTER = register("amethyst_cluster", settings -> new AmethystClusterBlock(7.0F, 10.0F, settings), AbstractBlock.Settings.create().mapColor(MapColor.PURPLE).solid().nonOpaque().sounds(BlockSoundGroup.AMETHYST_CLUSTER).strength(1.5F).luminance(state -> 5).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5619 */     LARGE_AMETHYST_BUD = register("large_amethyst_bud", settings -> new AmethystClusterBlock(5.0F, 10.0F, settings), AbstractBlock.Settings.copyShallow(AMETHYST_CLUSTER).sounds(BlockSoundGroup.MEDIUM_AMETHYST_BUD).luminance(state -> 4));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5624 */     MEDIUM_AMETHYST_BUD = register("medium_amethyst_bud", settings -> new AmethystClusterBlock(4.0F, 10.0F, settings), AbstractBlock.Settings.copyShallow(AMETHYST_CLUSTER).sounds(BlockSoundGroup.LARGE_AMETHYST_BUD).luminance(state -> 2));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5629 */     SMALL_AMETHYST_BUD = register("small_amethyst_bud", settings -> new AmethystClusterBlock(3.0F, 8.0F, settings), AbstractBlock.Settings.copyShallow(AMETHYST_CLUSTER).sounds(BlockSoundGroup.SMALL_AMETHYST_BUD).luminance(state -> 1)); } public static final Block TUFF = register("tuff", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_GRAY).instrument(NoteBlockInstrument.BASEDRUM).sounds(BlockSoundGroup.TUFF).requiresTool().strength(1.5F, 6.0F)), TUFF_SLAB = register("tuff_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(TUFF));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TUFF_STAIRS;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5642 */   public static final Block TUFF_WALL = register("tuff_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(TUFF).solid()), POLISHED_TUFF = register("polished_tuff", AbstractBlock.Settings.copyShallow(TUFF).sounds(BlockSoundGroup.POLISHED_TUFF)), POLISHED_TUFF_SLAB = register("polished_tuff_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_TUFF)); public static final Block POLISHED_TUFF_STAIRS; static { TUFF_STAIRS = register("tuff_stairs", settings -> new StairsBlock(TUFF.getDefaultState(), settings), AbstractBlock.Settings.copyShallow(TUFF)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5648 */   public static final Block POLISHED_TUFF_WALL = register("polished_tuff_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_TUFF).solid()), CHISELED_TUFF = register("chiseled_tuff", AbstractBlock.Settings.copyShallow(TUFF)), TUFF_BRICKS = register("tuff_bricks", AbstractBlock.Settings.copyShallow(TUFF).sounds(BlockSoundGroup.TUFF_BRICKS)), TUFF_BRICK_SLAB = register("tuff_brick_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(TUFF_BRICKS)); public static final Block TUFF_BRICK_STAIRS; static { POLISHED_TUFF_STAIRS = register("polished_tuff_stairs", settings -> new StairsBlock(POLISHED_TUFF.getDefaultState(), settings), AbstractBlock.Settings.copyShallow(POLISHED_TUFF)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5655 */   public static final Block TUFF_BRICK_WALL = register("tuff_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(TUFF_BRICKS).solid()), CHISELED_TUFF_BRICKS = register("chiseled_tuff_bricks", AbstractBlock.Settings.copyShallow(TUFF_BRICKS)), CALCITE = register("calcite", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASEDRUM).sounds(BlockSoundGroup.CALCITE).requiresTool().strength(0.75F)), TINTED_GLASS = register("tinted_glass", TintedGlassBlock::new, AbstractBlock.Settings.copyShallow(GLASS).mapColor(MapColor.GRAY).nonOpaque().allowsSpawning(Blocks::never).solidBlock(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never)), POWDER_SNOW = register("powder_snow", PowderSnowBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WHITE).strength(0.25F).sounds(BlockSoundGroup.POWDER_SNOW).dynamicBounds().nonOpaque().solidBlock(Blocks::never)); public static final Block SCULK_SENSOR; static { TUFF_BRICK_STAIRS = register("tuff_brick_stairs", settings -> new StairsBlock(TUFF_BRICKS.getDefaultState(), settings), AbstractBlock.Settings.copyShallow(TUFF_BRICKS)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5698 */   public static final Block CALIBRATED_SCULK_SENSOR = register("calibrated_sculk_sensor", CalibratedSculkSensorBlock::new, AbstractBlock.Settings.copyShallow(SCULK_SENSOR)), SCULK = register("sculk", SculkBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).strength(0.2F).sounds(BlockSoundGroup.SCULK)), SCULK_VEIN = register("sculk_vein", SculkVeinBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).solid().noCollision().strength(0.2F).sounds(BlockSoundGroup.SCULK_VEIN).pistonBehavior(PistonBehavior.DESTROY)); static { SCULK_SENSOR = register("sculk_sensor", SculkSensorBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.CYAN).strength(1.5F).sounds(BlockSoundGroup.SCULK_SENSOR).luminance(state -> 1).emissiveLighting((state, world, pos) -> (SculkSensorBlock.getPhase(state) == SculkSensorPhase.ACTIVE))); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 5720 */   public static final Block SCULK_CATALYST = register("sculk_catalyst", SculkCatalystBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).strength(3.0F, 3.0F).sounds(BlockSoundGroup.SCULK_CATALYST).luminance(state -> 6)), SCULK_SHRIEKER = register("sculk_shrieker", SculkShriekerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BLACK).strength(3.0F, 3.0F).sounds(BlockSoundGroup.SCULK_SHRIEKER)); public static final Block COPPER_BLOCK; public static final Block EXPOSED_COPPER; public static final Block WEATHERED_COPPER; public static final Block OXIDIZED_COPPER; public static final Block COPPER_ORE; public static final Block DEEPSLATE_COPPER_ORE; public static final Block OXIDIZED_CUT_COPPER;
/*      */   public static final Block WEATHERED_CUT_COPPER;
/*      */   public static final Block EXPOSED_CUT_COPPER;
/*      */   public static final Block CUT_COPPER;
/*      */   public static final Block OXIDIZED_CHISELED_COPPER;
/*      */   public static final Block WEATHERED_CHISELED_COPPER;
/*      */   public static final Block EXPOSED_CHISELED_COPPER;
/*      */   public static final Block CHISELED_COPPER;
/*      */   
/* 5729 */   static { COPPER_BLOCK = register("copper_block", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).requiresTool().strength(3.0F, 6.0F).sounds(BlockSoundGroup.COPPER));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5734 */     EXPOSED_COPPER = register("exposed_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(COPPER_BLOCK).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5739 */     WEATHERED_COPPER = register("weathered_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(COPPER_BLOCK).mapColor(MapColor.DARK_AQUA));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5744 */     OXIDIZED_COPPER = register("oxidized_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(COPPER_BLOCK).mapColor(MapColor.TEAL));
/*      */ 
/*      */ 
/*      */     
/* 5748 */     COPPER_ORE = register("copper_ore", settings -> new ExperienceDroppingBlock((IntProvider)ConstantIntProvider.create(0), settings), AbstractBlock.Settings.copyShallow(IRON_ORE));
/*      */ 
/*      */ 
/*      */     
/* 5752 */     DEEPSLATE_COPPER_ORE = register("deepslate_copper_ore", settings -> new ExperienceDroppingBlock((IntProvider)ConstantIntProvider.create(0), settings), AbstractBlock.Settings.copyShallow(COPPER_ORE).mapColor(MapColor.DEEPSLATE_GRAY).strength(4.5F, 3.0F).sounds(BlockSoundGroup.DEEPSLATE));
/*      */ 
/*      */ 
/*      */     
/* 5756 */     OXIDIZED_CUT_COPPER = register("oxidized_cut_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(OXIDIZED_COPPER));
/*      */ 
/*      */     
/* 5759 */     WEATHERED_CUT_COPPER = register("weathered_cut_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(WEATHERED_COPPER));
/*      */ 
/*      */     
/* 5762 */     EXPOSED_CUT_COPPER = register("exposed_cut_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(EXPOSED_COPPER));
/*      */ 
/*      */     
/* 5765 */     CUT_COPPER = register("cut_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.copy(COPPER_BLOCK));
/*      */ 
/*      */     
/* 5768 */     OXIDIZED_CHISELED_COPPER = register("oxidized_chiseled_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(OXIDIZED_COPPER));
/*      */ 
/*      */     
/* 5771 */     WEATHERED_CHISELED_COPPER = register("weathered_chiseled_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(WEATHERED_COPPER));
/*      */ 
/*      */     
/* 5774 */     EXPOSED_CHISELED_COPPER = register("exposed_chiseled_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(EXPOSED_COPPER));
/*      */ 
/*      */     
/* 5777 */     CHISELED_COPPER = register("chiseled_copper", settings -> new OxidizableBlock(Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.copy(COPPER_BLOCK)); } public static final Block WAXED_OXIDIZED_CHISELED_COPPER = register("waxed_oxidized_chiseled_copper", AbstractBlock.Settings.copy(OXIDIZED_CHISELED_COPPER)), WAXED_WEATHERED_CHISELED_COPPER = register("waxed_weathered_chiseled_copper", AbstractBlock.Settings.copy(WEATHERED_CHISELED_COPPER)), WAXED_EXPOSED_CHISELED_COPPER = register("waxed_exposed_chiseled_copper", AbstractBlock.Settings.copy(EXPOSED_CHISELED_COPPER)), WAXED_CHISELED_COPPER = register("waxed_chiseled_copper", AbstractBlock.Settings.copy(CHISELED_COPPER)); public static final Block OXIDIZED_CUT_COPPER_STAIRS; public static final Block WEATHERED_CUT_COPPER_STAIRS;
/*      */   public static final Block EXPOSED_CUT_COPPER_STAIRS;
/*      */   public static final Block CUT_COPPER_STAIRS;
/*      */   public static final Block OXIDIZED_CUT_COPPER_SLAB;
/*      */   public static final Block WEATHERED_CUT_COPPER_SLAB;
/*      */   public static final Block EXPOSED_CUT_COPPER_SLAB;
/*      */   public static final Block CUT_COPPER_SLAB;
/*      */   
/* 5785 */   static { OXIDIZED_CUT_COPPER_STAIRS = register("oxidized_cut_copper_stairs", settings -> new OxidizableStairsBlock(Oxidizable.OxidationLevel.OXIDIZED, OXIDIZED_CUT_COPPER.getDefaultState(), settings), AbstractBlock.Settings.copy(OXIDIZED_CUT_COPPER));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5790 */     WEATHERED_CUT_COPPER_STAIRS = register("weathered_cut_copper_stairs", settings -> new OxidizableStairsBlock(Oxidizable.OxidationLevel.WEATHERED, WEATHERED_CUT_COPPER.getDefaultState(), settings), AbstractBlock.Settings.copy(WEATHERED_COPPER));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5795 */     EXPOSED_CUT_COPPER_STAIRS = register("exposed_cut_copper_stairs", settings -> new OxidizableStairsBlock(Oxidizable.OxidationLevel.EXPOSED, EXPOSED_CUT_COPPER.getDefaultState(), settings), AbstractBlock.Settings.copy(EXPOSED_COPPER));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5800 */     CUT_COPPER_STAIRS = register("cut_copper_stairs", settings -> new OxidizableStairsBlock(Oxidizable.OxidationLevel.UNAFFECTED, CUT_COPPER.getDefaultState(), settings), AbstractBlock.Settings.copy(COPPER_BLOCK));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5805 */     OXIDIZED_CUT_COPPER_SLAB = register("oxidized_cut_copper_slab", settings -> new OxidizableSlabBlock(Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(OXIDIZED_CUT_COPPER));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5810 */     WEATHERED_CUT_COPPER_SLAB = register("weathered_cut_copper_slab", settings -> new OxidizableSlabBlock(Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(WEATHERED_CUT_COPPER));
/*      */ 
/*      */ 
/*      */     
/* 5814 */     EXPOSED_CUT_COPPER_SLAB = register("exposed_cut_copper_slab", settings -> new OxidizableSlabBlock(Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(EXPOSED_CUT_COPPER));
/*      */ 
/*      */     
/* 5817 */     CUT_COPPER_SLAB = register("cut_copper_slab", settings -> new OxidizableSlabBlock(Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.copy(CUT_COPPER)); } public static final Block WAXED_COPPER_BLOCK = register("waxed_copper_block", AbstractBlock.Settings.copy(COPPER_BLOCK)), WAXED_WEATHERED_COPPER = register("waxed_weathered_copper", AbstractBlock.Settings.copy(WEATHERED_COPPER)), WAXED_EXPOSED_COPPER = register("waxed_exposed_copper", AbstractBlock.Settings.copy(EXPOSED_COPPER)), WAXED_OXIDIZED_COPPER = register("waxed_oxidized_copper", AbstractBlock.Settings.copy(OXIDIZED_COPPER)), WAXED_OXIDIZED_CUT_COPPER = register("waxed_oxidized_cut_copper", AbstractBlock.Settings.copy(OXIDIZED_COPPER)), WAXED_WEATHERED_CUT_COPPER = register("waxed_weathered_cut_copper", AbstractBlock.Settings.copy(WEATHERED_COPPER)), WAXED_EXPOSED_CUT_COPPER = register("waxed_exposed_cut_copper", AbstractBlock.Settings.copy(EXPOSED_COPPER)), WAXED_CUT_COPPER = register("waxed_cut_copper", AbstractBlock.Settings.copy(COPPER_BLOCK)), WAXED_OXIDIZED_CUT_COPPER_STAIRS = registerStairsBlock("waxed_oxidized_cut_copper_stairs", WAXED_OXIDIZED_CUT_COPPER), WAXED_WEATHERED_CUT_COPPER_STAIRS = registerStairsBlock("waxed_weathered_cut_copper_stairs", WAXED_WEATHERED_CUT_COPPER), WAXED_EXPOSED_CUT_COPPER_STAIRS = registerStairsBlock("waxed_exposed_cut_copper_stairs", WAXED_EXPOSED_CUT_COPPER), WAXED_CUT_COPPER_STAIRS = registerStairsBlock("waxed_cut_copper_stairs", WAXED_CUT_COPPER), WAXED_OXIDIZED_CUT_COPPER_SLAB = register("waxed_oxidized_cut_copper_slab", SlabBlock::new, AbstractBlock.Settings.copy(WAXED_OXIDIZED_CUT_COPPER).requiresTool()), WAXED_WEATHERED_CUT_COPPER_SLAB = register("waxed_weathered_cut_copper_slab", SlabBlock::new, AbstractBlock.Settings.copy(WAXED_WEATHERED_CUT_COPPER).requiresTool()), WAXED_EXPOSED_CUT_COPPER_SLAB = register("waxed_exposed_cut_copper_slab", SlabBlock::new, AbstractBlock.Settings.copy(WAXED_EXPOSED_CUT_COPPER).requiresTool()), WAXED_CUT_COPPER_SLAB = register("waxed_cut_copper_slab", SlabBlock::new, AbstractBlock.Settings.copy(WAXED_CUT_COPPER).requiresTool());
/*      */   
/*      */   public static final Block COPPER_DOOR;
/*      */   
/*      */   public static final Block EXPOSED_COPPER_DOOR;
/*      */   
/*      */   public static final Block OXIDIZED_COPPER_DOOR;
/*      */   
/*      */   public static final Block WEATHERED_COPPER_DOOR;
/*      */   public static final Block WAXED_COPPER_DOOR;
/*      */   public static final Block WAXED_EXPOSED_COPPER_DOOR;
/*      */   public static final Block WAXED_OXIDIZED_COPPER_DOOR;
/*      */   public static final Block WAXED_WEATHERED_COPPER_DOOR;
/*      */   public static final Block COPPER_TRAPDOOR;
/*      */   public static final Block EXPOSED_COPPER_TRAPDOOR;
/*      */   public static final Block OXIDIZED_COPPER_TRAPDOOR;
/*      */   public static final Block WEATHERED_COPPER_TRAPDOOR;
/*      */   public static final Block WAXED_COPPER_TRAPDOOR;
/*      */   public static final Block WAXED_EXPOSED_COPPER_TRAPDOOR;
/*      */   public static final Block WAXED_OXIDIZED_COPPER_TRAPDOOR;
/*      */   public static final Block WAXED_WEATHERED_COPPER_TRAPDOOR;
/*      */   public static final Block COPPER_GRATE;
/*      */   public static final Block EXPOSED_COPPER_GRATE;
/*      */   public static final Block WEATHERED_COPPER_GRATE;
/*      */   public static final Block OXIDIZED_COPPER_GRATE;
/*      */   
/*      */   static
/*      */   {
/* 5845 */     COPPER_DOOR = register("copper_door", settings -> new OxidizableDoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.create().mapColor(COPPER_BLOCK.getDefaultMapColor()).strength(3.0F, 6.0F).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5850 */     EXPOSED_COPPER_DOOR = register("exposed_copper_door", settings -> new OxidizableDoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(COPPER_DOOR).mapColor(EXPOSED_COPPER.getDefaultMapColor()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5855 */     OXIDIZED_COPPER_DOOR = register("oxidized_copper_door", settings -> new OxidizableDoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(COPPER_DOOR).mapColor(OXIDIZED_COPPER.getDefaultMapColor()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5860 */     WEATHERED_COPPER_DOOR = register("weathered_copper_door", settings -> new OxidizableDoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(COPPER_DOOR).mapColor(WEATHERED_COPPER.getDefaultMapColor()));
/*      */ 
/*      */ 
/*      */     
/* 5864 */     WAXED_COPPER_DOOR = register("waxed_copper_door", settings -> new DoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(COPPER_DOOR));
/*      */ 
/*      */     
/* 5867 */     WAXED_EXPOSED_COPPER_DOOR = register("waxed_exposed_copper_door", settings -> new DoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(EXPOSED_COPPER_DOOR));
/*      */ 
/*      */     
/* 5870 */     WAXED_OXIDIZED_COPPER_DOOR = register("waxed_oxidized_copper_door", settings -> new DoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(OXIDIZED_COPPER_DOOR));
/*      */ 
/*      */     
/* 5873 */     WAXED_WEATHERED_COPPER_DOOR = register("waxed_weathered_copper_door", settings -> new DoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(WEATHERED_COPPER_DOOR));
/*      */ 
/*      */ 
/*      */     
/* 5877 */     COPPER_TRAPDOOR = register("copper_trapdoor", settings -> new OxidizableTrapdoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.create().mapColor(COPPER_BLOCK.getDefaultMapColor()).strength(3.0F, 6.0F).requiresTool().nonOpaque().allowsSpawning(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5882 */     EXPOSED_COPPER_TRAPDOOR = register("exposed_copper_trapdoor", settings -> new OxidizableTrapdoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(COPPER_TRAPDOOR).mapColor(EXPOSED_COPPER.getDefaultMapColor()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5887 */     OXIDIZED_COPPER_TRAPDOOR = register("oxidized_copper_trapdoor", settings -> new OxidizableTrapdoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(COPPER_TRAPDOOR).mapColor(OXIDIZED_COPPER.getDefaultMapColor()));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5892 */     WEATHERED_COPPER_TRAPDOOR = register("weathered_copper_trapdoor", settings -> new OxidizableTrapdoorBlock(BlockSetType.COPPER, Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(COPPER_TRAPDOOR).mapColor(WEATHERED_COPPER.getDefaultMapColor()));
/*      */ 
/*      */ 
/*      */     
/* 5896 */     WAXED_COPPER_TRAPDOOR = register("waxed_copper_trapdoor", settings -> new TrapdoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(COPPER_TRAPDOOR));
/*      */ 
/*      */     
/* 5899 */     WAXED_EXPOSED_COPPER_TRAPDOOR = register("waxed_exposed_copper_trapdoor", settings -> new TrapdoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(EXPOSED_COPPER_TRAPDOOR));
/*      */ 
/*      */     
/* 5902 */     WAXED_OXIDIZED_COPPER_TRAPDOOR = register("waxed_oxidized_copper_trapdoor", settings -> new TrapdoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(OXIDIZED_COPPER_TRAPDOOR));
/*      */ 
/*      */     
/* 5905 */     WAXED_WEATHERED_COPPER_TRAPDOOR = register("waxed_weathered_copper_trapdoor", settings -> new TrapdoorBlock(BlockSetType.COPPER, settings), AbstractBlock.Settings.copy(WEATHERED_COPPER_TRAPDOOR));
/*      */ 
/*      */ 
/*      */     
/* 5909 */     COPPER_GRATE = register("copper_grate", settings -> new OxidizableGrateBlock(Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.create().strength(3.0F, 6.0F).sounds(BlockSoundGroup.COPPER_GRATE).mapColor(MapColor.ORANGE).nonOpaque().requiresTool().allowsSpawning(Blocks::never).solidBlock(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5923 */     EXPOSED_COPPER_GRATE = register("exposed_copper_grate", settings -> new OxidizableGrateBlock(Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(COPPER_GRATE).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5928 */     WEATHERED_COPPER_GRATE = register("weathered_copper_grate", settings -> new OxidizableGrateBlock(Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(COPPER_GRATE).mapColor(MapColor.DARK_AQUA));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5933 */     OXIDIZED_COPPER_GRATE = register("oxidized_copper_grate", settings -> new OxidizableGrateBlock(Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(COPPER_GRATE).mapColor(MapColor.TEAL)); } public static final Block WAXED_COPPER_GRATE = register("waxed_copper_grate", GrateBlock::new, AbstractBlock.Settings.copy(COPPER_GRATE)), WAXED_EXPOSED_COPPER_GRATE = register("waxed_exposed_copper_grate", GrateBlock::new, AbstractBlock.Settings.copy(EXPOSED_COPPER_GRATE)), WAXED_WEATHERED_COPPER_GRATE = register("waxed_weathered_copper_grate", GrateBlock::new, AbstractBlock.Settings.copy(WEATHERED_COPPER_GRATE)), WAXED_OXIDIZED_COPPER_GRATE = register("waxed_oxidized_copper_grate", GrateBlock::new, AbstractBlock.Settings.copy(OXIDIZED_COPPER_GRATE));
/*      */ 
/*      */   
/*      */   public static final Block COPPER_BULB;
/*      */ 
/*      */   
/*      */   public static final Block EXPOSED_COPPER_BULB;
/*      */   
/*      */   public static final Block WEATHERED_COPPER_BULB;
/*      */   
/*      */   public static final Block OXIDIZED_COPPER_BULB;
/*      */ 
/*      */   
/*      */   static
/*      */   {
/* 5948 */     COPPER_BULB = register("copper_bulb", settings -> new OxidizableBulbBlock(Oxidizable.OxidationLevel.UNAFFECTED, settings), AbstractBlock.Settings.create().mapColor(COPPER_BLOCK.getDefaultMapColor()).strength(3.0F, 6.0F).sounds(BlockSoundGroup.COPPER_BULB).requiresTool().solidBlock(Blocks::never).luminance(createLightLevelFromLitBlockState(15)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5959 */     EXPOSED_COPPER_BULB = register("exposed_copper_bulb", settings -> new OxidizableBulbBlock(Oxidizable.OxidationLevel.EXPOSED, settings), AbstractBlock.Settings.copy(COPPER_BULB).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).luminance(createLightLevelFromLitBlockState(12)));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5964 */     WEATHERED_COPPER_BULB = register("weathered_copper_bulb", settings -> new OxidizableBulbBlock(Oxidizable.OxidationLevel.WEATHERED, settings), AbstractBlock.Settings.copy(COPPER_BULB).mapColor(MapColor.DARK_AQUA).luminance(createLightLevelFromLitBlockState(8)));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 5969 */     OXIDIZED_COPPER_BULB = register("oxidized_copper_bulb", settings -> new OxidizableBulbBlock(Oxidizable.OxidationLevel.OXIDIZED, settings), AbstractBlock.Settings.copy(COPPER_BULB).mapColor(MapColor.TEAL).luminance(createLightLevelFromLitBlockState(4))); } public static final Block WAXED_COPPER_BULB = register("waxed_copper_bulb", BulbBlock::new, AbstractBlock.Settings.copy(COPPER_BULB)), WAXED_EXPOSED_COPPER_BULB = register("waxed_exposed_copper_bulb", BulbBlock::new, AbstractBlock.Settings.copy(EXPOSED_COPPER_BULB)), WAXED_WEATHERED_COPPER_BULB = register("waxed_weathered_copper_bulb", BulbBlock::new, AbstractBlock.Settings.copy(WEATHERED_COPPER_BULB)), WAXED_OXIDIZED_COPPER_BULB = register("waxed_oxidized_copper_bulb", BulbBlock::new, AbstractBlock.Settings.copy(OXIDIZED_COPPER_BULB)), LIGHTNING_ROD = register("lightning_rod", LightningRodBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).solid().requiresTool().strength(3.0F, 6.0F).sounds(BlockSoundGroup.COPPER).nonOpaque()), POINTED_DRIPSTONE = register("pointed_dripstone", PointedDripstoneBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BROWN).solid().instrument(NoteBlockInstrument.BASEDRUM).nonOpaque().sounds(BlockSoundGroup.POINTED_DRIPSTONE).ticksRandomly().strength(1.5F, 3.0F).dynamicBounds().offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never)), DRIPSTONE_BLOCK = register("dripstone_block", AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASEDRUM).sounds(BlockSoundGroup.DRIPSTONE_BLOCK).requiresTool().strength(1.5F, 1.0F)), CAVE_VINES = register("cave_vines", CaveVinesHeadBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).ticksRandomly().noCollision().luminance(CaveVines.getLuminanceSupplier(14)).breakInstantly().sounds(BlockSoundGroup.CAVE_VINES).pistonBehavior(PistonBehavior.DESTROY)), CAVE_VINES_PLANT = register("cave_vines_plant", CaveVinesBodyBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().luminance(CaveVines.getLuminanceSupplier(14)).breakInstantly().sounds(BlockSoundGroup.CAVE_VINES).pistonBehavior(PistonBehavior.DESTROY)), SPORE_BLOSSOM = register("spore_blossom", SporeBlossomBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).breakInstantly().noCollision().sounds(BlockSoundGroup.SPORE_BLOSSOM).pistonBehavior(PistonBehavior.DESTROY)), AZALEA = register("azalea", AzaleaBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).notSolid().breakInstantly().sounds(BlockSoundGroup.AZALEA).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)), FLOWERING_AZALEA = register("flowering_azalea", AzaleaBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).notSolid().breakInstantly().sounds(BlockSoundGroup.FLOWERING_AZALEA).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)), MOSS_CARPET = register("moss_carpet", CarpetBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.GREEN).strength(0.1F).sounds(BlockSoundGroup.MOSS_CARPET).pistonBehavior(PistonBehavior.DESTROY)), PINK_PETALS = register("pink_petals", FlowerbedBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().sounds(BlockSoundGroup.FLOWERBED).pistonBehavior(PistonBehavior.DESTROY)), WILDFLOWERS = register("wildflowers", FlowerbedBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().sounds(BlockSoundGroup.FLOWERBED).pistonBehavior(PistonBehavior.DESTROY)), LEAF_LITTER = register("leaf_litter", LeafLitterBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.BROWN).replaceable().noCollision().sounds(BlockSoundGroup.LEAF_LITTER).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block MOSS_BLOCK;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 6092 */   public static final Block BIG_DRIPLEAF = register("big_dripleaf", BigDripleafBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).notSolid().strength(0.1F).sounds(BlockSoundGroup.BIG_DRIPLEAF).pistonBehavior(PistonBehavior.DESTROY)), BIG_DRIPLEAF_STEM = register("big_dripleaf_stem", BigDripleafStemBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().strength(0.1F).sounds(BlockSoundGroup.BIG_DRIPLEAF).pistonBehavior(PistonBehavior.DESTROY)), SMALL_DRIPLEAF = register("small_dripleaf", SmallDripleafBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().breakInstantly().sounds(BlockSoundGroup.SMALL_DRIPLEAF).offset(AbstractBlock.OffsetType.XYZ).pistonBehavior(PistonBehavior.DESTROY)), HANGING_ROOTS = register("hanging_roots", HangingRootsBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).replaceable().noCollision().breakInstantly().sounds(BlockSoundGroup.HANGING_ROOTS).offset(AbstractBlock.OffsetType.XZ).burnable().pistonBehavior(PistonBehavior.DESTROY)), ROOTED_DIRT = register("rooted_dirt", RootedDirtBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).strength(0.5F).sounds(BlockSoundGroup.ROOTED_DIRT)), MUD = register("mud", MudBlock::new, AbstractBlock.Settings.copyShallow(DIRT).mapColor(MapColor.TERRACOTTA_CYAN).allowsSpawning(Blocks::always).solidBlock(Blocks::always).blockVision(Blocks::always).suffocates(Blocks::always).sounds(BlockSoundGroup.MUD)), DEEPSLATE = register("deepslate", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DEEPSLATE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(3.0F, 6.0F).sounds(BlockSoundGroup.DEEPSLATE)), COBBLED_DEEPSLATE = register("cobbled_deepslate", AbstractBlock.Settings.copyShallow(DEEPSLATE).strength(3.5F, 6.0F)), COBBLED_DEEPSLATE_STAIRS = registerOldStairsBlock("cobbled_deepslate_stairs", COBBLED_DEEPSLATE), COBBLED_DEEPSLATE_SLAB = register("cobbled_deepslate_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(COBBLED_DEEPSLATE)), COBBLED_DEEPSLATE_WALL = register("cobbled_deepslate_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(COBBLED_DEEPSLATE).solid()), POLISHED_DEEPSLATE = register("polished_deepslate", AbstractBlock.Settings.copyShallow(COBBLED_DEEPSLATE).sounds(BlockSoundGroup.POLISHED_DEEPSLATE)), POLISHED_DEEPSLATE_STAIRS = registerOldStairsBlock("polished_deepslate_stairs", POLISHED_DEEPSLATE), POLISHED_DEEPSLATE_SLAB = register("polished_deepslate_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_DEEPSLATE)), POLISHED_DEEPSLATE_WALL = register("polished_deepslate_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(POLISHED_DEEPSLATE).solid()), DEEPSLATE_TILES = register("deepslate_tiles", AbstractBlock.Settings.copyShallow(COBBLED_DEEPSLATE).sounds(BlockSoundGroup.DEEPSLATE_TILES)), DEEPSLATE_TILE_STAIRS = registerOldStairsBlock("deepslate_tile_stairs", DEEPSLATE_TILES), DEEPSLATE_TILE_SLAB = register("deepslate_tile_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(DEEPSLATE_TILES)), DEEPSLATE_TILE_WALL = register("deepslate_tile_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(DEEPSLATE_TILES).solid()), DEEPSLATE_BRICKS = register("deepslate_bricks", AbstractBlock.Settings.copyShallow(COBBLED_DEEPSLATE).sounds(BlockSoundGroup.DEEPSLATE_BRICKS)), DEEPSLATE_BRICK_STAIRS = registerOldStairsBlock("deepslate_brick_stairs", DEEPSLATE_BRICKS), DEEPSLATE_BRICK_SLAB = register("deepslate_brick_slab", SlabBlock::new, AbstractBlock.Settings.copyShallow(DEEPSLATE_BRICKS)), DEEPSLATE_BRICK_WALL = register("deepslate_brick_wall", WallBlock::new, AbstractBlock.Settings.copyShallow(DEEPSLATE_BRICKS).solid()), CHISELED_DEEPSLATE = register("chiseled_deepslate", AbstractBlock.Settings.copyShallow(COBBLED_DEEPSLATE).sounds(BlockSoundGroup.DEEPSLATE_BRICKS)), CRACKED_DEEPSLATE_BRICKS = register("cracked_deepslate_bricks", AbstractBlock.Settings.copyShallow(DEEPSLATE_BRICKS)), CRACKED_DEEPSLATE_TILES = register("cracked_deepslate_tiles", AbstractBlock.Settings.copyShallow(DEEPSLATE_TILES)); public static final Block INFESTED_DEEPSLATE; static { MOSS_BLOCK = register("moss_block", settings -> new MossBlock(UndergroundConfiguredFeatures.MOSS_PATCH_BONEMEAL, settings), AbstractBlock.Settings.create().mapColor(MapColor.GREEN).strength(0.1F).sounds(BlockSoundGroup.MOSS_BLOCK).pistonBehavior(PistonBehavior.DESTROY)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 6196 */   public static final Block SMOOTH_BASALT = register("smooth_basalt", AbstractBlock.Settings.copyShallow(BASALT)), RAW_IRON_BLOCK = register("raw_iron_block", AbstractBlock.Settings.create().mapColor(MapColor.RAW_IRON_PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(5.0F, 6.0F)), RAW_COPPER_BLOCK = register("raw_copper_block", AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(5.0F, 6.0F)), RAW_GOLD_BLOCK = register("raw_gold_block", AbstractBlock.Settings.create().mapColor(MapColor.GOLD).instrument(NoteBlockInstrument.BASEDRUM).requiresTool().strength(5.0F, 6.0F)); public static final Block POTTED_AZALEA_BUSH; public static final Block POTTED_FLOWERING_AZALEA_BUSH; static { INFESTED_DEEPSLATE = register("infested_deepslate", settings -> new RotatedInfestedBlock(DEEPSLATE, settings), AbstractBlock.Settings.create().mapColor(MapColor.DEEPSLATE_GRAY).sounds(BlockSoundGroup.DEEPSLATE)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 6210 */     POTTED_AZALEA_BUSH = register("potted_azalea_bush", settings -> new FlowerPotBlock(AZALEA, settings), createFlowerPotSettings());
/*      */     
/* 6212 */     POTTED_FLOWERING_AZALEA_BUSH = register("potted_flowering_azalea_bush", settings -> new FlowerPotBlock(FLOWERING_AZALEA, settings), createFlowerPotSettings());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 6217 */   public static final Block OCHRE_FROGLIGHT = register("ochre_froglight", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).strength(0.3F).luminance(state -> 15).sounds(BlockSoundGroup.FROGLIGHT));
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 6222 */   public static final Block VERDANT_FROGLIGHT = register("verdant_froglight", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LICHEN_GREEN).strength(0.3F).luminance(state -> 15).sounds(BlockSoundGroup.FROGLIGHT));
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 6227 */   public static final Block PEARLESCENT_FROGLIGHT = register("pearlescent_froglight", PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.PINK).strength(0.3F).luminance(state -> 15).sounds(BlockSoundGroup.FROGLIGHT)), FROGSPAWN = register("frogspawn", FrogspawnBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.WATER_BLUE).breakInstantly().nonOpaque().noCollision().sounds(BlockSoundGroup.FROGSPAWN).pistonBehavior(PistonBehavior.DESTROY)), REINFORCED_DEEPSLATE = register("reinforced_deepslate", AbstractBlock.Settings.create().mapColor(MapColor.DEEPSLATE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).sounds(BlockSoundGroup.DEEPSLATE).strength(55.0F, 1200.0F)), DECORATED_POT = register("decorated_pot", DecoratedPotBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_RED).strength(0.0F, 0.0F).pistonBehavior(PistonBehavior.DESTROY).nonOpaque()), CRAFTER = register("crafter", CrafterBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).strength(1.5F, 3.5F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block TRIAL_SPAWNER;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block VAULT;
/*      */ 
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
/* 6260 */     TRIAL_SPAWNER = register("trial_spawner", TrialSpawnerBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).luminance(state -> ((TrialSpawnerState)state.get((Property)TrialSpawnerBlock.TRIAL_SPAWNER_STATE)).getLuminance()).strength(50.0F).sounds(BlockSoundGroup.TRIAL_SPAWNER).blockVision(Blocks::never).nonOpaque());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 6274 */     VAULT = register("vault", VaultBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.BASEDRUM).nonOpaque().sounds(BlockSoundGroup.VAULT).luminance(state -> ((VaultState)state.get(VaultBlock.VAULT_STATE)).getLuminance()).strength(50.0F).blockVision(Blocks::never)); } public static final Block HEAVY_CORE = register("heavy_core", HeavyCoreBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.IRON_GRAY).instrument(NoteBlockInstrument.SNARE).sounds(BlockSoundGroup.HEAVY_CORE).strength(10.0F).pistonBehavior(PistonBehavior.NORMAL).resistance(1200.0F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final Block PALE_MOSS_BLOCK;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 6291 */   public static final Block PALE_MOSS_CARPET = register("pale_moss_carpet", PaleMossCarpetBlock::new, AbstractBlock.Settings.create().burnable().mapColor(PALE_MOSS_BLOCK.getDefaultMapColor()).strength(0.1F).sounds(BlockSoundGroup.MOSS_CARPET).pistonBehavior(PistonBehavior.DESTROY)), PALE_HANGING_MOSS = register("pale_hanging_moss", HangingMossBlock::new, AbstractBlock.Settings.create().burnable().mapColor(PALE_MOSS_BLOCK.getDefaultMapColor()).noCollision().sounds(BlockSoundGroup.MOSS_CARPET).pistonBehavior(PistonBehavior.DESTROY)); public static final Block OPEN_EYEBLOSSOM; public static final Block CLOSED_EYEBLOSSOM; public static final Block POTTED_OPEN_EYEBLOSSOM; public static final Block POTTED_CLOSED_EYEBLOSSOM; static { PALE_MOSS_BLOCK = register("pale_moss_block", settings -> new MossBlock(VegetationConfiguredFeatures.PALE_MOSS_PATCH_BONEMEAL, settings), AbstractBlock.Settings.create().burnable().mapColor(MapColor.LIGHT_GRAY).strength(0.1F).sounds(BlockSoundGroup.MOSS_BLOCK).pistonBehavior(PistonBehavior.DESTROY)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static {
/* 6321 */     OPEN_EYEBLOSSOM = register("open_eyeblossom", settings -> new EyeblossomBlock(EyeblossomBlock.EyeblossomState.OPEN, settings), AbstractBlock.Settings.create().mapColor(CREAKING_HEART.getDefaultMapColor()).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY).ticksRandomly());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 6333 */     CLOSED_EYEBLOSSOM = register("closed_eyeblossom", settings -> new EyeblossomBlock(EyeblossomBlock.EyeblossomState.CLOSED, settings), AbstractBlock.Settings.create().mapColor(PALE_OAK_LEAVES.getDefaultMapColor()).noCollision().breakInstantly().sounds(BlockSoundGroup.GRASS).offset(AbstractBlock.OffsetType.XZ).pistonBehavior(PistonBehavior.DESTROY).ticksRandomly());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 6344 */     POTTED_OPEN_EYEBLOSSOM = register("potted_open_eyeblossom", settings -> new FlowerPotBlock(OPEN_EYEBLOSSOM, settings), createFlowerPotSettings().ticksRandomly());
/*      */ 
/*      */     
/* 6347 */     POTTED_CLOSED_EYEBLOSSOM = register("potted_closed_eyeblossom", settings -> new FlowerPotBlock(CLOSED_EYEBLOSSOM, settings), createFlowerPotSettings().ticksRandomly());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 6355 */   public static final Block FIREFLY_BUSH = register("firefly_bush", FireflyBushBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).burnable().luminance(state -> 2).noCollision().breakInstantly().sounds(BlockSoundGroup.SWEET_BERRY_BUSH).pistonBehavior(PistonBehavior.DESTROY));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ToIntFunction<BlockState> createLightLevelFromLitBlockState(int litLevel) {
/* 6363 */     return state -> ((Boolean)state.get((Property)Properties.LIT)).booleanValue() ? i : 0;
/*      */   }
/*      */   
/*      */   private static Function<BlockState, MapColor> createMapColorFromWaterloggedBlockState(MapColor mapColor) {
/* 6367 */     return state -> ((Boolean)state.get((Property)Properties.WATERLOGGED)).booleanValue() ? MapColor.WATER_BLUE : mapColor;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Boolean never(BlockState state, BlockView world, BlockPos pos, EntityType<?> type) {
/* 6375 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Boolean always(BlockState state, BlockView world, BlockPos pos, EntityType<?> type) {
/* 6383 */     return Boolean.valueOf(true);
/*      */   }
/*      */   
/*      */   public static Boolean canSpawnOnLeaves(BlockState state, BlockView world, BlockPos pos, EntityType<?> type) {
/* 6387 */     return Boolean.valueOf((type == EntityType.OCELOT || type == EntityType.PARROT));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static Block registerBedBlock(String id, DyeColor color) {
/* 6395 */     return register(id, settings -> new BedBlock(dyeColor, settings), AbstractBlock.Settings.create().mapColor(state -> (state.get((Property)BedBlock.PART) == BedPart.FOOT) ? dyeColor.getMapColor() : MapColor.WHITE_GRAY).sounds(BlockSoundGroup.WOOD).strength(0.2F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AbstractBlock.Settings createLogSettings(MapColor topMapColor, MapColor sideMapColor, BlockSoundGroup sounds) {
/* 6406 */     return AbstractBlock.Settings.create().mapColor(state -> (state.get((Property)PillarBlock.AXIS) == Direction.Axis.Y) ? mapColor : mapColor2).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(sounds).burnable();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AbstractBlock.Settings createNetherStemSettings(MapColor mapColor) {
/* 6414 */     return AbstractBlock.Settings.create().mapColor(state -> mapColor).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.NETHER_STEM);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean always(BlockState state, BlockView world, BlockPos pos) {
/* 6422 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean never(BlockState state, BlockView world, BlockPos pos) {
/* 6430 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static Block registerStainedGlassBlock(String id, DyeColor color) {
/* 6436 */     return register(id, settings -> new StainedGlassBlock(dyeColor, settings), AbstractBlock.Settings.create().mapColor(color).instrument(NoteBlockInstrument.HAT).strength(0.3F).sounds(BlockSoundGroup.GLASS).nonOpaque().allowsSpawning(Blocks::never).solidBlock(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AbstractBlock.Settings createLeavesSettings(BlockSoundGroup sounds) {
/* 6451 */     return AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).strength(0.2F).ticksRandomly().sounds(sounds).nonOpaque().allowsSpawning(Blocks::canSpawnOnLeaves).suffocates(Blocks::never).blockVision(Blocks::never).burnable().pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AbstractBlock.Settings createShulkerBoxSettings(MapColor mapColor) {
/* 6466 */     return AbstractBlock.Settings.create().mapColor(mapColor).solid().strength(2.0F).dynamicBounds().nonOpaque().suffocates(SHULKER_BOX_SUFFOCATES_PREDICATE).blockVision(SHULKER_BOX_SUFFOCATES_PREDICATE).pistonBehavior(PistonBehavior.DESTROY);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AbstractBlock.Settings createPistonSettings() {
/* 6478 */     return AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).strength(1.5F).solidBlock(Blocks::never).suffocates(PISTON_SUFFOCATES_PREDICATE).blockVision(PISTON_SUFFOCATES_PREDICATE).pistonBehavior(PistonBehavior.BLOCK);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AbstractBlock.Settings createButtonSettings() {
/* 6488 */     return AbstractBlock.Settings.create().noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY);
/*      */   }
/*      */   
/*      */   public static AbstractBlock.Settings createFlowerPotSettings() {
/* 6492 */     return AbstractBlock.Settings.create().breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY);
/*      */   }
/*      */   
/*      */   private static AbstractBlock.Settings createCandleSettings(MapColor mapColor) {
/* 6496 */     return AbstractBlock.Settings.create().mapColor(mapColor).nonOpaque().strength(0.1F).sounds(BlockSoundGroup.CANDLE).luminance(CandleBlock.STATE_TO_LUMINANCE).pistonBehavior(PistonBehavior.DESTROY);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   private static Block registerOldStairsBlock(String id, Block base) {
/* 6507 */     return register(id, settings -> new StairsBlock(block.getDefaultState(), settings), AbstractBlock.Settings.copyShallow(base));
/*      */   }
/*      */   
/*      */   private static Block registerStairsBlock(String id, Block base) {
/* 6511 */     return register(id, settings -> new StairsBlock(block.getDefaultState(), settings), AbstractBlock.Settings.copy(base));
/*      */   }
/*      */   
/*      */   private static AbstractBlock.Settings copyLootTable(Block block, boolean copyTranslationKey) {
/* 6515 */     AbstractBlock.Settings settings = block.getSettings();
/* 6516 */     AbstractBlock.Settings settings2 = AbstractBlock.Settings.create().lootTable(block.getLootTableKey());
/* 6517 */     if (copyTranslationKey) {
/* 6518 */       settings2 = settings2.overrideTranslationKey(block.getTranslationKey());
/*      */     }
/*      */     
/* 6521 */     return settings2;
/*      */   }
/*      */   
/*      */   public static Block register(RegistryKey<Block> key, Function<AbstractBlock.Settings, Block> factory, AbstractBlock.Settings settings) {
/* 6525 */     Block block = factory.apply(settings.registryKey(key));
/* 6526 */     return (Block)Registry.register((Registry)Registries.BLOCK, key, block);
/*      */   }
/*      */   
/*      */   public static Block register(RegistryKey<Block> key, AbstractBlock.Settings settings) {
/* 6530 */     return register(key, Block::new, settings);
/*      */   }
/*      */   
/*      */   private static RegistryKey<Block> keyOf(String id) {
/* 6534 */     return RegistryKey.of(RegistryKeys.BLOCK, Identifier.ofVanilla(id));
/*      */   }
/*      */   
/*      */   private static Block register(String id, Function<AbstractBlock.Settings, Block> factory, AbstractBlock.Settings settings) {
/* 6538 */     return register(keyOf(id), factory, settings);
/*      */   }
/*      */   
/*      */   private static Block register(String id, AbstractBlock.Settings settings) {
/* 6542 */     return register(id, Block::new, settings);
/*      */   }
/*      */   
/*      */   static {
/* 6546 */     for (Block block : Registries.BLOCK) {
/* 6547 */       for (UnmodifiableIterator<BlockState> unmodifiableIterator = block.getStateManager().getStates().iterator(); unmodifiableIterator.hasNext(); ) { BlockState blockState = unmodifiableIterator.next();
/* 6548 */         Block.STATE_IDS.add(blockState);
/* 6549 */         blockState.initShapeCache(); }
/*      */     
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Blocks.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */