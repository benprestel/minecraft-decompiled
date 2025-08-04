/*      */ package net.minecraft.data.loottable.vanilla;
/*      */ 
/*      */ import java.util.List;
/*      */ import java.util.Set;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.block.BedBlock;
/*      */ import net.minecraft.block.BeetrootsBlock;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.CarrotsBlock;
/*      */ import net.minecraft.block.CocoaBlock;
/*      */ import net.minecraft.block.ComposterBlock;
/*      */ import net.minecraft.block.CropBlock;
/*      */ import net.minecraft.block.DecoratedPotBlock;
/*      */ import net.minecraft.block.NetherWartBlock;
/*      */ import net.minecraft.block.PitcherCropBlock;
/*      */ import net.minecraft.block.PotatoesBlock;
/*      */ import net.minecraft.block.PropaguleBlock;
/*      */ import net.minecraft.block.SeaPickleBlock;
/*      */ import net.minecraft.block.SnowBlock;
/*      */ import net.minecraft.block.SweetBerryBushBlock;
/*      */ import net.minecraft.block.TallPlantBlock;
/*      */ import net.minecraft.block.TntBlock;
/*      */ import net.minecraft.block.enums.BedPart;
/*      */ import net.minecraft.block.enums.DoubleBlockHalf;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.data.loottable.BlockLootTableGenerator;
/*      */ import net.minecraft.enchantment.Enchantment;
/*      */ import net.minecraft.enchantment.Enchantments;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.loot.LootPool;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
/*      */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*      */ import net.minecraft.loot.condition.LootCondition;
/*      */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
/*      */ import net.minecraft.loot.condition.MatchToolLootCondition;
/*      */ import net.minecraft.loot.condition.RandomChanceLootCondition;
/*      */ import net.minecraft.loot.condition.TableBonusLootCondition;
/*      */ import net.minecraft.loot.context.LootContext;
/*      */ import net.minecraft.loot.entry.AlternativeEntry;
/*      */ import net.minecraft.loot.entry.DynamicEntry;
/*      */ import net.minecraft.loot.entry.ItemEntry;
/*      */ import net.minecraft.loot.entry.LeafEntry;
/*      */ import net.minecraft.loot.entry.LootPoolEntry;
/*      */ import net.minecraft.loot.function.ApplyBonusLootFunction;
/*      */ import net.minecraft.loot.function.CopyComponentsLootFunction;
/*      */ import net.minecraft.loot.function.LimitCountLootFunction;
/*      */ import net.minecraft.loot.function.LootFunction;
/*      */ import net.minecraft.loot.function.LootFunctionConsumingBuilder;
/*      */ import net.minecraft.loot.function.SetCountLootFunction;
/*      */ import net.minecraft.loot.operator.BoundedIntUnaryOperator;
/*      */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*      */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*      */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*      */ import net.minecraft.predicate.StatePredicate;
/*      */ import net.minecraft.predicate.item.ItemPredicate;
/*      */ import net.minecraft.registry.RegistryEntryLookup;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*      */ import net.minecraft.state.property.Property;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class VanillaBlockLootTableGenerator
/*      */   extends BlockLootTableGenerator
/*      */ {
/*      */   private static final float[] JUNGLE_SAPLING_DROP_CHANCE = new float[] { 0.025F, 0.027777778F, 0.03125F, 0.041666668F, 0.1F };
/*      */   private static final Set<Item> EXPLOSION_IMMUNE = (Set<Item>)Stream.<Block>of(new Block[] { 
/*      */         Blocks.DRAGON_EGG, Blocks.BEACON, Blocks.CONDUIT, Blocks.SKELETON_SKULL, Blocks.WITHER_SKELETON_SKULL, Blocks.PLAYER_HEAD, Blocks.ZOMBIE_HEAD, Blocks.CREEPER_HEAD, Blocks.DRAGON_HEAD, Blocks.PIGLIN_HEAD, 
/*      */         Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, 
/*      */         Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX }).map(ItemConvertible::asItem).collect(Collectors.toSet());
/*      */   
/*      */   public VanillaBlockLootTableGenerator(RegistryWrapper.WrapperLookup registries) {
/*   97 */     super(EXPLOSION_IMMUNE, FeatureFlags.FEATURE_MANAGER.getFeatureSet(), registries);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void generate() {
/*  102 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*  103 */     RegistryWrapper.Impl<Item> impl2 = this.registries.getOrThrow(RegistryKeys.ITEM);
/*  104 */     addDrop(Blocks.GRANITE);
/*  105 */     addDrop(Blocks.POLISHED_GRANITE);
/*  106 */     addDrop(Blocks.DIORITE);
/*  107 */     addDrop(Blocks.POLISHED_DIORITE);
/*  108 */     addDrop(Blocks.ANDESITE);
/*  109 */     addDrop(Blocks.POLISHED_ANDESITE);
/*  110 */     addDrop(Blocks.DIRT);
/*  111 */     addDrop(Blocks.COARSE_DIRT);
/*  112 */     addDrop(Blocks.COBBLESTONE);
/*  113 */     addDrop(Blocks.OAK_PLANKS);
/*  114 */     addDrop(Blocks.SPRUCE_PLANKS);
/*  115 */     addDrop(Blocks.BIRCH_PLANKS);
/*  116 */     addDrop(Blocks.JUNGLE_PLANKS);
/*  117 */     addDrop(Blocks.ACACIA_PLANKS);
/*  118 */     addDrop(Blocks.DARK_OAK_PLANKS);
/*  119 */     addDrop(Blocks.PALE_OAK_PLANKS);
/*  120 */     addDrop(Blocks.MANGROVE_PLANKS);
/*  121 */     addDrop(Blocks.CHERRY_PLANKS);
/*  122 */     addDrop(Blocks.BAMBOO_PLANKS);
/*  123 */     addDrop(Blocks.BAMBOO_MOSAIC);
/*  124 */     addDrop(Blocks.DECORATED_POT, this::decoratedPotDrops);
/*  125 */     addDrop(Blocks.OAK_SAPLING);
/*  126 */     addDrop(Blocks.SPRUCE_SAPLING);
/*  127 */     addDrop(Blocks.BIRCH_SAPLING);
/*  128 */     addDrop(Blocks.JUNGLE_SAPLING);
/*  129 */     addDrop(Blocks.ACACIA_SAPLING);
/*  130 */     addDrop(Blocks.DARK_OAK_SAPLING);
/*  131 */     addDrop(Blocks.PALE_OAK_SAPLING);
/*  132 */     addDrop(Blocks.CHERRY_SAPLING);
/*  133 */     addDrop(Blocks.SAND);
/*  134 */     addDrop(Blocks.SUSPICIOUS_SAND, dropsNothing());
/*  135 */     addDrop(Blocks.SUSPICIOUS_GRAVEL, dropsNothing());
/*  136 */     addDrop(Blocks.RED_SAND);
/*  137 */     addDrop(Blocks.OAK_LOG);
/*  138 */     addDrop(Blocks.SPRUCE_LOG);
/*  139 */     addDrop(Blocks.BIRCH_LOG);
/*  140 */     addDrop(Blocks.JUNGLE_LOG);
/*  141 */     addDrop(Blocks.ACACIA_LOG);
/*  142 */     addDrop(Blocks.DARK_OAK_LOG);
/*  143 */     addDrop(Blocks.PALE_OAK_LOG);
/*  144 */     addDrop(Blocks.CHERRY_LOG);
/*  145 */     addDrop(Blocks.BAMBOO_BLOCK);
/*  146 */     addDrop(Blocks.STRIPPED_OAK_LOG);
/*  147 */     addDrop(Blocks.STRIPPED_SPRUCE_LOG);
/*  148 */     addDrop(Blocks.STRIPPED_BIRCH_LOG);
/*  149 */     addDrop(Blocks.STRIPPED_JUNGLE_LOG);
/*  150 */     addDrop(Blocks.STRIPPED_ACACIA_LOG);
/*  151 */     addDrop(Blocks.STRIPPED_DARK_OAK_LOG);
/*  152 */     addDrop(Blocks.STRIPPED_PALE_OAK_LOG);
/*  153 */     addDrop(Blocks.STRIPPED_MANGROVE_LOG);
/*  154 */     addDrop(Blocks.STRIPPED_CHERRY_LOG);
/*  155 */     addDrop(Blocks.STRIPPED_BAMBOO_BLOCK);
/*  156 */     addDrop(Blocks.STRIPPED_WARPED_STEM);
/*  157 */     addDrop(Blocks.STRIPPED_CRIMSON_STEM);
/*  158 */     addDrop(Blocks.OAK_WOOD);
/*  159 */     addDrop(Blocks.SPRUCE_WOOD);
/*  160 */     addDrop(Blocks.BIRCH_WOOD);
/*  161 */     addDrop(Blocks.JUNGLE_WOOD);
/*  162 */     addDrop(Blocks.ACACIA_WOOD);
/*  163 */     addDrop(Blocks.DARK_OAK_WOOD);
/*  164 */     addDrop(Blocks.PALE_OAK_WOOD);
/*  165 */     addDrop(Blocks.MANGROVE_WOOD);
/*  166 */     addDrop(Blocks.CHERRY_WOOD);
/*  167 */     addDrop(Blocks.STRIPPED_OAK_WOOD);
/*  168 */     addDrop(Blocks.STRIPPED_SPRUCE_WOOD);
/*  169 */     addDrop(Blocks.STRIPPED_BIRCH_WOOD);
/*  170 */     addDrop(Blocks.STRIPPED_JUNGLE_WOOD);
/*  171 */     addDrop(Blocks.STRIPPED_ACACIA_WOOD);
/*  172 */     addDrop(Blocks.STRIPPED_DARK_OAK_WOOD);
/*  173 */     addDrop(Blocks.STRIPPED_PALE_OAK_WOOD);
/*  174 */     addDrop(Blocks.STRIPPED_MANGROVE_WOOD);
/*  175 */     addDrop(Blocks.STRIPPED_CHERRY_WOOD);
/*  176 */     addDrop(Blocks.STRIPPED_CRIMSON_HYPHAE);
/*  177 */     addDrop(Blocks.STRIPPED_WARPED_HYPHAE);
/*  178 */     addDrop(Blocks.SPONGE);
/*  179 */     addDrop(Blocks.WET_SPONGE);
/*  180 */     addDrop(Blocks.LAPIS_BLOCK);
/*  181 */     addDrop(Blocks.RESIN_BLOCK);
/*  182 */     addDrop(Blocks.SANDSTONE);
/*  183 */     addDrop(Blocks.CHISELED_SANDSTONE);
/*  184 */     addDrop(Blocks.CUT_SANDSTONE);
/*  185 */     addDrop(Blocks.NOTE_BLOCK);
/*  186 */     addDrop(Blocks.POWERED_RAIL);
/*  187 */     addDrop(Blocks.DETECTOR_RAIL);
/*  188 */     addDrop(Blocks.STICKY_PISTON);
/*  189 */     addDrop(Blocks.PISTON);
/*  190 */     addDrop(Blocks.WHITE_WOOL);
/*  191 */     addDrop(Blocks.ORANGE_WOOL);
/*  192 */     addDrop(Blocks.MAGENTA_WOOL);
/*  193 */     addDrop(Blocks.LIGHT_BLUE_WOOL);
/*  194 */     addDrop(Blocks.YELLOW_WOOL);
/*  195 */     addDrop(Blocks.LIME_WOOL);
/*  196 */     addDrop(Blocks.PINK_WOOL);
/*  197 */     addDrop(Blocks.GRAY_WOOL);
/*  198 */     addDrop(Blocks.LIGHT_GRAY_WOOL);
/*  199 */     addDrop(Blocks.CYAN_WOOL);
/*  200 */     addDrop(Blocks.PURPLE_WOOL);
/*  201 */     addDrop(Blocks.BLUE_WOOL);
/*  202 */     addDrop(Blocks.BROWN_WOOL);
/*  203 */     addDrop(Blocks.GREEN_WOOL);
/*  204 */     addDrop(Blocks.RED_WOOL);
/*  205 */     addDrop(Blocks.BLACK_WOOL);
/*  206 */     addDrop(Blocks.DANDELION);
/*  207 */     addDrop(Blocks.OPEN_EYEBLOSSOM);
/*  208 */     addDrop(Blocks.CLOSED_EYEBLOSSOM);
/*  209 */     addDrop(Blocks.POPPY);
/*  210 */     addDrop(Blocks.TORCHFLOWER);
/*  211 */     addDrop(Blocks.BLUE_ORCHID);
/*  212 */     addDrop(Blocks.ALLIUM);
/*  213 */     addDrop(Blocks.AZURE_BLUET);
/*  214 */     addDrop(Blocks.RED_TULIP);
/*  215 */     addDrop(Blocks.ORANGE_TULIP);
/*  216 */     addDrop(Blocks.WHITE_TULIP);
/*  217 */     addDrop(Blocks.PINK_TULIP);
/*  218 */     addDrop(Blocks.OXEYE_DAISY);
/*  219 */     addDrop(Blocks.CORNFLOWER);
/*  220 */     addDrop(Blocks.WITHER_ROSE);
/*  221 */     addDrop(Blocks.LILY_OF_THE_VALLEY);
/*  222 */     addDrop(Blocks.BROWN_MUSHROOM);
/*  223 */     addDrop(Blocks.RED_MUSHROOM);
/*  224 */     addDrop(Blocks.GOLD_BLOCK);
/*  225 */     addDrop(Blocks.IRON_BLOCK);
/*  226 */     addDrop(Blocks.BRICKS);
/*  227 */     addDrop(Blocks.MOSSY_COBBLESTONE);
/*  228 */     addDrop(Blocks.OBSIDIAN);
/*  229 */     addDrop(Blocks.CRYING_OBSIDIAN);
/*  230 */     addDrop(Blocks.TORCH);
/*  231 */     addDrop(Blocks.OAK_STAIRS);
/*  232 */     addDrop(Blocks.MANGROVE_STAIRS);
/*  233 */     addDrop(Blocks.BAMBOO_STAIRS);
/*  234 */     addDrop(Blocks.BAMBOO_MOSAIC_STAIRS);
/*  235 */     addDrop(Blocks.REDSTONE_WIRE);
/*  236 */     addDrop(Blocks.DIAMOND_BLOCK);
/*  237 */     addDrop(Blocks.CRAFTING_TABLE);
/*  238 */     addDrop(Blocks.OAK_SIGN);
/*  239 */     addDrop(Blocks.SPRUCE_SIGN);
/*  240 */     addDrop(Blocks.BIRCH_SIGN);
/*  241 */     addDrop(Blocks.ACACIA_SIGN);
/*  242 */     addDrop(Blocks.JUNGLE_SIGN);
/*  243 */     addDrop(Blocks.DARK_OAK_SIGN);
/*  244 */     addDrop(Blocks.PALE_OAK_SIGN);
/*  245 */     addDrop(Blocks.MANGROVE_SIGN);
/*  246 */     addDrop(Blocks.CHERRY_SIGN);
/*  247 */     addDrop(Blocks.BAMBOO_SIGN);
/*  248 */     addDrop(Blocks.OAK_HANGING_SIGN);
/*  249 */     addDrop(Blocks.SPRUCE_HANGING_SIGN);
/*  250 */     addDrop(Blocks.BIRCH_HANGING_SIGN);
/*  251 */     addDrop(Blocks.ACACIA_HANGING_SIGN);
/*  252 */     addDrop(Blocks.CHERRY_HANGING_SIGN);
/*  253 */     addDrop(Blocks.JUNGLE_HANGING_SIGN);
/*  254 */     addDrop(Blocks.DARK_OAK_HANGING_SIGN);
/*  255 */     addDrop(Blocks.PALE_OAK_HANGING_SIGN);
/*  256 */     addDrop(Blocks.MANGROVE_HANGING_SIGN);
/*  257 */     addDrop(Blocks.CRIMSON_HANGING_SIGN);
/*  258 */     addDrop(Blocks.WARPED_HANGING_SIGN);
/*  259 */     addDrop(Blocks.BAMBOO_HANGING_SIGN);
/*  260 */     addDrop(Blocks.LADDER);
/*  261 */     addDrop(Blocks.RAIL);
/*  262 */     addDrop(Blocks.COBBLESTONE_STAIRS);
/*  263 */     addDrop(Blocks.LEVER);
/*  264 */     addDrop(Blocks.STONE_PRESSURE_PLATE);
/*  265 */     addDrop(Blocks.OAK_PRESSURE_PLATE);
/*  266 */     addDrop(Blocks.SPRUCE_PRESSURE_PLATE);
/*  267 */     addDrop(Blocks.BIRCH_PRESSURE_PLATE);
/*  268 */     addDrop(Blocks.JUNGLE_PRESSURE_PLATE);
/*  269 */     addDrop(Blocks.ACACIA_PRESSURE_PLATE);
/*  270 */     addDrop(Blocks.DARK_OAK_PRESSURE_PLATE);
/*  271 */     addDrop(Blocks.PALE_OAK_PRESSURE_PLATE);
/*  272 */     addDrop(Blocks.MANGROVE_PRESSURE_PLATE);
/*  273 */     addDrop(Blocks.CHERRY_PRESSURE_PLATE);
/*  274 */     addDrop(Blocks.BAMBOO_PRESSURE_PLATE);
/*  275 */     addDrop(Blocks.REDSTONE_TORCH);
/*  276 */     addDrop(Blocks.STONE_BUTTON);
/*  277 */     addDrop(Blocks.CACTUS);
/*  278 */     addDrop(Blocks.SUGAR_CANE);
/*  279 */     addDrop(Blocks.JUKEBOX);
/*  280 */     addDrop(Blocks.OAK_FENCE);
/*  281 */     addDrop(Blocks.MANGROVE_FENCE);
/*  282 */     addDrop(Blocks.BAMBOO_FENCE);
/*  283 */     addDrop(Blocks.PUMPKIN);
/*  284 */     addDrop(Blocks.NETHERRACK);
/*  285 */     addDrop(Blocks.SOUL_SAND);
/*  286 */     addDrop(Blocks.SOUL_SOIL);
/*  287 */     addDrop(Blocks.BASALT);
/*  288 */     addDrop(Blocks.POLISHED_BASALT);
/*  289 */     addDrop(Blocks.SMOOTH_BASALT);
/*  290 */     addDrop(Blocks.SOUL_TORCH);
/*  291 */     addDrop(Blocks.CARVED_PUMPKIN);
/*  292 */     addDrop(Blocks.JACK_O_LANTERN);
/*  293 */     addDrop(Blocks.REPEATER);
/*  294 */     addDrop(Blocks.OAK_TRAPDOOR);
/*  295 */     addDrop(Blocks.SPRUCE_TRAPDOOR);
/*  296 */     addDrop(Blocks.BIRCH_TRAPDOOR);
/*  297 */     addDrop(Blocks.JUNGLE_TRAPDOOR);
/*  298 */     addDrop(Blocks.ACACIA_TRAPDOOR);
/*  299 */     addDrop(Blocks.DARK_OAK_TRAPDOOR);
/*  300 */     addDrop(Blocks.PALE_OAK_TRAPDOOR);
/*  301 */     addDrop(Blocks.MANGROVE_TRAPDOOR);
/*  302 */     addDrop(Blocks.CHERRY_TRAPDOOR);
/*  303 */     addDrop(Blocks.BAMBOO_TRAPDOOR);
/*  304 */     addDrop(Blocks.COPPER_TRAPDOOR);
/*  305 */     addDrop(Blocks.EXPOSED_COPPER_TRAPDOOR);
/*  306 */     addDrop(Blocks.WEATHERED_COPPER_TRAPDOOR);
/*  307 */     addDrop(Blocks.OXIDIZED_COPPER_TRAPDOOR);
/*  308 */     addDrop(Blocks.WAXED_COPPER_TRAPDOOR);
/*  309 */     addDrop(Blocks.WAXED_EXPOSED_COPPER_TRAPDOOR);
/*  310 */     addDrop(Blocks.WAXED_WEATHERED_COPPER_TRAPDOOR);
/*  311 */     addDrop(Blocks.WAXED_OXIDIZED_COPPER_TRAPDOOR);
/*  312 */     addDrop(Blocks.STONE_BRICKS);
/*  313 */     addDrop(Blocks.MOSSY_STONE_BRICKS);
/*  314 */     addDrop(Blocks.CRACKED_STONE_BRICKS);
/*  315 */     addDrop(Blocks.CHISELED_STONE_BRICKS);
/*  316 */     addDrop(Blocks.IRON_BARS);
/*  317 */     addDrop(Blocks.OAK_FENCE_GATE);
/*  318 */     addDrop(Blocks.MANGROVE_FENCE_GATE);
/*  319 */     addDrop(Blocks.BAMBOO_FENCE_GATE);
/*  320 */     addDrop(Blocks.BRICK_STAIRS);
/*  321 */     addDrop(Blocks.STONE_BRICK_STAIRS);
/*  322 */     addDrop(Blocks.LILY_PAD);
/*  323 */     addDrop(Blocks.RESIN_BRICKS);
/*  324 */     addDrop(Blocks.RESIN_BRICK_WALL);
/*  325 */     addDrop(Blocks.RESIN_BRICK_STAIRS);
/*  326 */     addDrop(Blocks.CHISELED_RESIN_BRICKS);
/*  327 */     addDrop(Blocks.NETHER_BRICKS);
/*  328 */     addDrop(Blocks.NETHER_BRICK_FENCE);
/*  329 */     addDrop(Blocks.NETHER_BRICK_STAIRS);
/*  330 */     addDrop(Blocks.CAULDRON);
/*  331 */     addDrop(Blocks.END_STONE);
/*  332 */     addDrop(Blocks.REDSTONE_LAMP);
/*  333 */     addDrop(Blocks.SANDSTONE_STAIRS);
/*  334 */     addDrop(Blocks.TRIPWIRE_HOOK);
/*  335 */     addDrop(Blocks.EMERALD_BLOCK);
/*  336 */     addDrop(Blocks.SPRUCE_STAIRS);
/*  337 */     addDrop(Blocks.BIRCH_STAIRS);
/*  338 */     addDrop(Blocks.JUNGLE_STAIRS);
/*  339 */     addDrop(Blocks.COBBLESTONE_WALL);
/*  340 */     addDrop(Blocks.MOSSY_COBBLESTONE_WALL);
/*  341 */     addDrop(Blocks.FLOWER_POT);
/*  342 */     addDrop(Blocks.OAK_BUTTON);
/*  343 */     addDrop(Blocks.SPRUCE_BUTTON);
/*  344 */     addDrop(Blocks.BIRCH_BUTTON);
/*  345 */     addDrop(Blocks.JUNGLE_BUTTON);
/*  346 */     addDrop(Blocks.ACACIA_BUTTON);
/*  347 */     addDrop(Blocks.DARK_OAK_BUTTON);
/*  348 */     addDrop(Blocks.PALE_OAK_BUTTON);
/*  349 */     addDrop(Blocks.MANGROVE_BUTTON);
/*  350 */     addDrop(Blocks.CHERRY_BUTTON);
/*  351 */     addDrop(Blocks.BAMBOO_BUTTON);
/*  352 */     addDrop(Blocks.SKELETON_SKULL);
/*  353 */     addDrop(Blocks.WITHER_SKELETON_SKULL);
/*  354 */     addDrop(Blocks.ZOMBIE_HEAD);
/*  355 */     addDrop(Blocks.CREEPER_HEAD);
/*  356 */     addDrop(Blocks.DRAGON_HEAD);
/*  357 */     addDrop(Blocks.PIGLIN_HEAD);
/*  358 */     addDrop(Blocks.ANVIL);
/*  359 */     addDrop(Blocks.CHIPPED_ANVIL);
/*  360 */     addDrop(Blocks.DAMAGED_ANVIL);
/*  361 */     addDrop(Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE);
/*  362 */     addDrop(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE);
/*  363 */     addDrop(Blocks.COMPARATOR);
/*  364 */     addDrop(Blocks.DAYLIGHT_DETECTOR);
/*  365 */     addDrop(Blocks.REDSTONE_BLOCK);
/*  366 */     addDrop(Blocks.QUARTZ_BLOCK);
/*  367 */     addDrop(Blocks.CHISELED_QUARTZ_BLOCK);
/*  368 */     addDrop(Blocks.QUARTZ_PILLAR);
/*  369 */     addDrop(Blocks.QUARTZ_STAIRS);
/*  370 */     addDrop(Blocks.ACTIVATOR_RAIL);
/*  371 */     addDrop(Blocks.WHITE_TERRACOTTA);
/*  372 */     addDrop(Blocks.ORANGE_TERRACOTTA);
/*  373 */     addDrop(Blocks.MAGENTA_TERRACOTTA);
/*  374 */     addDrop(Blocks.LIGHT_BLUE_TERRACOTTA);
/*  375 */     addDrop(Blocks.YELLOW_TERRACOTTA);
/*  376 */     addDrop(Blocks.LIME_TERRACOTTA);
/*  377 */     addDrop(Blocks.PINK_TERRACOTTA);
/*  378 */     addDrop(Blocks.GRAY_TERRACOTTA);
/*  379 */     addDrop(Blocks.LIGHT_GRAY_TERRACOTTA);
/*  380 */     addDrop(Blocks.CYAN_TERRACOTTA);
/*  381 */     addDrop(Blocks.PURPLE_TERRACOTTA);
/*  382 */     addDrop(Blocks.BLUE_TERRACOTTA);
/*  383 */     addDrop(Blocks.BROWN_TERRACOTTA);
/*  384 */     addDrop(Blocks.GREEN_TERRACOTTA);
/*  385 */     addDrop(Blocks.RED_TERRACOTTA);
/*  386 */     addDrop(Blocks.BLACK_TERRACOTTA);
/*  387 */     addDrop(Blocks.ACACIA_STAIRS);
/*  388 */     addDrop(Blocks.DARK_OAK_STAIRS);
/*  389 */     addDrop(Blocks.PALE_OAK_STAIRS);
/*  390 */     addDrop(Blocks.CHERRY_STAIRS);
/*  391 */     addDrop(Blocks.SLIME_BLOCK);
/*  392 */     addDrop(Blocks.IRON_TRAPDOOR);
/*  393 */     addDrop(Blocks.PRISMARINE);
/*  394 */     addDrop(Blocks.PRISMARINE_BRICKS);
/*  395 */     addDrop(Blocks.DARK_PRISMARINE);
/*  396 */     addDrop(Blocks.PRISMARINE_STAIRS);
/*  397 */     addDrop(Blocks.PRISMARINE_BRICK_STAIRS);
/*  398 */     addDrop(Blocks.DARK_PRISMARINE_STAIRS);
/*  399 */     addDrop(Blocks.HAY_BLOCK);
/*  400 */     addDrop(Blocks.WHITE_CARPET);
/*  401 */     addDrop(Blocks.ORANGE_CARPET);
/*  402 */     addDrop(Blocks.MAGENTA_CARPET);
/*  403 */     addDrop(Blocks.LIGHT_BLUE_CARPET);
/*  404 */     addDrop(Blocks.YELLOW_CARPET);
/*  405 */     addDrop(Blocks.LIME_CARPET);
/*  406 */     addDrop(Blocks.PINK_CARPET);
/*  407 */     addDrop(Blocks.GRAY_CARPET);
/*  408 */     addDrop(Blocks.LIGHT_GRAY_CARPET);
/*  409 */     addDrop(Blocks.CYAN_CARPET);
/*  410 */     addDrop(Blocks.PURPLE_CARPET);
/*  411 */     addDrop(Blocks.BLUE_CARPET);
/*  412 */     addDrop(Blocks.BROWN_CARPET);
/*  413 */     addDrop(Blocks.GREEN_CARPET);
/*  414 */     addDrop(Blocks.RED_CARPET);
/*  415 */     addDrop(Blocks.BLACK_CARPET);
/*  416 */     addDrop(Blocks.TERRACOTTA);
/*  417 */     addDrop(Blocks.COAL_BLOCK);
/*  418 */     addDrop(Blocks.RED_SANDSTONE);
/*  419 */     addDrop(Blocks.CHISELED_RED_SANDSTONE);
/*  420 */     addDrop(Blocks.CUT_RED_SANDSTONE);
/*  421 */     addDrop(Blocks.RED_SANDSTONE_STAIRS);
/*  422 */     addDrop(Blocks.SMOOTH_STONE);
/*  423 */     addDrop(Blocks.SMOOTH_SANDSTONE);
/*  424 */     addDrop(Blocks.SMOOTH_QUARTZ);
/*  425 */     addDrop(Blocks.SMOOTH_RED_SANDSTONE);
/*  426 */     addDrop(Blocks.SPRUCE_FENCE_GATE);
/*  427 */     addDrop(Blocks.BIRCH_FENCE_GATE);
/*  428 */     addDrop(Blocks.JUNGLE_FENCE_GATE);
/*  429 */     addDrop(Blocks.ACACIA_FENCE_GATE);
/*  430 */     addDrop(Blocks.DARK_OAK_FENCE_GATE);
/*  431 */     addDrop(Blocks.PALE_OAK_FENCE_GATE);
/*  432 */     addDrop(Blocks.CHERRY_FENCE_GATE);
/*  433 */     addDrop(Blocks.SPRUCE_FENCE);
/*  434 */     addDrop(Blocks.BIRCH_FENCE);
/*  435 */     addDrop(Blocks.JUNGLE_FENCE);
/*  436 */     addDrop(Blocks.ACACIA_FENCE);
/*  437 */     addDrop(Blocks.DARK_OAK_FENCE);
/*  438 */     addDrop(Blocks.PALE_OAK_FENCE);
/*  439 */     addDrop(Blocks.CHERRY_FENCE);
/*  440 */     addDrop(Blocks.END_ROD);
/*  441 */     addDrop(Blocks.PURPUR_BLOCK);
/*  442 */     addDrop(Blocks.PURPUR_PILLAR);
/*  443 */     addDrop(Blocks.PURPUR_STAIRS);
/*  444 */     addDrop(Blocks.END_STONE_BRICKS);
/*  445 */     addDrop(Blocks.MAGMA_BLOCK);
/*  446 */     addDrop(Blocks.NETHER_WART_BLOCK);
/*  447 */     addDrop(Blocks.RED_NETHER_BRICKS);
/*  448 */     addDrop(Blocks.BONE_BLOCK);
/*  449 */     addDrop(Blocks.OBSERVER);
/*  450 */     addDrop(Blocks.TARGET);
/*  451 */     addDrop(Blocks.WHITE_GLAZED_TERRACOTTA);
/*  452 */     addDrop(Blocks.ORANGE_GLAZED_TERRACOTTA);
/*  453 */     addDrop(Blocks.MAGENTA_GLAZED_TERRACOTTA);
/*  454 */     addDrop(Blocks.LIGHT_BLUE_GLAZED_TERRACOTTA);
/*  455 */     addDrop(Blocks.YELLOW_GLAZED_TERRACOTTA);
/*  456 */     addDrop(Blocks.LIME_GLAZED_TERRACOTTA);
/*  457 */     addDrop(Blocks.PINK_GLAZED_TERRACOTTA);
/*  458 */     addDrop(Blocks.GRAY_GLAZED_TERRACOTTA);
/*  459 */     addDrop(Blocks.LIGHT_GRAY_GLAZED_TERRACOTTA);
/*  460 */     addDrop(Blocks.CYAN_GLAZED_TERRACOTTA);
/*  461 */     addDrop(Blocks.PURPLE_GLAZED_TERRACOTTA);
/*  462 */     addDrop(Blocks.BLUE_GLAZED_TERRACOTTA);
/*  463 */     addDrop(Blocks.BROWN_GLAZED_TERRACOTTA);
/*  464 */     addDrop(Blocks.GREEN_GLAZED_TERRACOTTA);
/*  465 */     addDrop(Blocks.RED_GLAZED_TERRACOTTA);
/*  466 */     addDrop(Blocks.BLACK_GLAZED_TERRACOTTA);
/*  467 */     addDrop(Blocks.WHITE_CONCRETE);
/*  468 */     addDrop(Blocks.ORANGE_CONCRETE);
/*  469 */     addDrop(Blocks.MAGENTA_CONCRETE);
/*  470 */     addDrop(Blocks.LIGHT_BLUE_CONCRETE);
/*  471 */     addDrop(Blocks.YELLOW_CONCRETE);
/*  472 */     addDrop(Blocks.LIME_CONCRETE);
/*  473 */     addDrop(Blocks.PINK_CONCRETE);
/*  474 */     addDrop(Blocks.GRAY_CONCRETE);
/*  475 */     addDrop(Blocks.LIGHT_GRAY_CONCRETE);
/*  476 */     addDrop(Blocks.CYAN_CONCRETE);
/*  477 */     addDrop(Blocks.PURPLE_CONCRETE);
/*  478 */     addDrop(Blocks.BLUE_CONCRETE);
/*  479 */     addDrop(Blocks.BROWN_CONCRETE);
/*  480 */     addDrop(Blocks.GREEN_CONCRETE);
/*  481 */     addDrop(Blocks.RED_CONCRETE);
/*  482 */     addDrop(Blocks.BLACK_CONCRETE);
/*  483 */     addDrop(Blocks.WHITE_CONCRETE_POWDER);
/*  484 */     addDrop(Blocks.ORANGE_CONCRETE_POWDER);
/*  485 */     addDrop(Blocks.MAGENTA_CONCRETE_POWDER);
/*  486 */     addDrop(Blocks.LIGHT_BLUE_CONCRETE_POWDER);
/*  487 */     addDrop(Blocks.YELLOW_CONCRETE_POWDER);
/*  488 */     addDrop(Blocks.LIME_CONCRETE_POWDER);
/*  489 */     addDrop(Blocks.PINK_CONCRETE_POWDER);
/*  490 */     addDrop(Blocks.GRAY_CONCRETE_POWDER);
/*  491 */     addDrop(Blocks.LIGHT_GRAY_CONCRETE_POWDER);
/*  492 */     addDrop(Blocks.CYAN_CONCRETE_POWDER);
/*  493 */     addDrop(Blocks.PURPLE_CONCRETE_POWDER);
/*  494 */     addDrop(Blocks.BLUE_CONCRETE_POWDER);
/*  495 */     addDrop(Blocks.BROWN_CONCRETE_POWDER);
/*  496 */     addDrop(Blocks.GREEN_CONCRETE_POWDER);
/*  497 */     addDrop(Blocks.RED_CONCRETE_POWDER);
/*  498 */     addDrop(Blocks.BLACK_CONCRETE_POWDER);
/*  499 */     addDrop(Blocks.KELP);
/*  500 */     addDrop(Blocks.DRIED_KELP_BLOCK);
/*  501 */     addDrop(Blocks.DEAD_TUBE_CORAL_BLOCK);
/*  502 */     addDrop(Blocks.DEAD_BRAIN_CORAL_BLOCK);
/*  503 */     addDrop(Blocks.DEAD_BUBBLE_CORAL_BLOCK);
/*  504 */     addDrop(Blocks.DEAD_FIRE_CORAL_BLOCK);
/*  505 */     addDrop(Blocks.DEAD_HORN_CORAL_BLOCK);
/*  506 */     addDrop(Blocks.CONDUIT);
/*  507 */     addDrop(Blocks.DRAGON_EGG);
/*  508 */     addDrop(Blocks.BAMBOO);
/*  509 */     addDrop(Blocks.POLISHED_GRANITE_STAIRS);
/*  510 */     addDrop(Blocks.SMOOTH_RED_SANDSTONE_STAIRS);
/*  511 */     addDrop(Blocks.MOSSY_STONE_BRICK_STAIRS);
/*  512 */     addDrop(Blocks.POLISHED_DIORITE_STAIRS);
/*  513 */     addDrop(Blocks.MOSSY_COBBLESTONE_STAIRS);
/*  514 */     addDrop(Blocks.END_STONE_BRICK_STAIRS);
/*  515 */     addDrop(Blocks.STONE_STAIRS);
/*  516 */     addDrop(Blocks.SMOOTH_SANDSTONE_STAIRS);
/*  517 */     addDrop(Blocks.SMOOTH_QUARTZ_STAIRS);
/*  518 */     addDrop(Blocks.GRANITE_STAIRS);
/*  519 */     addDrop(Blocks.ANDESITE_STAIRS);
/*  520 */     addDrop(Blocks.RED_NETHER_BRICK_STAIRS);
/*  521 */     addDrop(Blocks.POLISHED_ANDESITE_STAIRS);
/*  522 */     addDrop(Blocks.DIORITE_STAIRS);
/*  523 */     addDrop(Blocks.BRICK_WALL);
/*  524 */     addDrop(Blocks.PRISMARINE_WALL);
/*  525 */     addDrop(Blocks.RED_SANDSTONE_WALL);
/*  526 */     addDrop(Blocks.MOSSY_STONE_BRICK_WALL);
/*  527 */     addDrop(Blocks.GRANITE_WALL);
/*  528 */     addDrop(Blocks.STONE_BRICK_WALL);
/*  529 */     addDrop(Blocks.NETHER_BRICK_WALL);
/*  530 */     addDrop(Blocks.ANDESITE_WALL);
/*  531 */     addDrop(Blocks.RED_NETHER_BRICK_WALL);
/*  532 */     addDrop(Blocks.SANDSTONE_WALL);
/*  533 */     addDrop(Blocks.END_STONE_BRICK_WALL);
/*  534 */     addDrop(Blocks.DIORITE_WALL);
/*  535 */     addDrop(Blocks.MUD_BRICK_WALL);
/*  536 */     addDrop(Blocks.LOOM);
/*  537 */     addDrop(Blocks.SCAFFOLDING);
/*  538 */     addDrop(Blocks.HONEY_BLOCK);
/*  539 */     addDrop(Blocks.HONEYCOMB_BLOCK);
/*  540 */     addDrop(Blocks.RESPAWN_ANCHOR);
/*  541 */     addDrop(Blocks.LODESTONE);
/*  542 */     addDrop(Blocks.WARPED_STEM);
/*  543 */     addDrop(Blocks.WARPED_HYPHAE);
/*  544 */     addDrop(Blocks.WARPED_FUNGUS);
/*  545 */     addDrop(Blocks.WARPED_WART_BLOCK);
/*  546 */     addDrop(Blocks.CRIMSON_STEM);
/*  547 */     addDrop(Blocks.CRIMSON_HYPHAE);
/*  548 */     addDrop(Blocks.CRIMSON_FUNGUS);
/*  549 */     addDrop(Blocks.SHROOMLIGHT);
/*  550 */     addDrop(Blocks.CRIMSON_PLANKS);
/*  551 */     addDrop(Blocks.WARPED_PLANKS);
/*  552 */     addDrop(Blocks.WARPED_PRESSURE_PLATE);
/*  553 */     addDrop(Blocks.WARPED_FENCE);
/*  554 */     addDrop(Blocks.WARPED_TRAPDOOR);
/*  555 */     addDrop(Blocks.WARPED_FENCE_GATE);
/*  556 */     addDrop(Blocks.WARPED_STAIRS);
/*  557 */     addDrop(Blocks.WARPED_BUTTON);
/*  558 */     addDrop(Blocks.WARPED_SIGN);
/*  559 */     addDrop(Blocks.CRIMSON_PRESSURE_PLATE);
/*  560 */     addDrop(Blocks.CRIMSON_FENCE);
/*  561 */     addDrop(Blocks.CRIMSON_TRAPDOOR);
/*  562 */     addDrop(Blocks.CRIMSON_FENCE_GATE);
/*  563 */     addDrop(Blocks.CRIMSON_STAIRS);
/*  564 */     addDrop(Blocks.CRIMSON_BUTTON);
/*  565 */     addDrop(Blocks.CRIMSON_SIGN);
/*  566 */     addDrop(Blocks.NETHERITE_BLOCK);
/*  567 */     addDrop(Blocks.ANCIENT_DEBRIS);
/*  568 */     addDrop(Blocks.BLACKSTONE);
/*  569 */     addDrop(Blocks.POLISHED_BLACKSTONE_BRICKS);
/*  570 */     addDrop(Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS);
/*  571 */     addDrop(Blocks.BLACKSTONE_STAIRS);
/*  572 */     addDrop(Blocks.BLACKSTONE_WALL);
/*  573 */     addDrop(Blocks.POLISHED_BLACKSTONE_BRICK_WALL);
/*  574 */     addDrop(Blocks.CHISELED_POLISHED_BLACKSTONE);
/*  575 */     addDrop(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS);
/*  576 */     addDrop(Blocks.POLISHED_BLACKSTONE);
/*  577 */     addDrop(Blocks.POLISHED_BLACKSTONE_STAIRS);
/*  578 */     addDrop(Blocks.POLISHED_BLACKSTONE_PRESSURE_PLATE);
/*  579 */     addDrop(Blocks.POLISHED_BLACKSTONE_BUTTON);
/*  580 */     addDrop(Blocks.POLISHED_BLACKSTONE_WALL);
/*  581 */     addDrop(Blocks.CHISELED_NETHER_BRICKS);
/*  582 */     addDrop(Blocks.CRACKED_NETHER_BRICKS);
/*  583 */     addDrop(Blocks.QUARTZ_BRICKS);
/*  584 */     addDrop(Blocks.CHAIN);
/*  585 */     addDrop(Blocks.WARPED_ROOTS);
/*  586 */     addDrop(Blocks.CRIMSON_ROOTS);
/*  587 */     addDrop(Blocks.MUD_BRICKS);
/*  588 */     addDrop(Blocks.MUDDY_MANGROVE_ROOTS);
/*  589 */     addDrop(Blocks.MUD_BRICK_STAIRS);
/*  590 */     addDrop(Blocks.AMETHYST_BLOCK);
/*  591 */     addDrop(Blocks.CALCITE);
/*  592 */     addDrop(Blocks.TUFF);
/*  593 */     addDrop(Blocks.TINTED_GLASS);
/*  594 */     addDropWithSilkTouch(Blocks.SCULK_SENSOR);
/*  595 */     addDropWithSilkTouch(Blocks.CALIBRATED_SCULK_SENSOR);
/*  596 */     addDropWithSilkTouch(Blocks.SCULK);
/*  597 */     addDropWithSilkTouch(Blocks.SCULK_CATALYST);
/*  598 */     addDrop(Blocks.SCULK_VEIN, block -> multifaceGrowthDrops(block, createSilkTouchCondition()));
/*  599 */     addDropWithSilkTouch(Blocks.SCULK_SHRIEKER);
/*  600 */     addDropWithSilkTouch(Blocks.CHISELED_BOOKSHELF);
/*  601 */     addDrop(Blocks.COPPER_BLOCK);
/*  602 */     addDrop(Blocks.EXPOSED_COPPER);
/*  603 */     addDrop(Blocks.WEATHERED_COPPER);
/*  604 */     addDrop(Blocks.OXIDIZED_COPPER);
/*  605 */     addDrop(Blocks.CUT_COPPER);
/*  606 */     addDrop(Blocks.EXPOSED_CUT_COPPER);
/*  607 */     addDrop(Blocks.WEATHERED_CUT_COPPER);
/*  608 */     addDrop(Blocks.OXIDIZED_CUT_COPPER);
/*  609 */     addDrop(Blocks.WAXED_COPPER_BLOCK);
/*  610 */     addDrop(Blocks.WAXED_WEATHERED_COPPER);
/*  611 */     addDrop(Blocks.WAXED_EXPOSED_COPPER);
/*  612 */     addDrop(Blocks.WAXED_OXIDIZED_COPPER);
/*  613 */     addDrop(Blocks.WAXED_CUT_COPPER);
/*  614 */     addDrop(Blocks.WAXED_WEATHERED_CUT_COPPER);
/*  615 */     addDrop(Blocks.WAXED_EXPOSED_CUT_COPPER);
/*  616 */     addDrop(Blocks.WAXED_OXIDIZED_CUT_COPPER);
/*  617 */     addDrop(Blocks.WAXED_CUT_COPPER_STAIRS);
/*  618 */     addDrop(Blocks.WAXED_EXPOSED_CUT_COPPER_STAIRS);
/*  619 */     addDrop(Blocks.WAXED_WEATHERED_CUT_COPPER_STAIRS);
/*  620 */     addDrop(Blocks.WAXED_OXIDIZED_CUT_COPPER_STAIRS);
/*  621 */     addDrop(Blocks.CUT_COPPER_STAIRS);
/*  622 */     addDrop(Blocks.EXPOSED_CUT_COPPER_STAIRS);
/*  623 */     addDrop(Blocks.WEATHERED_CUT_COPPER_STAIRS);
/*  624 */     addDrop(Blocks.OXIDIZED_CUT_COPPER_STAIRS);
/*  625 */     addDrop(Blocks.LIGHTNING_ROD);
/*  626 */     addDrop(Blocks.POINTED_DRIPSTONE);
/*  627 */     addDrop(Blocks.DRIPSTONE_BLOCK);
/*  628 */     addDrop(Blocks.SPORE_BLOSSOM);
/*  629 */     addDrop(Blocks.FLOWERING_AZALEA);
/*  630 */     addDrop(Blocks.AZALEA);
/*  631 */     addDrop(Blocks.MOSS_CARPET);
/*  632 */     addDrop(Blocks.PINK_PETALS, segmentedDrops(Blocks.PINK_PETALS));
/*  633 */     addDrop(Blocks.WILDFLOWERS, segmentedDrops(Blocks.WILDFLOWERS));
/*  634 */     addDrop(Blocks.LEAF_LITTER, segmentedDrops(Blocks.LEAF_LITTER));
/*  635 */     addDrop(Blocks.BIG_DRIPLEAF);
/*  636 */     addDrop(Blocks.MOSS_BLOCK);
/*  637 */     addDrop(Blocks.PALE_MOSS_CARPET, block -> vanillaBlockLootTableGenerator.paleMossCarpetDrops(block));
/*  638 */     addDrop(Blocks.PALE_HANGING_MOSS, block -> vanillaBlockLootTableGenerator.dropsWithSilkTouchOrShears(block));
/*  639 */     addDrop(Blocks.PALE_MOSS_BLOCK);
/*  640 */     addDrop(Blocks.ROOTED_DIRT);
/*  641 */     addDrop(Blocks.COBBLED_DEEPSLATE);
/*  642 */     addDrop(Blocks.COBBLED_DEEPSLATE_STAIRS);
/*  643 */     addDrop(Blocks.COBBLED_DEEPSLATE_WALL);
/*  644 */     addDrop(Blocks.POLISHED_DEEPSLATE);
/*  645 */     addDrop(Blocks.POLISHED_DEEPSLATE_STAIRS);
/*  646 */     addDrop(Blocks.POLISHED_DEEPSLATE_WALL);
/*  647 */     addDrop(Blocks.DEEPSLATE_TILES);
/*  648 */     addDrop(Blocks.DEEPSLATE_TILE_STAIRS);
/*  649 */     addDrop(Blocks.DEEPSLATE_TILE_WALL);
/*  650 */     addDrop(Blocks.DEEPSLATE_BRICKS);
/*  651 */     addDrop(Blocks.DEEPSLATE_BRICK_STAIRS);
/*  652 */     addDrop(Blocks.DEEPSLATE_BRICK_WALL);
/*  653 */     addDrop(Blocks.CHISELED_DEEPSLATE);
/*  654 */     addDrop(Blocks.CRACKED_DEEPSLATE_BRICKS);
/*  655 */     addDrop(Blocks.CRACKED_DEEPSLATE_TILES);
/*  656 */     addDrop(Blocks.RAW_IRON_BLOCK);
/*  657 */     addDrop(Blocks.RAW_COPPER_BLOCK);
/*  658 */     addDrop(Blocks.RAW_GOLD_BLOCK);
/*  659 */     addDrop(Blocks.OCHRE_FROGLIGHT);
/*  660 */     addDrop(Blocks.VERDANT_FROGLIGHT);
/*  661 */     addDrop(Blocks.PEARLESCENT_FROGLIGHT);
/*  662 */     addDrop(Blocks.MANGROVE_ROOTS);
/*  663 */     addDrop(Blocks.MANGROVE_LOG);
/*  664 */     addDrop(Blocks.MUD);
/*  665 */     addDrop(Blocks.PACKED_MUD);
/*  666 */     addDrop(Blocks.CRAFTER);
/*  667 */     addDrop(Blocks.CHISELED_TUFF);
/*  668 */     addDrop(Blocks.TUFF_STAIRS);
/*  669 */     addDrop(Blocks.TUFF_WALL);
/*  670 */     addDrop(Blocks.POLISHED_TUFF);
/*  671 */     addDrop(Blocks.POLISHED_TUFF_STAIRS);
/*  672 */     addDrop(Blocks.POLISHED_TUFF_WALL);
/*  673 */     addDrop(Blocks.TUFF_BRICKS);
/*  674 */     addDrop(Blocks.TUFF_BRICK_STAIRS);
/*  675 */     addDrop(Blocks.TUFF_BRICK_WALL);
/*  676 */     addDrop(Blocks.CHISELED_TUFF_BRICKS);
/*  677 */     addDrop(Blocks.TUFF_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  678 */     addDrop(Blocks.TUFF_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  679 */     addDrop(Blocks.POLISHED_TUFF_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  680 */     addDrop(Blocks.CHISELED_COPPER);
/*  681 */     addDrop(Blocks.EXPOSED_CHISELED_COPPER);
/*  682 */     addDrop(Blocks.WEATHERED_CHISELED_COPPER);
/*  683 */     addDrop(Blocks.OXIDIZED_CHISELED_COPPER);
/*  684 */     addDrop(Blocks.WAXED_CHISELED_COPPER);
/*  685 */     addDrop(Blocks.WAXED_EXPOSED_CHISELED_COPPER);
/*  686 */     addDrop(Blocks.WAXED_WEATHERED_CHISELED_COPPER);
/*  687 */     addDrop(Blocks.WAXED_OXIDIZED_CHISELED_COPPER);
/*  688 */     addDrop(Blocks.COPPER_GRATE);
/*  689 */     addDrop(Blocks.EXPOSED_COPPER_GRATE);
/*  690 */     addDrop(Blocks.WEATHERED_COPPER_GRATE);
/*  691 */     addDrop(Blocks.OXIDIZED_COPPER_GRATE);
/*  692 */     addDrop(Blocks.WAXED_COPPER_GRATE);
/*  693 */     addDrop(Blocks.WAXED_EXPOSED_COPPER_GRATE);
/*  694 */     addDrop(Blocks.WAXED_WEATHERED_COPPER_GRATE);
/*  695 */     addDrop(Blocks.WAXED_OXIDIZED_COPPER_GRATE);
/*  696 */     addDrop(Blocks.COPPER_BULB);
/*  697 */     addDrop(Blocks.EXPOSED_COPPER_BULB);
/*  698 */     addDrop(Blocks.WEATHERED_COPPER_BULB);
/*  699 */     addDrop(Blocks.OXIDIZED_COPPER_BULB);
/*  700 */     addDrop(Blocks.WAXED_COPPER_BULB);
/*  701 */     addDrop(Blocks.WAXED_EXPOSED_COPPER_BULB);
/*  702 */     addDrop(Blocks.WAXED_WEATHERED_COPPER_BULB);
/*  703 */     addDrop(Blocks.WAXED_OXIDIZED_COPPER_BULB);
/*  704 */     addDrop(Blocks.HEAVY_CORE);
/*  705 */     addDrop(Blocks.FIREFLY_BUSH);
/*  706 */     addDrop(Blocks.CACTUS_FLOWER);
/*  707 */     addDrop(Blocks.FARMLAND, (ItemConvertible)Blocks.DIRT);
/*  708 */     addDrop(Blocks.TRIPWIRE, (ItemConvertible)Items.STRING);
/*  709 */     addDrop(Blocks.DIRT_PATH, (ItemConvertible)Blocks.DIRT);
/*  710 */     addDrop(Blocks.KELP_PLANT, (ItemConvertible)Blocks.KELP);
/*  711 */     addDrop(Blocks.BAMBOO_SAPLING, (ItemConvertible)Blocks.BAMBOO);
/*  712 */     addDrop(Blocks.WATER_CAULDRON, (ItemConvertible)Blocks.CAULDRON);
/*  713 */     addDrop(Blocks.LAVA_CAULDRON, (ItemConvertible)Blocks.CAULDRON);
/*  714 */     addDrop(Blocks.POWDER_SNOW_CAULDRON, (ItemConvertible)Blocks.CAULDRON);
/*  715 */     addDrop(Blocks.BIG_DRIPLEAF_STEM, (ItemConvertible)Blocks.BIG_DRIPLEAF);
/*  716 */     addDrop(Blocks.STONE, block -> drops(block, (ItemConvertible)Blocks.COBBLESTONE));
/*  717 */     addDrop(Blocks.DEEPSLATE, block -> drops(block, (ItemConvertible)Blocks.COBBLED_DEEPSLATE));
/*  718 */     addDrop(Blocks.GRASS_BLOCK, block -> drops(block, (ItemConvertible)Blocks.DIRT));
/*  719 */     addDrop(Blocks.PODZOL, block -> drops(block, (ItemConvertible)Blocks.DIRT));
/*  720 */     addDrop(Blocks.MYCELIUM, block -> drops(block, (ItemConvertible)Blocks.DIRT));
/*  721 */     addDrop(Blocks.TUBE_CORAL_BLOCK, block -> drops(block, (ItemConvertible)Blocks.DEAD_TUBE_CORAL_BLOCK));
/*  722 */     addDrop(Blocks.BRAIN_CORAL_BLOCK, block -> drops(block, (ItemConvertible)Blocks.DEAD_BRAIN_CORAL_BLOCK));
/*  723 */     addDrop(Blocks.BUBBLE_CORAL_BLOCK, block -> drops(block, (ItemConvertible)Blocks.DEAD_BUBBLE_CORAL_BLOCK));
/*  724 */     addDrop(Blocks.FIRE_CORAL_BLOCK, block -> drops(block, (ItemConvertible)Blocks.DEAD_FIRE_CORAL_BLOCK));
/*  725 */     addDrop(Blocks.HORN_CORAL_BLOCK, block -> drops(block, (ItemConvertible)Blocks.DEAD_HORN_CORAL_BLOCK));
/*  726 */     addDrop(Blocks.CRIMSON_NYLIUM, block -> drops(block, (ItemConvertible)Blocks.NETHERRACK));
/*  727 */     addDrop(Blocks.WARPED_NYLIUM, block -> drops(block, (ItemConvertible)Blocks.NETHERRACK));
/*  728 */     addDrop(Blocks.BOOKSHELF, block -> drops(block, (ItemConvertible)Items.BOOK, (LootNumberProvider)ConstantLootNumberProvider.create(3.0F)));
/*  729 */     addDrop(Blocks.CLAY, block -> drops(block, (ItemConvertible)Items.CLAY_BALL, (LootNumberProvider)ConstantLootNumberProvider.create(4.0F)));
/*  730 */     addDrop(Blocks.ENDER_CHEST, block -> drops(block, (ItemConvertible)Blocks.OBSIDIAN, (LootNumberProvider)ConstantLootNumberProvider.create(8.0F)));
/*  731 */     addDrop(Blocks.SNOW_BLOCK, block -> drops(block, (ItemConvertible)Items.SNOWBALL, (LootNumberProvider)ConstantLootNumberProvider.create(4.0F)));
/*  732 */     addDrop(Blocks.CHORUS_PLANT, drops((ItemConvertible)Items.CHORUS_FRUIT, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)));
/*  733 */     addPottedPlantDrops(Blocks.POTTED_OAK_SAPLING);
/*  734 */     addPottedPlantDrops(Blocks.POTTED_SPRUCE_SAPLING);
/*  735 */     addPottedPlantDrops(Blocks.POTTED_BIRCH_SAPLING);
/*  736 */     addPottedPlantDrops(Blocks.POTTED_JUNGLE_SAPLING);
/*  737 */     addPottedPlantDrops(Blocks.POTTED_ACACIA_SAPLING);
/*  738 */     addPottedPlantDrops(Blocks.POTTED_DARK_OAK_SAPLING);
/*  739 */     addPottedPlantDrops(Blocks.POTTED_PALE_OAK_SAPLING);
/*  740 */     addPottedPlantDrops(Blocks.POTTED_MANGROVE_PROPAGULE);
/*  741 */     addPottedPlantDrops(Blocks.POTTED_CHERRY_SAPLING);
/*  742 */     addPottedPlantDrops(Blocks.POTTED_FERN);
/*  743 */     addPottedPlantDrops(Blocks.POTTED_DANDELION);
/*  744 */     addPottedPlantDrops(Blocks.POTTED_POPPY);
/*  745 */     addPottedPlantDrops(Blocks.POTTED_OPEN_EYEBLOSSOM);
/*  746 */     addPottedPlantDrops(Blocks.POTTED_CLOSED_EYEBLOSSOM);
/*  747 */     addPottedPlantDrops(Blocks.POTTED_BLUE_ORCHID);
/*  748 */     addPottedPlantDrops(Blocks.POTTED_ALLIUM);
/*  749 */     addPottedPlantDrops(Blocks.POTTED_AZURE_BLUET);
/*  750 */     addPottedPlantDrops(Blocks.POTTED_RED_TULIP);
/*  751 */     addPottedPlantDrops(Blocks.POTTED_ORANGE_TULIP);
/*  752 */     addPottedPlantDrops(Blocks.POTTED_WHITE_TULIP);
/*  753 */     addPottedPlantDrops(Blocks.POTTED_PINK_TULIP);
/*  754 */     addPottedPlantDrops(Blocks.POTTED_OXEYE_DAISY);
/*  755 */     addPottedPlantDrops(Blocks.POTTED_CORNFLOWER);
/*  756 */     addPottedPlantDrops(Blocks.POTTED_LILY_OF_THE_VALLEY);
/*  757 */     addPottedPlantDrops(Blocks.POTTED_WITHER_ROSE);
/*  758 */     addPottedPlantDrops(Blocks.POTTED_RED_MUSHROOM);
/*  759 */     addPottedPlantDrops(Blocks.POTTED_BROWN_MUSHROOM);
/*  760 */     addPottedPlantDrops(Blocks.POTTED_DEAD_BUSH);
/*  761 */     addPottedPlantDrops(Blocks.POTTED_CACTUS);
/*  762 */     addPottedPlantDrops(Blocks.POTTED_BAMBOO);
/*  763 */     addPottedPlantDrops(Blocks.POTTED_CRIMSON_FUNGUS);
/*  764 */     addPottedPlantDrops(Blocks.POTTED_WARPED_FUNGUS);
/*  765 */     addPottedPlantDrops(Blocks.POTTED_CRIMSON_ROOTS);
/*  766 */     addPottedPlantDrops(Blocks.POTTED_WARPED_ROOTS);
/*  767 */     addPottedPlantDrops(Blocks.POTTED_AZALEA_BUSH);
/*  768 */     addPottedPlantDrops(Blocks.POTTED_FLOWERING_AZALEA_BUSH);
/*  769 */     addPottedPlantDrops(Blocks.POTTED_TORCHFLOWER);
/*  770 */     addDrop(Blocks.OAK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  771 */     addDrop(Blocks.PETRIFIED_OAK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  772 */     addDrop(Blocks.SPRUCE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  773 */     addDrop(Blocks.BIRCH_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  774 */     addDrop(Blocks.JUNGLE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  775 */     addDrop(Blocks.ACACIA_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  776 */     addDrop(Blocks.DARK_OAK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  777 */     addDrop(Blocks.PALE_OAK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  778 */     addDrop(Blocks.MANGROVE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  779 */     addDrop(Blocks.CHERRY_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  780 */     addDrop(Blocks.BAMBOO_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  781 */     addDrop(Blocks.BAMBOO_MOSAIC_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  782 */     addDrop(Blocks.BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  783 */     addDrop(Blocks.COBBLESTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  784 */     addDrop(Blocks.DARK_PRISMARINE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  785 */     addDrop(Blocks.NETHER_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  786 */     addDrop(Blocks.PRISMARINE_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  787 */     addDrop(Blocks.PRISMARINE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  788 */     addDrop(Blocks.PURPUR_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  789 */     addDrop(Blocks.QUARTZ_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  790 */     addDrop(Blocks.RED_SANDSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  791 */     addDrop(Blocks.SANDSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  792 */     addDrop(Blocks.CUT_RED_SANDSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  793 */     addDrop(Blocks.CUT_SANDSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  794 */     addDrop(Blocks.STONE_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  795 */     addDrop(Blocks.STONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  796 */     addDrop(Blocks.SMOOTH_STONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  797 */     addDrop(Blocks.POLISHED_GRANITE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  798 */     addDrop(Blocks.SMOOTH_RED_SANDSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  799 */     addDrop(Blocks.MOSSY_STONE_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  800 */     addDrop(Blocks.POLISHED_DIORITE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  801 */     addDrop(Blocks.MOSSY_COBBLESTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  802 */     addDrop(Blocks.END_STONE_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  803 */     addDrop(Blocks.SMOOTH_SANDSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  804 */     addDrop(Blocks.SMOOTH_QUARTZ_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  805 */     addDrop(Blocks.GRANITE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  806 */     addDrop(Blocks.ANDESITE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  807 */     addDrop(Blocks.RED_NETHER_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  808 */     addDrop(Blocks.POLISHED_ANDESITE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  809 */     addDrop(Blocks.DIORITE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  810 */     addDrop(Blocks.CRIMSON_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  811 */     addDrop(Blocks.WARPED_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  812 */     addDrop(Blocks.BLACKSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  813 */     addDrop(Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  814 */     addDrop(Blocks.POLISHED_BLACKSTONE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  815 */     addDrop(Blocks.OXIDIZED_CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  816 */     addDrop(Blocks.WEATHERED_CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  817 */     addDrop(Blocks.EXPOSED_CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  818 */     addDrop(Blocks.CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  819 */     addDrop(Blocks.WAXED_OXIDIZED_CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  820 */     addDrop(Blocks.WAXED_WEATHERED_CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  821 */     addDrop(Blocks.WAXED_EXPOSED_CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  822 */     addDrop(Blocks.WAXED_CUT_COPPER_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  823 */     addDrop(Blocks.COBBLED_DEEPSLATE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  824 */     addDrop(Blocks.POLISHED_DEEPSLATE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  825 */     addDrop(Blocks.DEEPSLATE_TILE_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  826 */     addDrop(Blocks.DEEPSLATE_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  827 */     addDrop(Blocks.MUD_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  828 */     addDrop(Blocks.RESIN_BRICK_SLAB, block -> vanillaBlockLootTableGenerator.slabDrops(block));
/*  829 */     addDrop(Blocks.OAK_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  830 */     addDrop(Blocks.SPRUCE_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  831 */     addDrop(Blocks.BIRCH_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  832 */     addDrop(Blocks.JUNGLE_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  833 */     addDrop(Blocks.ACACIA_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  834 */     addDrop(Blocks.DARK_OAK_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  835 */     addDrop(Blocks.PALE_OAK_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  836 */     addDrop(Blocks.MANGROVE_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  837 */     addDrop(Blocks.CHERRY_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  838 */     addDrop(Blocks.BAMBOO_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  839 */     addDrop(Blocks.WARPED_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  840 */     addDrop(Blocks.CRIMSON_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  841 */     addDrop(Blocks.IRON_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  842 */     addDrop(Blocks.COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  843 */     addDrop(Blocks.EXPOSED_COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  844 */     addDrop(Blocks.WEATHERED_COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  845 */     addDrop(Blocks.OXIDIZED_COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  846 */     addDrop(Blocks.WAXED_COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  847 */     addDrop(Blocks.WAXED_EXPOSED_COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  848 */     addDrop(Blocks.WAXED_WEATHERED_COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  849 */     addDrop(Blocks.WAXED_OXIDIZED_COPPER_DOOR, block -> vanillaBlockLootTableGenerator.doorDrops(block));
/*  850 */     addDrop(Blocks.BLACK_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  851 */     addDrop(Blocks.BLUE_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  852 */     addDrop(Blocks.BROWN_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  853 */     addDrop(Blocks.CYAN_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  854 */     addDrop(Blocks.GRAY_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  855 */     addDrop(Blocks.GREEN_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  856 */     addDrop(Blocks.LIGHT_BLUE_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  857 */     addDrop(Blocks.LIGHT_GRAY_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  858 */     addDrop(Blocks.LIME_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  859 */     addDrop(Blocks.MAGENTA_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  860 */     addDrop(Blocks.PURPLE_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  861 */     addDrop(Blocks.ORANGE_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  862 */     addDrop(Blocks.PINK_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  863 */     addDrop(Blocks.RED_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  864 */     addDrop(Blocks.WHITE_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  865 */     addDrop(Blocks.YELLOW_BED, block -> dropsWithProperty(block, (Property)BedBlock.PART, (Comparable)BedPart.HEAD));
/*  866 */     addDrop(Blocks.LILAC, block -> dropsWithProperty(block, (Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER));
/*  867 */     addDrop(Blocks.SUNFLOWER, block -> dropsWithProperty(block, (Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER));
/*  868 */     addDrop(Blocks.PEONY, block -> dropsWithProperty(block, (Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER));
/*  869 */     addDrop(Blocks.ROSE_BUSH, block -> dropsWithProperty(block, (Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER));
/*  870 */     addDrop(Blocks.TNT, LootTable.builder()
/*      */ 
/*      */ 
/*      */         
/*  874 */         .pool((LootPool.Builder)addSurvivesExplosionCondition((ItemConvertible)Blocks.TNT, (LootConditionConsumingBuilder)LootPool.builder()
/*      */ 
/*      */             
/*  877 */             .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  878 */             .with(ItemEntry.builder((ItemConvertible)Blocks.TNT)
/*      */               
/*  880 */               .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(Blocks.TNT).properties(StatePredicate.Builder.create().exactMatch((Property)TntBlock.UNSTABLE, false)))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  887 */     addDrop(Blocks.COCOA, block -> LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.COCOA_BEANS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(3.0F)).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)CocoaBlock.AGE, 2))))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  905 */     addDrop(Blocks.SEA_PICKLE, block -> LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)Blocks.SEA_PICKLE, ItemEntry.builder((ItemConvertible)block).apply(List.of(Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4)), ())))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  926 */     addDrop(Blocks.COMPOSTER, block -> LootTable.builder().pool(LootPool.builder().with((LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.COMPOSTER)))).pool(LootPool.builder().with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE_MEAL)).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)ComposterBlock.LEVEL, 8)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  934 */     addDrop(Blocks.CAVE_VINES, block -> vanillaBlockLootTableGenerator.glowBerryDrops(block));
/*  935 */     addDrop(Blocks.CAVE_VINES_PLANT, block -> vanillaBlockLootTableGenerator.glowBerryDrops(block));
/*  936 */     addDrop(Blocks.CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  937 */     addDrop(Blocks.WHITE_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  938 */     addDrop(Blocks.ORANGE_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  939 */     addDrop(Blocks.MAGENTA_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  940 */     addDrop(Blocks.LIGHT_BLUE_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  941 */     addDrop(Blocks.YELLOW_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  942 */     addDrop(Blocks.LIME_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  943 */     addDrop(Blocks.PINK_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  944 */     addDrop(Blocks.GRAY_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  945 */     addDrop(Blocks.LIGHT_GRAY_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  946 */     addDrop(Blocks.CYAN_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  947 */     addDrop(Blocks.PURPLE_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  948 */     addDrop(Blocks.BLUE_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  949 */     addDrop(Blocks.BROWN_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  950 */     addDrop(Blocks.GREEN_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  951 */     addDrop(Blocks.RED_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  952 */     addDrop(Blocks.BLACK_CANDLE, block -> vanillaBlockLootTableGenerator.candleDrops(block));
/*  953 */     addDrop(Blocks.BEACON, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  954 */     addDrop(Blocks.BREWING_STAND, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  955 */     addDrop(Blocks.CHEST, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  956 */     addDrop(Blocks.DISPENSER, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  957 */     addDrop(Blocks.DROPPER, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  958 */     addDrop(Blocks.ENCHANTING_TABLE, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  959 */     addDrop(Blocks.FURNACE, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  960 */     addDrop(Blocks.HOPPER, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  961 */     addDrop(Blocks.TRAPPED_CHEST, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  962 */     addDrop(Blocks.SMOKER, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  963 */     addDrop(Blocks.BLAST_FURNACE, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  964 */     addDrop(Blocks.BARREL, block -> vanillaBlockLootTableGenerator.nameableContainerDrops(block));
/*  965 */     addDrop(Blocks.CARTOGRAPHY_TABLE);
/*  966 */     addDrop(Blocks.FLETCHING_TABLE);
/*  967 */     addDrop(Blocks.GRINDSTONE);
/*  968 */     addDrop(Blocks.LECTERN);
/*  969 */     addDrop(Blocks.SMITHING_TABLE);
/*  970 */     addDrop(Blocks.STONECUTTER);
/*  971 */     addDrop(Blocks.BELL, this::drops);
/*  972 */     addDrop(Blocks.LANTERN, this::drops);
/*  973 */     addDrop(Blocks.SOUL_LANTERN, this::drops);
/*  974 */     addDrop(Blocks.SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  975 */     addDrop(Blocks.BLACK_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  976 */     addDrop(Blocks.BLUE_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  977 */     addDrop(Blocks.BROWN_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  978 */     addDrop(Blocks.CYAN_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  979 */     addDrop(Blocks.GRAY_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  980 */     addDrop(Blocks.GREEN_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  981 */     addDrop(Blocks.LIGHT_BLUE_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  982 */     addDrop(Blocks.LIGHT_GRAY_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  983 */     addDrop(Blocks.LIME_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  984 */     addDrop(Blocks.MAGENTA_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  985 */     addDrop(Blocks.ORANGE_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  986 */     addDrop(Blocks.PINK_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  987 */     addDrop(Blocks.PURPLE_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  988 */     addDrop(Blocks.RED_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  989 */     addDrop(Blocks.WHITE_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  990 */     addDrop(Blocks.YELLOW_SHULKER_BOX, block -> vanillaBlockLootTableGenerator.shulkerBoxDrops(block));
/*  991 */     addDrop(Blocks.BLACK_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  992 */     addDrop(Blocks.BLUE_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  993 */     addDrop(Blocks.BROWN_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  994 */     addDrop(Blocks.CYAN_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  995 */     addDrop(Blocks.GRAY_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  996 */     addDrop(Blocks.GREEN_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  997 */     addDrop(Blocks.LIGHT_BLUE_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  998 */     addDrop(Blocks.LIGHT_GRAY_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*  999 */     addDrop(Blocks.LIME_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/* 1000 */     addDrop(Blocks.MAGENTA_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/* 1001 */     addDrop(Blocks.ORANGE_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/* 1002 */     addDrop(Blocks.PINK_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/* 1003 */     addDrop(Blocks.PURPLE_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/* 1004 */     addDrop(Blocks.RED_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/* 1005 */     addDrop(Blocks.WHITE_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/* 1006 */     addDrop(Blocks.YELLOW_BANNER, block -> vanillaBlockLootTableGenerator.bannerDrops(block));
/*      */ 
/*      */     
/* 1009 */     addDrop(Blocks.PLAYER_HEAD, block -> LootTable.builder().pool((LootPool.Builder)addSurvivesExplosionCondition((ItemConvertible)block, (LootConditionConsumingBuilder)LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)block).apply((LootFunction.Builder)CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY).include(DataComponentTypes.PROFILE).include(DataComponentTypes.NOTE_BLOCK_SOUND).include(DataComponentTypes.CUSTOM_NAME))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1027 */     addDrop(Blocks.BEE_NEST, block -> vanillaBlockLootTableGenerator.beeNestDrops(block));
/* 1028 */     addDrop(Blocks.BEEHIVE, block -> vanillaBlockLootTableGenerator.beehiveDrops(block));
/* 1029 */     addDrop(Blocks.OAK_LEAVES, block -> oakLeavesDrops(block, Blocks.OAK_SAPLING, SAPLING_DROP_CHANCE));
/* 1030 */     addDrop(Blocks.SPRUCE_LEAVES, block -> leavesDrops(block, Blocks.SPRUCE_SAPLING, SAPLING_DROP_CHANCE));
/* 1031 */     addDrop(Blocks.BIRCH_LEAVES, block -> leavesDrops(block, Blocks.BIRCH_SAPLING, SAPLING_DROP_CHANCE));
/* 1032 */     addDrop(Blocks.JUNGLE_LEAVES, block -> leavesDrops(block, Blocks.JUNGLE_SAPLING, JUNGLE_SAPLING_DROP_CHANCE));
/* 1033 */     addDrop(Blocks.ACACIA_LEAVES, block -> leavesDrops(block, Blocks.ACACIA_SAPLING, SAPLING_DROP_CHANCE));
/* 1034 */     addDrop(Blocks.DARK_OAK_LEAVES, block -> oakLeavesDrops(block, Blocks.DARK_OAK_SAPLING, SAPLING_DROP_CHANCE));
/* 1035 */     addDrop(Blocks.PALE_OAK_LEAVES, block -> leavesDrops(block, Blocks.PALE_OAK_SAPLING, SAPLING_DROP_CHANCE));
/* 1036 */     addDrop(Blocks.CHERRY_LEAVES, block -> leavesDrops(block, Blocks.CHERRY_SAPLING, SAPLING_DROP_CHANCE));
/* 1037 */     addDrop(Blocks.AZALEA_LEAVES, block -> leavesDrops(block, Blocks.AZALEA, SAPLING_DROP_CHANCE));
/* 1038 */     addDrop(Blocks.FLOWERING_AZALEA_LEAVES, block -> leavesDrops(block, Blocks.FLOWERING_AZALEA, SAPLING_DROP_CHANCE));
/* 1039 */     BlockStatePropertyLootCondition.Builder builder1 = BlockStatePropertyLootCondition.builder(Blocks.BEETROOTS).properties(StatePredicate.Builder.create().exactMatch((Property)BeetrootsBlock.AGE, 3));
/*      */     
/* 1041 */     addDrop(Blocks.BEETROOTS, cropDrops(Blocks.BEETROOTS, Items.BEETROOT, Items.BEETROOT_SEEDS, (LootCondition.Builder)builder1));
/* 1042 */     BlockStatePropertyLootCondition.Builder builder2 = BlockStatePropertyLootCondition.builder(Blocks.WHEAT).properties(StatePredicate.Builder.create().exactMatch((Property)CropBlock.AGE, 7));
/*      */     
/* 1044 */     addDrop(Blocks.WHEAT, cropDrops(Blocks.WHEAT, Items.WHEAT, Items.WHEAT_SEEDS, (LootCondition.Builder)builder2));
/* 1045 */     BlockStatePropertyLootCondition.Builder builder3 = BlockStatePropertyLootCondition.builder(Blocks.CARROTS).properties(StatePredicate.Builder.create().exactMatch((Property)CarrotsBlock.AGE, 7));
/*      */     
/* 1047 */     BlockStatePropertyLootCondition.Builder builder4 = BlockStatePropertyLootCondition.builder(Blocks.MANGROVE_PROPAGULE).properties(StatePredicate.Builder.create().exactMatch((Property)PropaguleBlock.AGE, 4));
/*      */ 
/*      */ 
/*      */     
/* 1051 */     addDrop(Blocks.MANGROVE_PROPAGULE, (LootTable.Builder)applyExplosionDecay((ItemConvertible)Blocks.MANGROVE_PROPAGULE, (LootFunctionConsumingBuilder)LootTable.builder()
/* 1052 */           .pool(LootPool.builder().conditionally((LootCondition.Builder)builder4).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MANGROVE_PROPAGULE)))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1057 */     addDrop(Blocks.TORCHFLOWER_CROP, (LootTable.Builder)applyExplosionDecay((ItemConvertible)Blocks.TORCHFLOWER_CROP, (LootFunctionConsumingBuilder)LootTable.builder().pool(LootPool.builder().with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TORCHFLOWER_SEEDS)))));
/*      */     
/* 1059 */     addDrop(Blocks.SNIFFER_EGG);
/* 1060 */     addDrop(Blocks.DRIED_GHAST);
/* 1061 */     addDrop(Blocks.PITCHER_CROP, block -> pitcherCropDrops());
/* 1062 */     addDrop(Blocks.PITCHER_PLANT);
/*      */ 
/*      */     
/* 1065 */     addDrop(Blocks.PITCHER_PLANT, (LootTable.Builder)applyExplosionDecay((ItemConvertible)Blocks.PITCHER_PLANT, (LootFunctionConsumingBuilder)LootTable.builder()
/*      */ 
/*      */           
/* 1068 */           .pool(LootPool.builder()
/*      */             
/* 1070 */             .with(ItemEntry.builder((ItemConvertible)Items.PITCHER_PLANT)
/*      */ 
/*      */ 
/*      */               
/* 1074 */               .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(Blocks.PITCHER_PLANT).properties(StatePredicate.Builder.create().exactMatch((Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER)))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1082 */     addDrop(Blocks.CARROTS, (LootTable.Builder)applyExplosionDecay((ItemConvertible)Blocks.CARROTS, (LootFunctionConsumingBuilder)LootTable.builder()
/*      */ 
/*      */           
/* 1085 */           .pool(LootPool.builder().with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT)))
/* 1086 */           .pool(LootPool.builder()
/*      */             
/* 1088 */             .conditionally((LootCondition.Builder)builder3)
/* 1089 */             .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT).apply((LootFunction.Builder)ApplyBonusLootFunction.binomialWithBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))))));
/*      */ 
/*      */ 
/*      */     
/* 1093 */     BlockStatePropertyLootCondition.Builder builder5 = BlockStatePropertyLootCondition.builder(Blocks.POTATOES).properties(StatePredicate.Builder.create().exactMatch((Property)PotatoesBlock.AGE, 7));
/*      */ 
/*      */ 
/*      */     
/* 1097 */     addDrop(Blocks.POTATOES, (LootTable.Builder)applyExplosionDecay((ItemConvertible)Blocks.POTATOES, (LootFunctionConsumingBuilder)LootTable.builder()
/*      */ 
/*      */           
/* 1100 */           .pool(LootPool.builder().with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO)))
/* 1101 */           .pool(LootPool.builder()
/*      */             
/* 1103 */             .conditionally((LootCondition.Builder)builder5)
/* 1104 */             .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).apply((LootFunction.Builder)ApplyBonusLootFunction.binomialWithBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))))
/*      */           
/* 1106 */           .pool(LootPool.builder().conditionally((LootCondition.Builder)builder5).with(ItemEntry.builder((ItemConvertible)Items.POISONOUS_POTATO).conditionally(RandomChanceLootCondition.builder(0.02F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1111 */     addDrop(Blocks.SWEET_BERRY_BUSH, block -> (LootTable.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)LootTable.builder().pool(LootPool.builder().conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(Blocks.SWEET_BERRY_BUSH).properties(StatePredicate.Builder.create().exactMatch((Property)SweetBerryBushBlock.AGE, 3))).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SWEET_BERRIES)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE)))).pool(LootPool.builder().conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(Blocks.SWEET_BERRY_BUSH).properties(StatePredicate.Builder.create().exactMatch((Property)SweetBerryBushBlock.AGE, 2))).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SWEET_BERRIES)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1134 */     addDrop(Blocks.BROWN_MUSHROOM_BLOCK, block -> mushroomBlockDrops(block, (ItemConvertible)Blocks.BROWN_MUSHROOM));
/* 1135 */     addDrop(Blocks.RED_MUSHROOM_BLOCK, block -> mushroomBlockDrops(block, (ItemConvertible)Blocks.RED_MUSHROOM));
/* 1136 */     addDrop(Blocks.COAL_ORE, block -> oreDrops(block, Items.COAL));
/* 1137 */     addDrop(Blocks.DEEPSLATE_COAL_ORE, block -> oreDrops(block, Items.COAL));
/* 1138 */     addDrop(Blocks.EMERALD_ORE, block -> oreDrops(block, Items.EMERALD));
/* 1139 */     addDrop(Blocks.DEEPSLATE_EMERALD_ORE, block -> oreDrops(block, Items.EMERALD));
/* 1140 */     addDrop(Blocks.NETHER_QUARTZ_ORE, block -> oreDrops(block, Items.QUARTZ));
/* 1141 */     addDrop(Blocks.DIAMOND_ORE, block -> oreDrops(block, Items.DIAMOND));
/* 1142 */     addDrop(Blocks.DEEPSLATE_DIAMOND_ORE, block -> oreDrops(block, Items.DIAMOND));
/* 1143 */     addDrop(Blocks.COPPER_ORE, block -> vanillaBlockLootTableGenerator.copperOreDrops(block));
/* 1144 */     addDrop(Blocks.DEEPSLATE_COPPER_ORE, block -> vanillaBlockLootTableGenerator.copperOreDrops(block));
/* 1145 */     addDrop(Blocks.IRON_ORE, block -> oreDrops(block, Items.RAW_IRON));
/* 1146 */     addDrop(Blocks.DEEPSLATE_IRON_ORE, block -> oreDrops(block, Items.RAW_IRON));
/* 1147 */     addDrop(Blocks.GOLD_ORE, block -> oreDrops(block, Items.RAW_GOLD));
/* 1148 */     addDrop(Blocks.DEEPSLATE_GOLD_ORE, block -> oreDrops(block, Items.RAW_GOLD));
/*      */ 
/*      */     
/* 1151 */     addDrop(Blocks.NETHER_GOLD_ORE, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.oreDrops((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1161 */     addDrop(Blocks.LAPIS_ORE, block -> vanillaBlockLootTableGenerator.lapisOreDrops(block));
/* 1162 */     addDrop(Blocks.DEEPSLATE_LAPIS_ORE, block -> vanillaBlockLootTableGenerator.lapisOreDrops(block));
/*      */ 
/*      */     
/* 1165 */     addDrop(Blocks.COBWEB, block -> dropsWithSilkTouchOrShears(block, (LootPoolEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)block, (LootConditionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.STRING))));
/*      */ 
/*      */ 
/*      */     
/* 1169 */     addDrop(Blocks.DEAD_BUSH, block -> dropsWithShears(block, (LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.STICK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1176 */     addDrop(Blocks.SHORT_DRY_GRASS, block -> vanillaBlockLootTableGenerator.dropsWithSilkTouchOrShears(block));
/* 1177 */     addDrop(Blocks.TALL_DRY_GRASS, block -> vanillaBlockLootTableGenerator.dropsWithSilkTouchOrShears(block));
/* 1178 */     addDrop(Blocks.BUSH, block -> vanillaBlockLootTableGenerator.dropsWithSilkTouchOrShears(block));
/* 1179 */     addDrop(Blocks.NETHER_SPROUTS, block -> vanillaBlockLootTableGenerator.dropsWithShears(block));
/* 1180 */     addDrop(Blocks.SEAGRASS, block -> vanillaBlockLootTableGenerator.dropsWithShears(block));
/* 1181 */     addDrop(Blocks.VINE, block -> vanillaBlockLootTableGenerator.dropsWithShears(block));
/* 1182 */     addDrop(Blocks.GLOW_LICHEN, block -> multifaceGrowthDrops(block, createWithShearsCondition()));
/* 1183 */     addDrop(Blocks.RESIN_CLUMP, block -> vanillaBlockLootTableGenerator.multifaceGrowthDrops(block));
/* 1184 */     addDrop(Blocks.HANGING_ROOTS, block -> vanillaBlockLootTableGenerator.dropsWithShears(block));
/* 1185 */     addDrop(Blocks.SMALL_DRIPLEAF, block -> vanillaBlockLootTableGenerator.dropsWithShears(block));
/* 1186 */     addDrop(Blocks.MANGROVE_LEAVES, block -> vanillaBlockLootTableGenerator.mangroveLeavesDrops(block));
/* 1187 */     addDrop(Blocks.TALL_SEAGRASS, seagrassDrops(Blocks.SEAGRASS));
/* 1188 */     addDrop(Blocks.LARGE_FERN, block -> tallPlantDrops(block, Blocks.FERN));
/* 1189 */     addDrop(Blocks.TALL_GRASS, block -> tallPlantDrops(block, Blocks.SHORT_GRASS));
/* 1190 */     addDrop(Blocks.MELON_STEM, block -> cropStemDrops(block, Items.MELON_SEEDS));
/* 1191 */     addDrop(Blocks.ATTACHED_MELON_STEM, block -> attachedCropStemDrops(block, Items.MELON_SEEDS));
/* 1192 */     addDrop(Blocks.PUMPKIN_STEM, block -> cropStemDrops(block, Items.PUMPKIN_SEEDS));
/* 1193 */     addDrop(Blocks.ATTACHED_PUMPKIN_STEM, block -> attachedCropStemDrops(block, Items.PUMPKIN_SEEDS));
/*      */ 
/*      */     
/* 1196 */     addDrop(Blocks.CHORUS_FLOWER, block -> LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with(((LeafEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)block, (LootConditionConsumingBuilder)ItemEntry.builder((ItemConvertible)block))).conditionally(EntityPropertiesLootCondition.create(LootContext.EntityTarget.THIS)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1206 */     addDrop(Blocks.FERN, block -> vanillaBlockLootTableGenerator.shortPlantDrops(block));
/* 1207 */     addDrop(Blocks.SHORT_GRASS, block -> vanillaBlockLootTableGenerator.shortPlantDrops(block));
/*      */ 
/*      */     
/* 1210 */     addDrop(Blocks.GLOWSTONE, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.GLOWSTONE_DUST).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE))).apply((LootFunction.Builder)LimitCountLootFunction.builder(BoundedIntUnaryOperator.create(1, 4))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1223 */     addDrop(Blocks.MELON, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.MELON_SLICE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE))).apply((LootFunction.Builder)LimitCountLootFunction.builder(BoundedIntUnaryOperator.createMax(9))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1234 */     addDrop(Blocks.REDSTONE_ORE, block -> vanillaBlockLootTableGenerator.redstoneOreDrops(block));
/* 1235 */     addDrop(Blocks.DEEPSLATE_REDSTONE_ORE, block -> vanillaBlockLootTableGenerator.redstoneOreDrops(block));
/*      */ 
/*      */     
/* 1238 */     addDrop(Blocks.SEA_LANTERN, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.PRISMARINE_CRYSTALS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE))).apply((LootFunction.Builder)LimitCountLootFunction.builder(BoundedIntUnaryOperator.create(1, 5))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1251 */     addDrop(Blocks.CREAKING_HEART, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.RESIN_CLUMP).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE))).apply((LootFunction.Builder)LimitCountLootFunction.builder(BoundedIntUnaryOperator.createMax(9))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1264 */     addDrop(Blocks.NETHER_WART, block -> LootTable.builder().pool((LootPool.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHER_WART).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F)).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)NetherWartBlock.AGE, 3)))).apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE)).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)NetherWartBlock.AGE, 3))))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1286 */     addDrop(Blocks.SNOW, block -> LootTable.builder().pool(LootPool.builder().conditionally(EntityPropertiesLootCondition.create(LootContext.EntityTarget.THIS)).with((LootPoolEntry.Builder)AlternativeEntry.builder(new LootPoolEntry.Builder[] { AlternativeEntry.builder(SnowBlock.LAYERS.getValues(), ()).conditionally(createWithoutSilkTouchCondition()), (LootPoolEntry.Builder)AlternativeEntry.builder(SnowBlock.LAYERS.getValues(), ()) }))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1313 */     addDrop(Blocks.GRAVEL, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)block, (LootConditionConsumingBuilder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLINT).conditionally(TableBonusLootCondition.builder((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), new float[] { 0.1F, 0.14285715F, 0.25F, 1.0F }))).alternatively((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)block)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1325 */     addDrop(Blocks.CAMPFIRE, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)block, (LootConditionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.CHARCOAL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1334 */     addDrop(Blocks.GILDED_BLACKSTONE, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)block, (LootConditionConsumingBuilder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).conditionally(TableBonusLootCondition.builder((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), new float[] { 0.1F, 0.14285715F, 0.25F, 1.0F }))).alternatively((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)block)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1347 */     addDrop(Blocks.SOUL_CAMPFIRE, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)block, (LootConditionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.SOUL_SOIL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1356 */     addDrop(Blocks.AMETHYST_CLUSTER, block -> dropsWithSilkTouch(block, (LootPoolEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Items.AMETHYST_SHARD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(4.0F))).apply((LootFunction.Builder)ApplyBonusLootFunction.oreDrops((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE))).conditionally(MatchToolLootCondition.builder(ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.CLUSTER_MAX_HARVESTABLES)))).alternatively((LootPoolEntry.Builder)applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder)ItemEntry.builder((ItemConvertible)Items.AMETHYST_SHARD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1369 */     addDropWithSilkTouch(Blocks.SMALL_AMETHYST_BUD);
/* 1370 */     addDropWithSilkTouch(Blocks.MEDIUM_AMETHYST_BUD);
/* 1371 */     addDropWithSilkTouch(Blocks.LARGE_AMETHYST_BUD);
/* 1372 */     addDropWithSilkTouch(Blocks.GLASS);
/* 1373 */     addDropWithSilkTouch(Blocks.WHITE_STAINED_GLASS);
/* 1374 */     addDropWithSilkTouch(Blocks.ORANGE_STAINED_GLASS);
/* 1375 */     addDropWithSilkTouch(Blocks.MAGENTA_STAINED_GLASS);
/* 1376 */     addDropWithSilkTouch(Blocks.LIGHT_BLUE_STAINED_GLASS);
/* 1377 */     addDropWithSilkTouch(Blocks.YELLOW_STAINED_GLASS);
/* 1378 */     addDropWithSilkTouch(Blocks.LIME_STAINED_GLASS);
/* 1379 */     addDropWithSilkTouch(Blocks.PINK_STAINED_GLASS);
/* 1380 */     addDropWithSilkTouch(Blocks.GRAY_STAINED_GLASS);
/* 1381 */     addDropWithSilkTouch(Blocks.LIGHT_GRAY_STAINED_GLASS);
/* 1382 */     addDropWithSilkTouch(Blocks.CYAN_STAINED_GLASS);
/* 1383 */     addDropWithSilkTouch(Blocks.PURPLE_STAINED_GLASS);
/* 1384 */     addDropWithSilkTouch(Blocks.BLUE_STAINED_GLASS);
/* 1385 */     addDropWithSilkTouch(Blocks.BROWN_STAINED_GLASS);
/* 1386 */     addDropWithSilkTouch(Blocks.GREEN_STAINED_GLASS);
/* 1387 */     addDropWithSilkTouch(Blocks.RED_STAINED_GLASS);
/* 1388 */     addDropWithSilkTouch(Blocks.BLACK_STAINED_GLASS);
/* 1389 */     addDropWithSilkTouch(Blocks.GLASS_PANE);
/* 1390 */     addDropWithSilkTouch(Blocks.WHITE_STAINED_GLASS_PANE);
/* 1391 */     addDropWithSilkTouch(Blocks.ORANGE_STAINED_GLASS_PANE);
/* 1392 */     addDropWithSilkTouch(Blocks.MAGENTA_STAINED_GLASS_PANE);
/* 1393 */     addDropWithSilkTouch(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE);
/* 1394 */     addDropWithSilkTouch(Blocks.YELLOW_STAINED_GLASS_PANE);
/* 1395 */     addDropWithSilkTouch(Blocks.LIME_STAINED_GLASS_PANE);
/* 1396 */     addDropWithSilkTouch(Blocks.PINK_STAINED_GLASS_PANE);
/* 1397 */     addDropWithSilkTouch(Blocks.GRAY_STAINED_GLASS_PANE);
/* 1398 */     addDropWithSilkTouch(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE);
/* 1399 */     addDropWithSilkTouch(Blocks.CYAN_STAINED_GLASS_PANE);
/* 1400 */     addDropWithSilkTouch(Blocks.PURPLE_STAINED_GLASS_PANE);
/* 1401 */     addDropWithSilkTouch(Blocks.BLUE_STAINED_GLASS_PANE);
/* 1402 */     addDropWithSilkTouch(Blocks.BROWN_STAINED_GLASS_PANE);
/* 1403 */     addDropWithSilkTouch(Blocks.GREEN_STAINED_GLASS_PANE);
/* 1404 */     addDropWithSilkTouch(Blocks.RED_STAINED_GLASS_PANE);
/* 1405 */     addDropWithSilkTouch(Blocks.BLACK_STAINED_GLASS_PANE);
/* 1406 */     addDropWithSilkTouch(Blocks.ICE);
/* 1407 */     addDropWithSilkTouch(Blocks.PACKED_ICE);
/* 1408 */     addDropWithSilkTouch(Blocks.BLUE_ICE);
/* 1409 */     addDropWithSilkTouch(Blocks.TURTLE_EGG);
/* 1410 */     addDropWithSilkTouch(Blocks.MUSHROOM_STEM);
/* 1411 */     addDropWithSilkTouch(Blocks.DEAD_TUBE_CORAL);
/* 1412 */     addDropWithSilkTouch(Blocks.DEAD_BRAIN_CORAL);
/* 1413 */     addDropWithSilkTouch(Blocks.DEAD_BUBBLE_CORAL);
/* 1414 */     addDropWithSilkTouch(Blocks.DEAD_FIRE_CORAL);
/* 1415 */     addDropWithSilkTouch(Blocks.DEAD_HORN_CORAL);
/* 1416 */     addDropWithSilkTouch(Blocks.TUBE_CORAL);
/* 1417 */     addDropWithSilkTouch(Blocks.BRAIN_CORAL);
/* 1418 */     addDropWithSilkTouch(Blocks.BUBBLE_CORAL);
/* 1419 */     addDropWithSilkTouch(Blocks.FIRE_CORAL);
/* 1420 */     addDropWithSilkTouch(Blocks.HORN_CORAL);
/* 1421 */     addDropWithSilkTouch(Blocks.DEAD_TUBE_CORAL_FAN);
/* 1422 */     addDropWithSilkTouch(Blocks.DEAD_BRAIN_CORAL_FAN);
/* 1423 */     addDropWithSilkTouch(Blocks.DEAD_BUBBLE_CORAL_FAN);
/* 1424 */     addDropWithSilkTouch(Blocks.DEAD_FIRE_CORAL_FAN);
/* 1425 */     addDropWithSilkTouch(Blocks.DEAD_HORN_CORAL_FAN);
/* 1426 */     addDropWithSilkTouch(Blocks.TUBE_CORAL_FAN);
/* 1427 */     addDropWithSilkTouch(Blocks.BRAIN_CORAL_FAN);
/* 1428 */     addDropWithSilkTouch(Blocks.BUBBLE_CORAL_FAN);
/* 1429 */     addDropWithSilkTouch(Blocks.FIRE_CORAL_FAN);
/* 1430 */     addDropWithSilkTouch(Blocks.HORN_CORAL_FAN);
/* 1431 */     addDropWithSilkTouch(Blocks.INFESTED_STONE, Blocks.STONE);
/* 1432 */     addDropWithSilkTouch(Blocks.INFESTED_COBBLESTONE, Blocks.COBBLESTONE);
/* 1433 */     addDropWithSilkTouch(Blocks.INFESTED_STONE_BRICKS, Blocks.STONE_BRICKS);
/* 1434 */     addDropWithSilkTouch(Blocks.INFESTED_MOSSY_STONE_BRICKS, Blocks.MOSSY_STONE_BRICKS);
/* 1435 */     addDropWithSilkTouch(Blocks.INFESTED_CRACKED_STONE_BRICKS, Blocks.CRACKED_STONE_BRICKS);
/* 1436 */     addDropWithSilkTouch(Blocks.INFESTED_CHISELED_STONE_BRICKS, Blocks.CHISELED_STONE_BRICKS);
/* 1437 */     addDropWithSilkTouch(Blocks.INFESTED_DEEPSLATE, Blocks.DEEPSLATE);
/* 1438 */     addVinePlantDrop(Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT);
/* 1439 */     addVinePlantDrop(Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT);
/* 1440 */     addDrop(Blocks.CAKE, dropsNothing());
/* 1441 */     addDrop(Blocks.CANDLE_CAKE, candleCakeDrops(Blocks.CANDLE));
/* 1442 */     addDrop(Blocks.WHITE_CANDLE_CAKE, candleCakeDrops(Blocks.WHITE_CANDLE));
/* 1443 */     addDrop(Blocks.ORANGE_CANDLE_CAKE, candleCakeDrops(Blocks.ORANGE_CANDLE));
/* 1444 */     addDrop(Blocks.MAGENTA_CANDLE_CAKE, candleCakeDrops(Blocks.MAGENTA_CANDLE));
/* 1445 */     addDrop(Blocks.LIGHT_BLUE_CANDLE_CAKE, candleCakeDrops(Blocks.LIGHT_BLUE_CANDLE));
/* 1446 */     addDrop(Blocks.YELLOW_CANDLE_CAKE, candleCakeDrops(Blocks.YELLOW_CANDLE));
/* 1447 */     addDrop(Blocks.LIME_CANDLE_CAKE, candleCakeDrops(Blocks.LIME_CANDLE));
/* 1448 */     addDrop(Blocks.PINK_CANDLE_CAKE, candleCakeDrops(Blocks.PINK_CANDLE));
/* 1449 */     addDrop(Blocks.GRAY_CANDLE_CAKE, candleCakeDrops(Blocks.GRAY_CANDLE));
/* 1450 */     addDrop(Blocks.LIGHT_GRAY_CANDLE_CAKE, candleCakeDrops(Blocks.LIGHT_GRAY_CANDLE));
/* 1451 */     addDrop(Blocks.CYAN_CANDLE_CAKE, candleCakeDrops(Blocks.CYAN_CANDLE));
/* 1452 */     addDrop(Blocks.PURPLE_CANDLE_CAKE, candleCakeDrops(Blocks.PURPLE_CANDLE));
/* 1453 */     addDrop(Blocks.BLUE_CANDLE_CAKE, candleCakeDrops(Blocks.BLUE_CANDLE));
/* 1454 */     addDrop(Blocks.BROWN_CANDLE_CAKE, candleCakeDrops(Blocks.BROWN_CANDLE));
/* 1455 */     addDrop(Blocks.GREEN_CANDLE_CAKE, candleCakeDrops(Blocks.GREEN_CANDLE));
/* 1456 */     addDrop(Blocks.RED_CANDLE_CAKE, candleCakeDrops(Blocks.RED_CANDLE));
/* 1457 */     addDrop(Blocks.BLACK_CANDLE_CAKE, candleCakeDrops(Blocks.BLACK_CANDLE));
/* 1458 */     addDrop(Blocks.FROSTED_ICE, dropsNothing());
/* 1459 */     addDrop(Blocks.SPAWNER, dropsNothing());
/* 1460 */     addDrop(Blocks.TRIAL_SPAWNER, dropsNothing());
/* 1461 */     addDrop(Blocks.VAULT, dropsNothing());
/* 1462 */     addDrop(Blocks.FIRE, dropsNothing());
/* 1463 */     addDrop(Blocks.SOUL_FIRE, dropsNothing());
/* 1464 */     addDrop(Blocks.NETHER_PORTAL, dropsNothing());
/* 1465 */     addDrop(Blocks.BUDDING_AMETHYST, dropsNothing());
/* 1466 */     addDrop(Blocks.POWDER_SNOW, dropsNothing());
/* 1467 */     addDrop(Blocks.FROGSPAWN, dropsNothing());
/* 1468 */     addDrop(Blocks.REINFORCED_DEEPSLATE, dropsNothing());
/* 1469 */     addDrop(Blocks.SUSPICIOUS_SAND, dropsNothing());
/* 1470 */     addDrop(Blocks.SUSPICIOUS_GRAVEL, dropsNothing());
/*      */   }
/*      */   
/*      */   private LootTable.Builder decoratedPotDrops(Block block) {
/* 1474 */     return LootTable.builder()
/* 1475 */       .pool(LootPool.builder()
/*      */         
/* 1477 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1478 */         .with((LootPoolEntry.Builder)((LeafEntry.Builder)DynamicEntry.builder(DecoratedPotBlock.SHERDS_DYNAMIC_DROP_ID)
/*      */           
/* 1480 */           .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)DecoratedPotBlock.CRACKED, true))))
/* 1481 */           .alternatively((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)block)
/*      */             
/* 1483 */             .apply((LootFunction.Builder)CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY).include(DataComponentTypes.POT_DECORATIONS)))));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private LootTable.Builder pitcherCropDrops() {
/* 1490 */     return (LootTable.Builder)applyExplosionDecay((ItemConvertible)Blocks.PITCHER_CROP, 
/*      */         
/* 1492 */         (LootFunctionConsumingBuilder)LootTable.builder()
/* 1493 */         .pool(LootPool.builder()
/*      */ 
/*      */ 
/*      */           
/* 1497 */           .with((LootPoolEntry.Builder)AlternativeEntry.builder(PitcherCropBlock.AGE.getValues(), age -> {
/*      */                 BlockStatePropertyLootCondition.Builder builder = BlockStatePropertyLootCondition.builder(Blocks.PITCHER_CROP).properties(StatePredicate.Builder.create().exactMatch((Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER));
/*      */                 BlockStatePropertyLootCondition.Builder builder2 = BlockStatePropertyLootCondition.builder(Blocks.PITCHER_CROP).properties(StatePredicate.Builder.create().exactMatch((Property)PitcherCropBlock.AGE, age.intValue()));
/*      */                 return (LootPoolEntry.Builder)((age.intValue() == 4) ? ((LeafEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PITCHER_PLANT).conditionally((LootCondition.Builder)builder2)).conditionally((LootCondition.Builder)builder)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))) : ((LeafEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PITCHER_POD).conditionally((LootCondition.Builder)builder2)).conditionally((LootCondition.Builder)builder)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))));
/*      */               }))));
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaBlockLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */