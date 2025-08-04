/*     */ package net.minecraft.structure.processor;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.BulbBlock;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.block.PaneBlock;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.rule.AlwaysTruePosRuleTest;
/*     */ import net.minecraft.structure.rule.AlwaysTrueRuleTest;
/*     */ import net.minecraft.structure.rule.AxisAlignedLinearPosRuleTest;
/*     */ import net.minecraft.structure.rule.BlockMatchRuleTest;
/*     */ import net.minecraft.structure.rule.BlockStateMatchRuleTest;
/*     */ import net.minecraft.structure.rule.PosRuleTest;
/*     */ import net.minecraft.structure.rule.RandomBlockMatchRuleTest;
/*     */ import net.minecraft.structure.rule.RuleTest;
/*     */ import net.minecraft.structure.rule.TagMatchRuleTest;
/*     */ import net.minecraft.structure.rule.blockentity.AppendLootRuleBlockEntityModifier;
/*     */ import net.minecraft.structure.rule.blockentity.RuleBlockEntityModifier;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructureProcessorLists
/*     */ {
/*     */   public static final RegistryKey<StructureProcessorList> EMPTY = of("empty");
/*     */   public static final RegistryKey<StructureProcessorList> ZOMBIE_PLAINS = of("zombie_plains");
/*     */   public static final RegistryKey<StructureProcessorList> ZOMBIE_SAVANNA = of("zombie_savanna");
/*     */   public static final RegistryKey<StructureProcessorList> ZOMBIE_SNOWY = of("zombie_snowy");
/*     */   public static final RegistryKey<StructureProcessorList> ZOMBIE_TAIGA = of("zombie_taiga");
/*     */   public static final RegistryKey<StructureProcessorList> ZOMBIE_DESERT = of("zombie_desert");
/*     */   public static final RegistryKey<StructureProcessorList> MOSSIFY_10_PERCENT = of("mossify_10_percent");
/*     */   public static final RegistryKey<StructureProcessorList> MOSSIFY_20_PERCENT = of("mossify_20_percent");
/*     */   public static final RegistryKey<StructureProcessorList> MOSSIFY_70_PERCENT = of("mossify_70_percent");
/*     */   public static final RegistryKey<StructureProcessorList> STREET_PLAINS = of("street_plains");
/*     */   public static final RegistryKey<StructureProcessorList> STREET_SAVANNA = of("street_savanna");
/*     */   public static final RegistryKey<StructureProcessorList> STREET_SNOWY_OR_TAIGA = of("street_snowy_or_taiga");
/*     */   public static final RegistryKey<StructureProcessorList> FARM_PLAINS = of("farm_plains");
/*     */   public static final RegistryKey<StructureProcessorList> FARM_SAVANNA = of("farm_savanna");
/*     */   public static final RegistryKey<StructureProcessorList> FARM_SNOWY = of("farm_snowy");
/*     */   public static final RegistryKey<StructureProcessorList> FARM_TAIGA = of("farm_taiga");
/*     */   public static final RegistryKey<StructureProcessorList> FARM_DESERT = of("farm_desert");
/*     */   public static final RegistryKey<StructureProcessorList> OUTPOST_ROT = of("outpost_rot");
/*     */   public static final RegistryKey<StructureProcessorList> BOTTOM_RAMPART = of("bottom_rampart");
/*     */   public static final RegistryKey<StructureProcessorList> TREASURE_ROOMS = of("treasure_rooms");
/*     */   
/*     */   private static RegistryKey<StructureProcessorList> of(String id) {
/*  72 */     return RegistryKey.of(RegistryKeys.PROCESSOR_LIST, Identifier.ofVanilla(id));
/*     */   }
/*     */   public static final RegistryKey<StructureProcessorList> HOUSING = of("housing"); public static final RegistryKey<StructureProcessorList> SIDE_WALL_DEGRADATION = of("side_wall_degradation"); public static final RegistryKey<StructureProcessorList> STABLE_DEGRADATION = of("stable_degradation"); public static final RegistryKey<StructureProcessorList> BASTION_GENERIC_DEGRADATION = of("bastion_generic_degradation"); public static final RegistryKey<StructureProcessorList> RAMPART_DEGRADATION = of("rampart_degradation"); public static final RegistryKey<StructureProcessorList> ENTRANCE_REPLACEMENT = of("entrance_replacement"); public static final RegistryKey<StructureProcessorList> BRIDGE = of("bridge"); public static final RegistryKey<StructureProcessorList> ROOF = of("roof"); public static final RegistryKey<StructureProcessorList> HIGH_WALL = of("high_wall"); public static final RegistryKey<StructureProcessorList> HIGH_RAMPART = of("high_rampart"); public static final RegistryKey<StructureProcessorList> FOSSIL_ROT = of("fossil_rot"); public static final RegistryKey<StructureProcessorList> FOSSIL_COAL = of("fossil_coal"); public static final RegistryKey<StructureProcessorList> FOSSIL_DIAMONDS = of("fossil_diamonds"); public static final RegistryKey<StructureProcessorList> ANCIENT_CITY_START_DEGRADATION = of("ancient_city_start_degradation"); public static final RegistryKey<StructureProcessorList> ANCIENT_CITY_GENERIC_DEGRADATION = of("ancient_city_generic_degradation"); public static final RegistryKey<StructureProcessorList> ANCIENT_CITY_WALLS_DEGRADATION = of("ancient_city_walls_degradation"); public static final RegistryKey<StructureProcessorList> TRAIL_RUINS_HOUSES_ARCHAEOLOGY = of("trail_ruins_houses_archaeology"); public static final RegistryKey<StructureProcessorList> TRAIL_RUINS_ROADS_ARCHAEOLOGY = of("trail_ruins_roads_archaeology"); public static final RegistryKey<StructureProcessorList> TRAIL_RUINS_TOWER_TOP_ARCHAEOLOGY = of("trail_ruins_tower_top_archaeology");
/*     */   public static final RegistryKey<StructureProcessorList> TRIAL_CHAMBERS_COPPER_BULB_DEGRADATION = of("trial_chambers_copper_bulb_degradation");
/*     */   
/*     */   private static void register(Registerable<StructureProcessorList> processorListRegisterable, RegistryKey<StructureProcessorList> key, List<StructureProcessor> processors) {
/*  78 */     processorListRegisterable.register(key, new StructureProcessorList(processors));
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<StructureProcessorList> processorListRegisterable) {
/*  82 */     RegistryEntryLookup<Block> registryEntryLookup = processorListRegisterable.getRegistryLookup(RegistryKeys.BLOCK);
/*     */     
/*  84 */     StructureProcessorRule structureProcessorRule = new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.BLACKSTONE, 0.01F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.GILDED_BLACKSTONE.getDefaultState());
/*     */ 
/*     */     
/*  87 */     StructureProcessorRule structureProcessorRule2 = new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GILDED_BLACKSTONE, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.BLACKSTONE.getDefaultState());
/*     */     
/*  89 */     register(processorListRegisterable, EMPTY, (List<StructureProcessor>)ImmutableList.of());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     register(processorListRegisterable, ZOMBIE_PLAINS, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.COBBLESTONE, 0.8F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MOSSY_COBBLESTONE
/*     */                 
/*  97 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new TagMatchRuleTest(BlockTags.DOORS), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/*  99 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 100 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.WALL_TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 101 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.COBBLESTONE, 0.07F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 102 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.MOSSY_COBBLESTONE, 0.07F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 103 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHITE_TERRACOTTA, 0.07F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 104 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.OAK_LOG, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 105 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.OAK_PLANKS, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 106 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.OAK_STAIRS, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 107 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.STRIPPED_OAK_LOG, 0.02F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 108 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GLASS_PANE, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 109 */                 .getDefaultState()), (Object[])new StructureProcessorRule[] { new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */                     
/* 111 */                     .getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 116 */                     .getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CARROTS
/*     */ 
/*     */ 
/*     */                   
/* 120 */                   .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.POTATOES
/* 121 */                   .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.BEETROOTS
/* 122 */                   .getDefaultState()) }))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     register(processorListRegisterable, ZOMBIE_SAVANNA, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new TagMatchRuleTest(BlockTags.DOORS), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 133 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 134 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.WALL_TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 135 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.ACACIA_PLANKS, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 136 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.ACACIA_STAIRS, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 137 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.ACACIA_LOG, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 138 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.ACACIA_WOOD, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 139 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.ORANGE_TERRACOTTA, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 140 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.YELLOW_TERRACOTTA, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 141 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.RED_TERRACOTTA, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 142 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GLASS_PANE, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 143 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */                   
/* 145 */                   .getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), (Object[])new StructureProcessorRule[] { new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 150 */                     .getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MELON_STEM
/*     */ 
/*     */ 
/*     */                   
/* 154 */                   .getDefaultState()) }))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 164 */     register(processorListRegisterable, ZOMBIE_SNOWY, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new TagMatchRuleTest(BlockTags.DOORS), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 165 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 166 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.WALL_TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 167 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.LANTERN), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 168 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SPRUCE_PLANKS, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 169 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SPRUCE_SLAB, 0.4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 170 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.STRIPPED_SPRUCE_LOG, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 171 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.STRIPPED_SPRUCE_WOOD, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 172 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GLASS_PANE, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 173 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */                   
/* 175 */                   .getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 180 */                   .getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CARROTS
/*     */ 
/*     */ 
/*     */                 
/* 184 */                 .getDefaultState()), (Object[])new StructureProcessorRule[] { new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.8F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.POTATOES
/* 185 */                   .getDefaultState()) }))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 195 */     register(processorListRegisterable, ZOMBIE_TAIGA, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.COBBLESTONE, 0.8F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MOSSY_COBBLESTONE
/*     */                 
/* 197 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new TagMatchRuleTest(BlockTags.DOORS), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 199 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 200 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.WALL_TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 201 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.CAMPFIRE), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)Blocks.CAMPFIRE
/*     */                 
/* 203 */                 .getDefaultState().with((Property)CampfireBlock.LIT, Boolean.valueOf(false))), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.COBBLESTONE, 0.08F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/*     */                 
/* 205 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SPRUCE_LOG, 0.08F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 206 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GLASS_PANE, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 207 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */                   
/* 209 */                   .getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.NORTH, Boolean.valueOf(true))).with((Property)PaneBlock.SOUTH, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new BlockStateMatchRuleTest((BlockState)((BlockState)Blocks.GLASS_PANE
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 214 */                   .getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)((BlockState)Blocks.BROWN_STAINED_GLASS_PANE.getDefaultState().with((Property)PaneBlock.EAST, Boolean.valueOf(true))).with((Property)PaneBlock.WEST, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.PUMPKIN_STEM
/*     */ 
/*     */ 
/*     */                 
/* 218 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.POTATOES
/* 219 */                 .getDefaultState()), (Object[])new StructureProcessorRule[0]))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 229 */     register(processorListRegisterable, ZOMBIE_DESERT, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new TagMatchRuleTest(BlockTags.DOORS), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 230 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 231 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.WALL_TORCH), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 232 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SMOOTH_SANDSTONE, 0.08F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 233 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.CUT_SANDSTONE, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 234 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.TERRACOTTA, 0.08F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/* 235 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SMOOTH_SANDSTONE_STAIRS, 0.08F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/*     */                 
/* 237 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SMOOTH_SANDSTONE_SLAB, 0.08F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COBWEB
/*     */ 
/*     */                 
/* 240 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.BEETROOTS
/*     */                 
/* 242 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MELON_STEM
/* 243 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 253 */     register(processorListRegisterable, MOSSIFY_10_PERCENT, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.COBBLESTONE, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MOSSY_COBBLESTONE
/*     */                 
/* 255 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 266 */     register(processorListRegisterable, MOSSIFY_20_PERCENT, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.COBBLESTONE, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MOSSY_COBBLESTONE
/*     */                 
/* 268 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 279 */     register(processorListRegisterable, MOSSIFY_70_PERCENT, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.COBBLESTONE, 0.7F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MOSSY_COBBLESTONE
/*     */                 
/* 281 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     register(processorListRegisterable, STREET_PLAINS, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.DIRT_PATH), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.OAK_PLANKS
/* 293 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DIRT_PATH, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.GRASS_BLOCK
/* 294 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.GRASS_BLOCK), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.WATER
/* 295 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.DIRT), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.WATER
/* 296 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 306 */     register(processorListRegisterable, STREET_SAVANNA, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.DIRT_PATH), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.ACACIA_PLANKS
/* 307 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DIRT_PATH, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.GRASS_BLOCK
/* 308 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.GRASS_BLOCK), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.WATER
/* 309 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.DIRT), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.WATER
/* 310 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 320 */     register(processorListRegisterable, STREET_SNOWY_OR_TAIGA, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.DIRT_PATH), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.SPRUCE_PLANKS
/* 321 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.DIRT_PATH), (RuleTest)new BlockMatchRuleTest(Blocks.ICE), Blocks.SPRUCE_PLANKS
/* 322 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DIRT_PATH, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.GRASS_BLOCK
/* 323 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.GRASS_BLOCK), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.WATER
/* 324 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.DIRT), (RuleTest)new BlockMatchRuleTest(Blocks.WATER), Blocks.WATER
/* 325 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 335 */     register(processorListRegisterable, FARM_PLAINS, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CARROTS
/* 336 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.POTATOES
/* 337 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.BEETROOTS
/* 338 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 348 */     register(processorListRegisterable, FARM_SAVANNA, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MELON_STEM
/* 349 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 359 */     register(processorListRegisterable, FARM_SNOWY, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CARROTS
/* 360 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.8F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.POTATOES
/* 361 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 371 */     register(processorListRegisterable, FARM_TAIGA, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.PUMPKIN_STEM
/* 372 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.POTATOES
/* 373 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 383 */     register(processorListRegisterable, FARM_DESERT, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.BEETROOTS
/* 384 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WHEAT, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.MELON_STEM
/* 385 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 390 */     register(processorListRegisterable, OUTPOST_ROT, (List<StructureProcessor>)ImmutableList.of(new BlockRotStructureProcessor(0.05F)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 396 */     register(processorListRegisterable, BOTTOM_RAMPART, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.MAGMA_BLOCK, 0.75F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */                 
/* 398 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, 0.15F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 403 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 416 */     register(processorListRegisterable, TREASURE_ROOMS, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.35F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */                 
/* 420 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.CHISELED_POLISHED_BLACKSTONE, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 425 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 438 */     register(processorListRegisterable, HOUSING, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */                 
/* 442 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.BLACKSTONE, 1.0E-4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 444 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 456 */     register(processorListRegisterable, SIDE_WALL_DEGRADATION, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.CHISELED_POLISHED_BLACKSTONE, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 458 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GOLD_BLOCK, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */                 
/* 461 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 474 */     register(processorListRegisterable, STABLE_DEGRADATION, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */                 
/* 478 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.BLACKSTONE, 1.0E-4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 480 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 492 */     register(processorListRegisterable, BASTION_GENERIC_DEGRADATION, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */                 
/* 496 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.BLACKSTONE, 1.0E-4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 498 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GOLD_BLOCK, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */                 
/* 500 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 513 */     register(processorListRegisterable, RAMPART_DEGRADATION, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */                 
/* 517 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.BLACKSTONE, 0.01F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */                 
/* 520 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 1.0E-4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */ 
/*     */                 
/* 523 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.BLACKSTONE, 1.0E-4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 525 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GOLD_BLOCK, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */                 
/* 527 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 540 */     register(processorListRegisterable, ENTRANCE_REPLACEMENT, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.CHISELED_POLISHED_BLACKSTONE, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 542 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GOLD_BLOCK, 0.6F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */                 
/* 545 */                 .getDefaultState()), structureProcessorRule2, structureProcessorRule))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 558 */     register(processorListRegisterable, BRIDGE, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */                 
/* 562 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.BLACKSTONE, 1.0E-4F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 564 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 574 */     register(processorListRegisterable, ROOF, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */                 
/* 578 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.15F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */ 
/*     */                 
/* 581 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.BLACKSTONE
/*     */ 
/*     */                 
/* 584 */                 .getDefaultState())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 595 */     register(processorListRegisterable, HIGH_WALL, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.01F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 597 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 602 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.POLISHED_BLACKSTONE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.BLACKSTONE
/*     */ 
/*     */                 
/* 605 */                 .getDefaultState()), structureProcessorRule2))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 617 */     register(processorListRegisterable, HIGH_RAMPART, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor((List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GOLD_BLOCK, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS
/*     */                 
/* 619 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)AlwaysTrueRuleTest.INSTANCE, (RuleTest)AlwaysTrueRuleTest.INSTANCE, (PosRuleTest)new AxisAlignedLinearPosRuleTest(0.0F, 0.05F, 0, 100, Direction.Axis.Y), Blocks.AIR
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 625 */                 .getDefaultState()), structureProcessorRule2))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 633 */     register(processorListRegisterable, FOSSIL_ROT, (List<StructureProcessor>)ImmutableList.of(new BlockRotStructureProcessor(0.9F), new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 638 */     register(processorListRegisterable, FOSSIL_COAL, (List<StructureProcessor>)ImmutableList.of(new BlockRotStructureProcessor(0.1F), new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 645 */     register(processorListRegisterable, FOSSIL_DIAMONDS, (List<StructureProcessor>)ImmutableList.of(new BlockRotStructureProcessor(0.1F), new RuleStructureProcessor(
/*     */ 
/*     */             
/* 648 */             (List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(Blocks.COAL_ORE), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.DEEPSLATE_DIAMOND_ORE
/* 649 */                 .getDefaultState()))), new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 658 */     register(processorListRegisterable, ANCIENT_CITY_START_DEGRADATION, (List<StructureProcessor>)ImmutableList.of(new RuleStructureProcessor(
/*     */             
/* 660 */             (List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DEEPSLATE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_DEEPSLATE_BRICKS
/*     */                 
/* 662 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DEEPSLATE_TILES, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_DEEPSLATE_TILES
/*     */ 
/*     */                 
/* 665 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SOUL_LANTERN, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 667 */                 .getDefaultState()))), new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 676 */     register(processorListRegisterable, ANCIENT_CITY_GENERIC_DEGRADATION, (List<StructureProcessor>)ImmutableList.of(new BlockRotStructureProcessor((RegistryEntryList<Block>)registryEntryLookup
/* 677 */             .getOrThrow(BlockTags.ANCIENT_CITY_REPLACEABLE), 0.95F), new RuleStructureProcessor(
/*     */             
/* 679 */             (List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DEEPSLATE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_DEEPSLATE_BRICKS
/*     */                 
/* 681 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DEEPSLATE_TILES, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_DEEPSLATE_TILES
/*     */ 
/*     */                 
/* 684 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SOUL_LANTERN, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 686 */                 .getDefaultState()))), new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 695 */     register(processorListRegisterable, ANCIENT_CITY_WALLS_DEGRADATION, (List<StructureProcessor>)ImmutableList.of(new BlockRotStructureProcessor((RegistryEntryList<Block>)registryEntryLookup
/* 696 */             .getOrThrow(BlockTags.ANCIENT_CITY_REPLACEABLE), 0.95F), new RuleStructureProcessor(
/*     */             
/* 698 */             (List<? extends StructureProcessorRule>)ImmutableList.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DEEPSLATE_BRICKS, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_DEEPSLATE_BRICKS
/*     */                 
/* 700 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DEEPSLATE_TILES, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.CRACKED_DEEPSLATE_TILES
/*     */ 
/*     */                 
/* 703 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.DEEPSLATE_TILE_SLAB, 0.3F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/*     */                 
/* 705 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.SOUL_LANTERN, 0.05F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.AIR
/* 706 */                 .getDefaultState()))), new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 715 */     register(processorListRegisterable, TRAIL_RUINS_HOUSES_ARCHAEOLOGY, List.of(new RuleStructureProcessor(
/*     */             
/* 717 */             List.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GRAVEL, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.DIRT
/* 718 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GRAVEL, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COARSE_DIRT
/* 719 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.MUD_BRICKS, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.PACKED_MUD
/* 720 */                 .getDefaultState()))), 
/*     */ 
/*     */           
/* 723 */           createTrailRuinsTowerTopProcessor(LootTables.TRAIL_RUINS_COMMON_ARCHAEOLOGY, 6), 
/* 724 */           createTrailRuinsTowerTopProcessor(LootTables.TRAIL_RUINS_RARE_ARCHAEOLOGY, 3)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 730 */     register(processorListRegisterable, TRAIL_RUINS_ROADS_ARCHAEOLOGY, List.of(new RuleStructureProcessor(
/*     */             
/* 732 */             List.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GRAVEL, 0.2F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.DIRT
/* 733 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.GRAVEL, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.COARSE_DIRT
/* 734 */                 .getDefaultState()), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.MUD_BRICKS, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, Blocks.PACKED_MUD
/* 735 */                 .getDefaultState()))), 
/*     */ 
/*     */           
/* 738 */           createTrailRuinsTowerTopProcessor(LootTables.TRAIL_RUINS_COMMON_ARCHAEOLOGY, 2)));
/*     */ 
/*     */ 
/*     */     
/* 742 */     register(processorListRegisterable, TRAIL_RUINS_TOWER_TOP_ARCHAEOLOGY, List.of(createTrailRuinsTowerTopProcessor(LootTables.TRAIL_RUINS_COMMON_ARCHAEOLOGY, 2)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 747 */     register(processorListRegisterable, TRIAL_CHAMBERS_COPPER_BULB_DEGRADATION, List.of(new RuleStructureProcessor(
/*     */             
/* 749 */             List.of(new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WAXED_COPPER_BULB, 0.1F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)Blocks.WAXED_OXIDIZED_COPPER_BULB
/*     */ 
/*     */ 
/*     */                 
/* 753 */                 .getDefaultState().with((Property)BulbBlock.LIT, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WAXED_COPPER_BULB, 0.33333334F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)Blocks.WAXED_WEATHERED_COPPER_BULB
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 758 */                 .getDefaultState().with((Property)BulbBlock.LIT, Boolean.valueOf(true))), new StructureProcessorRule((RuleTest)new RandomBlockMatchRuleTest(Blocks.WAXED_COPPER_BULB, 0.5F), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (BlockState)Blocks.WAXED_EXPOSED_COPPER_BULB
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 763 */                 .getDefaultState().with((Property)BulbBlock.LIT, Boolean.valueOf(true))))), new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static CappedStructureProcessor createTrailRuinsTowerTopProcessor(RegistryKey<LootTable> lootTable, int limit) {
/* 773 */     return new CappedStructureProcessor(new RuleStructureProcessor(
/*     */           
/* 775 */           List.of(new StructureProcessorRule((RuleTest)new TagMatchRuleTest(BlockTags.TRAIL_RUINS_REPLACEABLE), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (PosRuleTest)AlwaysTruePosRuleTest.INSTANCE, Blocks.SUSPICIOUS_GRAVEL
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 780 */               .getDefaultState(), (RuleBlockEntityModifier)new AppendLootRuleBlockEntityModifier(lootTable)))), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 785 */         (IntProvider)ConstantIntProvider.create(limit));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\StructureProcessorLists.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */