/*      */ package net.minecraft.data.recipe;
/*      */ 
/*      */ import com.google.common.collect.ImmutableList;
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import java.util.List;
/*      */ import java.util.Optional;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.function.Function;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.advancement.criterion.CriterionConditions;
/*      */ import net.minecraft.advancement.criterion.InventoryChangedCriterion;
/*      */ import net.minecraft.advancement.criterion.TickCriterion;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.ShulkerBoxBlock;
/*      */ import net.minecraft.block.SuspiciousStewIngredient;
/*      */ import net.minecraft.data.DataOutput;
/*      */ import net.minecraft.item.BundleItem;
/*      */ import net.minecraft.item.DyeItem;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*      */ import net.minecraft.item.equipment.trim.ArmorTrimPatterns;
/*      */ import net.minecraft.predicate.NumberRange;
/*      */ import net.minecraft.recipe.AbstractCookingRecipe;
/*      */ import net.minecraft.recipe.Ingredient;
/*      */ import net.minecraft.recipe.Recipe;
/*      */ import net.minecraft.recipe.RecipeSerializer;
/*      */ import net.minecraft.recipe.book.RecipeCategory;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.util.DyeColor;
/*      */ import net.minecraft.util.Identifier;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class VanillaRecipeGenerator
/*      */   extends RecipeGenerator
/*      */ {
/*      */   private static final ImmutableList<ItemConvertible> COAL_ORES = ImmutableList.of(Items.COAL_ORE, Items.DEEPSLATE_COAL_ORE);
/*      */   private static final ImmutableList<ItemConvertible> IRON_ORES = ImmutableList.of(Items.IRON_ORE, Items.DEEPSLATE_IRON_ORE, Items.RAW_IRON);
/*      */   private static final ImmutableList<ItemConvertible> COPPER_ORES = ImmutableList.of(Items.COPPER_ORE, Items.DEEPSLATE_COPPER_ORE, Items.RAW_COPPER);
/*      */   private static final ImmutableList<ItemConvertible> GOLD_ORES = ImmutableList.of(Items.GOLD_ORE, Items.DEEPSLATE_GOLD_ORE, Items.NETHER_GOLD_ORE, Items.RAW_GOLD);
/*      */   private static final ImmutableList<ItemConvertible> DIAMOND_ORES = ImmutableList.of(Items.DIAMOND_ORE, Items.DEEPSLATE_DIAMOND_ORE);
/*      */   private static final ImmutableList<ItemConvertible> LAPIS_ORES = ImmutableList.of(Items.LAPIS_ORE, Items.DEEPSLATE_LAPIS_ORE);
/*      */   private static final ImmutableList<ItemConvertible> REDSTONE_ORES = ImmutableList.of(Items.REDSTONE_ORE, Items.DEEPSLATE_REDSTONE_ORE);
/*      */   private static final ImmutableList<ItemConvertible> EMERALD_ORES = ImmutableList.of(Items.EMERALD_ORE, Items.DEEPSLATE_EMERALD_ORE);
/*      */   
/*      */   VanillaRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
/*   65 */     super(wrapperLookup, recipeExporter);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void generate() {
/*   70 */     this.exporter.addRootAdvancement();
/*   71 */     generateFamilies(FeatureSet.of(FeatureFlags.VANILLA));
/*   72 */     offerPlanksRecipe2((ItemConvertible)Blocks.ACACIA_PLANKS, ItemTags.ACACIA_LOGS, 4);
/*   73 */     offerPlanksRecipe((ItemConvertible)Blocks.BIRCH_PLANKS, ItemTags.BIRCH_LOGS, 4);
/*   74 */     offerPlanksRecipe((ItemConvertible)Blocks.CRIMSON_PLANKS, ItemTags.CRIMSON_STEMS, 4);
/*   75 */     offerPlanksRecipe2((ItemConvertible)Blocks.DARK_OAK_PLANKS, ItemTags.DARK_OAK_LOGS, 4);
/*   76 */     offerPlanksRecipe2((ItemConvertible)Blocks.PALE_OAK_PLANKS, ItemTags.PALE_OAK_LOGS, 4);
/*   77 */     offerPlanksRecipe((ItemConvertible)Blocks.JUNGLE_PLANKS, ItemTags.JUNGLE_LOGS, 4);
/*   78 */     offerPlanksRecipe((ItemConvertible)Blocks.OAK_PLANKS, ItemTags.OAK_LOGS, 4);
/*   79 */     offerPlanksRecipe((ItemConvertible)Blocks.SPRUCE_PLANKS, ItemTags.SPRUCE_LOGS, 4);
/*   80 */     offerPlanksRecipe((ItemConvertible)Blocks.WARPED_PLANKS, ItemTags.WARPED_STEMS, 4);
/*   81 */     offerPlanksRecipe((ItemConvertible)Blocks.MANGROVE_PLANKS, ItemTags.MANGROVE_LOGS, 4);
/*   82 */     offerBarkBlockRecipe((ItemConvertible)Blocks.ACACIA_WOOD, (ItemConvertible)Blocks.ACACIA_LOG);
/*   83 */     offerBarkBlockRecipe((ItemConvertible)Blocks.BIRCH_WOOD, (ItemConvertible)Blocks.BIRCH_LOG);
/*   84 */     offerBarkBlockRecipe((ItemConvertible)Blocks.DARK_OAK_WOOD, (ItemConvertible)Blocks.DARK_OAK_LOG);
/*   85 */     offerBarkBlockRecipe((ItemConvertible)Blocks.PALE_OAK_WOOD, (ItemConvertible)Blocks.PALE_OAK_LOG);
/*   86 */     offerBarkBlockRecipe((ItemConvertible)Blocks.JUNGLE_WOOD, (ItemConvertible)Blocks.JUNGLE_LOG);
/*   87 */     offerBarkBlockRecipe((ItemConvertible)Blocks.OAK_WOOD, (ItemConvertible)Blocks.OAK_LOG);
/*   88 */     offerBarkBlockRecipe((ItemConvertible)Blocks.SPRUCE_WOOD, (ItemConvertible)Blocks.SPRUCE_LOG);
/*   89 */     offerBarkBlockRecipe((ItemConvertible)Blocks.CRIMSON_HYPHAE, (ItemConvertible)Blocks.CRIMSON_STEM);
/*   90 */     offerBarkBlockRecipe((ItemConvertible)Blocks.WARPED_HYPHAE, (ItemConvertible)Blocks.WARPED_STEM);
/*   91 */     offerBarkBlockRecipe((ItemConvertible)Blocks.MANGROVE_WOOD, (ItemConvertible)Blocks.MANGROVE_LOG);
/*   92 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_ACACIA_WOOD, (ItemConvertible)Blocks.STRIPPED_ACACIA_LOG);
/*   93 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_BIRCH_WOOD, (ItemConvertible)Blocks.STRIPPED_BIRCH_LOG);
/*   94 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_DARK_OAK_WOOD, (ItemConvertible)Blocks.STRIPPED_DARK_OAK_LOG);
/*   95 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_PALE_OAK_WOOD, (ItemConvertible)Blocks.STRIPPED_PALE_OAK_LOG);
/*   96 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_JUNGLE_WOOD, (ItemConvertible)Blocks.STRIPPED_JUNGLE_LOG);
/*   97 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_OAK_WOOD, (ItemConvertible)Blocks.STRIPPED_OAK_LOG);
/*   98 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_SPRUCE_WOOD, (ItemConvertible)Blocks.STRIPPED_SPRUCE_LOG);
/*   99 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_CRIMSON_HYPHAE, (ItemConvertible)Blocks.STRIPPED_CRIMSON_STEM);
/*  100 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_WARPED_HYPHAE, (ItemConvertible)Blocks.STRIPPED_WARPED_STEM);
/*  101 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_MANGROVE_WOOD, (ItemConvertible)Blocks.STRIPPED_MANGROVE_LOG);
/*  102 */     offerBoatRecipe((ItemConvertible)Items.ACACIA_BOAT, (ItemConvertible)Blocks.ACACIA_PLANKS);
/*  103 */     offerBoatRecipe((ItemConvertible)Items.BIRCH_BOAT, (ItemConvertible)Blocks.BIRCH_PLANKS);
/*  104 */     offerBoatRecipe((ItemConvertible)Items.DARK_OAK_BOAT, (ItemConvertible)Blocks.DARK_OAK_PLANKS);
/*  105 */     offerBoatRecipe((ItemConvertible)Items.PALE_OAK_BOAT, (ItemConvertible)Blocks.PALE_OAK_PLANKS);
/*  106 */     offerBoatRecipe((ItemConvertible)Items.JUNGLE_BOAT, (ItemConvertible)Blocks.JUNGLE_PLANKS);
/*  107 */     offerBoatRecipe((ItemConvertible)Items.OAK_BOAT, (ItemConvertible)Blocks.OAK_PLANKS);
/*  108 */     offerBoatRecipe((ItemConvertible)Items.SPRUCE_BOAT, (ItemConvertible)Blocks.SPRUCE_PLANKS);
/*  109 */     offerBoatRecipe((ItemConvertible)Items.MANGROVE_BOAT, (ItemConvertible)Blocks.MANGROVE_PLANKS);
/*      */     
/*  111 */     List<Item> list = List.of(new Item[] { Items.BLACK_DYE, Items.BLUE_DYE, Items.BROWN_DYE, Items.CYAN_DYE, Items.GRAY_DYE, Items.GREEN_DYE, Items.LIGHT_BLUE_DYE, Items.LIGHT_GRAY_DYE, Items.LIME_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.PINK_DYE, Items.PURPLE_DYE, Items.RED_DYE, Items.YELLOW_DYE, Items.WHITE_DYE });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  129 */     List<Item> list2 = List.of(new Item[] { Items.BLACK_WOOL, Items.BLUE_WOOL, Items.BROWN_WOOL, Items.CYAN_WOOL, Items.GRAY_WOOL, Items.GREEN_WOOL, Items.LIGHT_BLUE_WOOL, Items.LIGHT_GRAY_WOOL, Items.LIME_WOOL, Items.MAGENTA_WOOL, Items.ORANGE_WOOL, Items.PINK_WOOL, Items.PURPLE_WOOL, Items.RED_WOOL, Items.YELLOW_WOOL, Items.WHITE_WOOL });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  147 */     List<Item> list3 = List.of(new Item[] { Items.BLACK_BED, Items.BLUE_BED, Items.BROWN_BED, Items.CYAN_BED, Items.GRAY_BED, Items.GREEN_BED, Items.LIGHT_BLUE_BED, Items.LIGHT_GRAY_BED, Items.LIME_BED, Items.MAGENTA_BED, Items.ORANGE_BED, Items.PINK_BED, Items.PURPLE_BED, Items.RED_BED, Items.YELLOW_BED, Items.WHITE_BED });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  165 */     List<Item> list4 = List.of(new Item[] { Items.BLACK_CARPET, Items.BLUE_CARPET, Items.BROWN_CARPET, Items.CYAN_CARPET, Items.GRAY_CARPET, Items.GREEN_CARPET, Items.LIGHT_BLUE_CARPET, Items.LIGHT_GRAY_CARPET, Items.LIME_CARPET, Items.MAGENTA_CARPET, Items.ORANGE_CARPET, Items.PINK_CARPET, Items.PURPLE_CARPET, Items.RED_CARPET, Items.YELLOW_CARPET, Items.WHITE_CARPET });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  183 */     List<Item> list5 = List.of(new Item[] { Items.BLACK_HARNESS, Items.BLUE_HARNESS, Items.BROWN_HARNESS, Items.CYAN_HARNESS, Items.GRAY_HARNESS, Items.GREEN_HARNESS, Items.LIGHT_BLUE_HARNESS, Items.LIGHT_GRAY_HARNESS, Items.LIME_HARNESS, Items.MAGENTA_HARNESS, Items.ORANGE_HARNESS, Items.PINK_HARNESS, Items.PURPLE_HARNESS, Items.RED_HARNESS, Items.YELLOW_HARNESS, Items.WHITE_HARNESS });
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  200 */     offerDyeableRecipes(list, list2, "wool", RecipeCategory.BUILDING_BLOCKS);
/*  201 */     offerDyeableRecipes(list, list3, "bed_dye", RecipeCategory.DECORATIONS);
/*  202 */     offerDyeableRecipes(list, list4, "carpet_dye", RecipeCategory.DECORATIONS);
/*  203 */     offerDyeableRecipes(list, list5, "harness_dye", RecipeCategory.COMBAT);
/*  204 */     offerCarpetRecipe((ItemConvertible)Blocks.BLACK_CARPET, (ItemConvertible)Blocks.BLACK_WOOL);
/*  205 */     offerBedRecipe((ItemConvertible)Items.BLACK_BED, (ItemConvertible)Blocks.BLACK_WOOL);
/*  206 */     offerBannerRecipe((ItemConvertible)Items.BLACK_BANNER, (ItemConvertible)Blocks.BLACK_WOOL);
/*  207 */     offerCarpetRecipe((ItemConvertible)Blocks.BLUE_CARPET, (ItemConvertible)Blocks.BLUE_WOOL);
/*  208 */     offerBedRecipe((ItemConvertible)Items.BLUE_BED, (ItemConvertible)Blocks.BLUE_WOOL);
/*  209 */     offerBannerRecipe((ItemConvertible)Items.BLUE_BANNER, (ItemConvertible)Blocks.BLUE_WOOL);
/*  210 */     offerCarpetRecipe((ItemConvertible)Blocks.BROWN_CARPET, (ItemConvertible)Blocks.BROWN_WOOL);
/*  211 */     offerBedRecipe((ItemConvertible)Items.BROWN_BED, (ItemConvertible)Blocks.BROWN_WOOL);
/*  212 */     offerBannerRecipe((ItemConvertible)Items.BROWN_BANNER, (ItemConvertible)Blocks.BROWN_WOOL);
/*  213 */     offerCarpetRecipe((ItemConvertible)Blocks.CYAN_CARPET, (ItemConvertible)Blocks.CYAN_WOOL);
/*  214 */     offerBedRecipe((ItemConvertible)Items.CYAN_BED, (ItemConvertible)Blocks.CYAN_WOOL);
/*  215 */     offerBannerRecipe((ItemConvertible)Items.CYAN_BANNER, (ItemConvertible)Blocks.CYAN_WOOL);
/*  216 */     offerCarpetRecipe((ItemConvertible)Blocks.GRAY_CARPET, (ItemConvertible)Blocks.GRAY_WOOL);
/*  217 */     offerBedRecipe((ItemConvertible)Items.GRAY_BED, (ItemConvertible)Blocks.GRAY_WOOL);
/*  218 */     offerBannerRecipe((ItemConvertible)Items.GRAY_BANNER, (ItemConvertible)Blocks.GRAY_WOOL);
/*  219 */     offerCarpetRecipe((ItemConvertible)Blocks.GREEN_CARPET, (ItemConvertible)Blocks.GREEN_WOOL);
/*  220 */     offerBedRecipe((ItemConvertible)Items.GREEN_BED, (ItemConvertible)Blocks.GREEN_WOOL);
/*  221 */     offerBannerRecipe((ItemConvertible)Items.GREEN_BANNER, (ItemConvertible)Blocks.GREEN_WOOL);
/*  222 */     offerCarpetRecipe((ItemConvertible)Blocks.LIGHT_BLUE_CARPET, (ItemConvertible)Blocks.LIGHT_BLUE_WOOL);
/*  223 */     offerBedRecipe((ItemConvertible)Items.LIGHT_BLUE_BED, (ItemConvertible)Blocks.LIGHT_BLUE_WOOL);
/*  224 */     offerBannerRecipe((ItemConvertible)Items.LIGHT_BLUE_BANNER, (ItemConvertible)Blocks.LIGHT_BLUE_WOOL);
/*  225 */     offerCarpetRecipe((ItemConvertible)Blocks.LIGHT_GRAY_CARPET, (ItemConvertible)Blocks.LIGHT_GRAY_WOOL);
/*  226 */     offerBedRecipe((ItemConvertible)Items.LIGHT_GRAY_BED, (ItemConvertible)Blocks.LIGHT_GRAY_WOOL);
/*  227 */     offerBannerRecipe((ItemConvertible)Items.LIGHT_GRAY_BANNER, (ItemConvertible)Blocks.LIGHT_GRAY_WOOL);
/*  228 */     offerCarpetRecipe((ItemConvertible)Blocks.LIME_CARPET, (ItemConvertible)Blocks.LIME_WOOL);
/*  229 */     offerBedRecipe((ItemConvertible)Items.LIME_BED, (ItemConvertible)Blocks.LIME_WOOL);
/*  230 */     offerBannerRecipe((ItemConvertible)Items.LIME_BANNER, (ItemConvertible)Blocks.LIME_WOOL);
/*  231 */     offerCarpetRecipe((ItemConvertible)Blocks.MAGENTA_CARPET, (ItemConvertible)Blocks.MAGENTA_WOOL);
/*  232 */     offerBedRecipe((ItemConvertible)Items.MAGENTA_BED, (ItemConvertible)Blocks.MAGENTA_WOOL);
/*  233 */     offerBannerRecipe((ItemConvertible)Items.MAGENTA_BANNER, (ItemConvertible)Blocks.MAGENTA_WOOL);
/*  234 */     offerCarpetRecipe((ItemConvertible)Blocks.ORANGE_CARPET, (ItemConvertible)Blocks.ORANGE_WOOL);
/*  235 */     offerBedRecipe((ItemConvertible)Items.ORANGE_BED, (ItemConvertible)Blocks.ORANGE_WOOL);
/*  236 */     offerBannerRecipe((ItemConvertible)Items.ORANGE_BANNER, (ItemConvertible)Blocks.ORANGE_WOOL);
/*  237 */     offerCarpetRecipe((ItemConvertible)Blocks.PINK_CARPET, (ItemConvertible)Blocks.PINK_WOOL);
/*  238 */     offerBedRecipe((ItemConvertible)Items.PINK_BED, (ItemConvertible)Blocks.PINK_WOOL);
/*  239 */     offerBannerRecipe((ItemConvertible)Items.PINK_BANNER, (ItemConvertible)Blocks.PINK_WOOL);
/*  240 */     offerCarpetRecipe((ItemConvertible)Blocks.PURPLE_CARPET, (ItemConvertible)Blocks.PURPLE_WOOL);
/*  241 */     offerBedRecipe((ItemConvertible)Items.PURPLE_BED, (ItemConvertible)Blocks.PURPLE_WOOL);
/*  242 */     offerBannerRecipe((ItemConvertible)Items.PURPLE_BANNER, (ItemConvertible)Blocks.PURPLE_WOOL);
/*  243 */     offerCarpetRecipe((ItemConvertible)Blocks.RED_CARPET, (ItemConvertible)Blocks.RED_WOOL);
/*  244 */     offerBedRecipe((ItemConvertible)Items.RED_BED, (ItemConvertible)Blocks.RED_WOOL);
/*  245 */     offerBannerRecipe((ItemConvertible)Items.RED_BANNER, (ItemConvertible)Blocks.RED_WOOL);
/*  246 */     offerCarpetRecipe((ItemConvertible)Blocks.WHITE_CARPET, (ItemConvertible)Blocks.WHITE_WOOL);
/*  247 */     offerBedRecipe((ItemConvertible)Items.WHITE_BED, (ItemConvertible)Blocks.WHITE_WOOL);
/*  248 */     offerBannerRecipe((ItemConvertible)Items.WHITE_BANNER, (ItemConvertible)Blocks.WHITE_WOOL);
/*  249 */     offerCarpetRecipe((ItemConvertible)Blocks.YELLOW_CARPET, (ItemConvertible)Blocks.YELLOW_WOOL);
/*  250 */     offerBedRecipe((ItemConvertible)Items.YELLOW_BED, (ItemConvertible)Blocks.YELLOW_WOOL);
/*  251 */     offerBannerRecipe((ItemConvertible)Items.YELLOW_BANNER, (ItemConvertible)Blocks.YELLOW_WOOL);
/*  252 */     offerCarpetRecipe((ItemConvertible)Blocks.MOSS_CARPET, (ItemConvertible)Blocks.MOSS_BLOCK);
/*  253 */     offerCarpetRecipe((ItemConvertible)Blocks.PALE_MOSS_CARPET, (ItemConvertible)Blocks.PALE_MOSS_BLOCK);
/*  254 */     offerHarness((ItemConvertible)Items.WHITE_HARNESS, (ItemConvertible)Blocks.WHITE_WOOL);
/*  255 */     offerHarness((ItemConvertible)Items.ORANGE_HARNESS, (ItemConvertible)Blocks.ORANGE_WOOL);
/*  256 */     offerHarness((ItemConvertible)Items.MAGENTA_HARNESS, (ItemConvertible)Blocks.MAGENTA_WOOL);
/*  257 */     offerHarness((ItemConvertible)Items.LIGHT_BLUE_HARNESS, (ItemConvertible)Blocks.LIGHT_BLUE_WOOL);
/*  258 */     offerHarness((ItemConvertible)Items.YELLOW_HARNESS, (ItemConvertible)Blocks.YELLOW_WOOL);
/*  259 */     offerHarness((ItemConvertible)Items.LIME_HARNESS, (ItemConvertible)Blocks.LIME_WOOL);
/*  260 */     offerHarness((ItemConvertible)Items.PINK_HARNESS, (ItemConvertible)Blocks.PINK_WOOL);
/*  261 */     offerHarness((ItemConvertible)Items.GRAY_HARNESS, (ItemConvertible)Blocks.GRAY_WOOL);
/*  262 */     offerHarness((ItemConvertible)Items.LIGHT_GRAY_HARNESS, (ItemConvertible)Blocks.LIGHT_GRAY_WOOL);
/*  263 */     offerHarness((ItemConvertible)Items.CYAN_HARNESS, (ItemConvertible)Blocks.CYAN_WOOL);
/*  264 */     offerHarness((ItemConvertible)Items.PURPLE_HARNESS, (ItemConvertible)Blocks.PURPLE_WOOL);
/*  265 */     offerHarness((ItemConvertible)Items.BLUE_HARNESS, (ItemConvertible)Blocks.BLUE_WOOL);
/*  266 */     offerHarness((ItemConvertible)Items.BROWN_HARNESS, (ItemConvertible)Blocks.BROWN_WOOL);
/*  267 */     offerHarness((ItemConvertible)Items.GREEN_HARNESS, (ItemConvertible)Blocks.GREEN_WOOL);
/*  268 */     offerHarness((ItemConvertible)Items.RED_HARNESS, (ItemConvertible)Blocks.RED_WOOL);
/*  269 */     offerHarness((ItemConvertible)Items.BLACK_HARNESS, (ItemConvertible)Blocks.BLACK_WOOL);
/*  270 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.BLACK_STAINED_GLASS, (ItemConvertible)Items.BLACK_DYE);
/*  271 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.BLACK_STAINED_GLASS_PANE, (ItemConvertible)Blocks.BLACK_STAINED_GLASS);
/*  272 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.BLACK_STAINED_GLASS_PANE, (ItemConvertible)Items.BLACK_DYE);
/*  273 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.BLUE_STAINED_GLASS, (ItemConvertible)Items.BLUE_DYE);
/*  274 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.BLUE_STAINED_GLASS_PANE, (ItemConvertible)Blocks.BLUE_STAINED_GLASS);
/*  275 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.BLUE_STAINED_GLASS_PANE, (ItemConvertible)Items.BLUE_DYE);
/*  276 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.BROWN_STAINED_GLASS, (ItemConvertible)Items.BROWN_DYE);
/*  277 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.BROWN_STAINED_GLASS_PANE, (ItemConvertible)Blocks.BROWN_STAINED_GLASS);
/*  278 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.BROWN_STAINED_GLASS_PANE, (ItemConvertible)Items.BROWN_DYE);
/*  279 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.CYAN_STAINED_GLASS, (ItemConvertible)Items.CYAN_DYE);
/*  280 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.CYAN_STAINED_GLASS_PANE, (ItemConvertible)Blocks.CYAN_STAINED_GLASS);
/*  281 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.CYAN_STAINED_GLASS_PANE, (ItemConvertible)Items.CYAN_DYE);
/*  282 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.GRAY_STAINED_GLASS, (ItemConvertible)Items.GRAY_DYE);
/*  283 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.GRAY_STAINED_GLASS_PANE, (ItemConvertible)Blocks.GRAY_STAINED_GLASS);
/*  284 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.GRAY_STAINED_GLASS_PANE, (ItemConvertible)Items.GRAY_DYE);
/*  285 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.GREEN_STAINED_GLASS, (ItemConvertible)Items.GREEN_DYE);
/*  286 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.GREEN_STAINED_GLASS_PANE, (ItemConvertible)Blocks.GREEN_STAINED_GLASS);
/*  287 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.GREEN_STAINED_GLASS_PANE, (ItemConvertible)Items.GREEN_DYE);
/*  288 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.LIGHT_BLUE_STAINED_GLASS, (ItemConvertible)Items.LIGHT_BLUE_DYE);
/*  289 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.LIGHT_BLUE_STAINED_GLASS_PANE, (ItemConvertible)Blocks.LIGHT_BLUE_STAINED_GLASS);
/*  290 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.LIGHT_BLUE_STAINED_GLASS_PANE, (ItemConvertible)Items.LIGHT_BLUE_DYE);
/*  291 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.LIGHT_GRAY_STAINED_GLASS, (ItemConvertible)Items.LIGHT_GRAY_DYE);
/*  292 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.LIGHT_GRAY_STAINED_GLASS_PANE, (ItemConvertible)Blocks.LIGHT_GRAY_STAINED_GLASS);
/*  293 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.LIGHT_GRAY_STAINED_GLASS_PANE, (ItemConvertible)Items.LIGHT_GRAY_DYE);
/*  294 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.LIME_STAINED_GLASS, (ItemConvertible)Items.LIME_DYE);
/*  295 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.LIME_STAINED_GLASS_PANE, (ItemConvertible)Blocks.LIME_STAINED_GLASS);
/*  296 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.LIME_STAINED_GLASS_PANE, (ItemConvertible)Items.LIME_DYE);
/*  297 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.MAGENTA_STAINED_GLASS, (ItemConvertible)Items.MAGENTA_DYE);
/*  298 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.MAGENTA_STAINED_GLASS_PANE, (ItemConvertible)Blocks.MAGENTA_STAINED_GLASS);
/*  299 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.MAGENTA_STAINED_GLASS_PANE, (ItemConvertible)Items.MAGENTA_DYE);
/*  300 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.ORANGE_STAINED_GLASS, (ItemConvertible)Items.ORANGE_DYE);
/*  301 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.ORANGE_STAINED_GLASS_PANE, (ItemConvertible)Blocks.ORANGE_STAINED_GLASS);
/*  302 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.ORANGE_STAINED_GLASS_PANE, (ItemConvertible)Items.ORANGE_DYE);
/*  303 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.PINK_STAINED_GLASS, (ItemConvertible)Items.PINK_DYE);
/*  304 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.PINK_STAINED_GLASS_PANE, (ItemConvertible)Blocks.PINK_STAINED_GLASS);
/*  305 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.PINK_STAINED_GLASS_PANE, (ItemConvertible)Items.PINK_DYE);
/*  306 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.PURPLE_STAINED_GLASS, (ItemConvertible)Items.PURPLE_DYE);
/*  307 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.PURPLE_STAINED_GLASS_PANE, (ItemConvertible)Blocks.PURPLE_STAINED_GLASS);
/*  308 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.PURPLE_STAINED_GLASS_PANE, (ItemConvertible)Items.PURPLE_DYE);
/*  309 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.RED_STAINED_GLASS, (ItemConvertible)Items.RED_DYE);
/*  310 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.RED_STAINED_GLASS_PANE, (ItemConvertible)Blocks.RED_STAINED_GLASS);
/*  311 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.RED_STAINED_GLASS_PANE, (ItemConvertible)Items.RED_DYE);
/*  312 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.WHITE_STAINED_GLASS, (ItemConvertible)Items.WHITE_DYE);
/*  313 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.WHITE_STAINED_GLASS_PANE, (ItemConvertible)Blocks.WHITE_STAINED_GLASS);
/*  314 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.WHITE_STAINED_GLASS_PANE, (ItemConvertible)Items.WHITE_DYE);
/*  315 */     offerStainedGlassDyeingRecipe((ItemConvertible)Blocks.YELLOW_STAINED_GLASS, (ItemConvertible)Items.YELLOW_DYE);
/*  316 */     offerStainedGlassPaneRecipe((ItemConvertible)Blocks.YELLOW_STAINED_GLASS_PANE, (ItemConvertible)Blocks.YELLOW_STAINED_GLASS);
/*  317 */     offerStainedGlassPaneDyeingRecipe((ItemConvertible)Blocks.YELLOW_STAINED_GLASS_PANE, (ItemConvertible)Items.YELLOW_DYE);
/*  318 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.BLACK_TERRACOTTA, (ItemConvertible)Items.BLACK_DYE);
/*  319 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.BLUE_TERRACOTTA, (ItemConvertible)Items.BLUE_DYE);
/*  320 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.BROWN_TERRACOTTA, (ItemConvertible)Items.BROWN_DYE);
/*  321 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.CYAN_TERRACOTTA, (ItemConvertible)Items.CYAN_DYE);
/*  322 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.GRAY_TERRACOTTA, (ItemConvertible)Items.GRAY_DYE);
/*  323 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.GREEN_TERRACOTTA, (ItemConvertible)Items.GREEN_DYE);
/*  324 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.LIGHT_BLUE_TERRACOTTA, (ItemConvertible)Items.LIGHT_BLUE_DYE);
/*  325 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.LIGHT_GRAY_TERRACOTTA, (ItemConvertible)Items.LIGHT_GRAY_DYE);
/*  326 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.LIME_TERRACOTTA, (ItemConvertible)Items.LIME_DYE);
/*  327 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.MAGENTA_TERRACOTTA, (ItemConvertible)Items.MAGENTA_DYE);
/*  328 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.ORANGE_TERRACOTTA, (ItemConvertible)Items.ORANGE_DYE);
/*  329 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.PINK_TERRACOTTA, (ItemConvertible)Items.PINK_DYE);
/*  330 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.PURPLE_TERRACOTTA, (ItemConvertible)Items.PURPLE_DYE);
/*  331 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.RED_TERRACOTTA, (ItemConvertible)Items.RED_DYE);
/*  332 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.WHITE_TERRACOTTA, (ItemConvertible)Items.WHITE_DYE);
/*  333 */     offerTerracottaDyeingRecipe((ItemConvertible)Blocks.YELLOW_TERRACOTTA, (ItemConvertible)Items.YELLOW_DYE);
/*  334 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.BLACK_CONCRETE_POWDER, (ItemConvertible)Items.BLACK_DYE);
/*  335 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.BLUE_CONCRETE_POWDER, (ItemConvertible)Items.BLUE_DYE);
/*  336 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.BROWN_CONCRETE_POWDER, (ItemConvertible)Items.BROWN_DYE);
/*  337 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.CYAN_CONCRETE_POWDER, (ItemConvertible)Items.CYAN_DYE);
/*  338 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.GRAY_CONCRETE_POWDER, (ItemConvertible)Items.GRAY_DYE);
/*  339 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.GREEN_CONCRETE_POWDER, (ItemConvertible)Items.GREEN_DYE);
/*  340 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.LIGHT_BLUE_CONCRETE_POWDER, (ItemConvertible)Items.LIGHT_BLUE_DYE);
/*  341 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.LIGHT_GRAY_CONCRETE_POWDER, (ItemConvertible)Items.LIGHT_GRAY_DYE);
/*  342 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.LIME_CONCRETE_POWDER, (ItemConvertible)Items.LIME_DYE);
/*  343 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.MAGENTA_CONCRETE_POWDER, (ItemConvertible)Items.MAGENTA_DYE);
/*  344 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.ORANGE_CONCRETE_POWDER, (ItemConvertible)Items.ORANGE_DYE);
/*  345 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.PINK_CONCRETE_POWDER, (ItemConvertible)Items.PINK_DYE);
/*  346 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.PURPLE_CONCRETE_POWDER, (ItemConvertible)Items.PURPLE_DYE);
/*  347 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.RED_CONCRETE_POWDER, (ItemConvertible)Items.RED_DYE);
/*  348 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.WHITE_CONCRETE_POWDER, (ItemConvertible)Items.WHITE_DYE);
/*  349 */     offerConcretePowderDyeingRecipe((ItemConvertible)Blocks.YELLOW_CONCRETE_POWDER, (ItemConvertible)Items.YELLOW_DYE);
/*  350 */     offerDriedGhast((ItemConvertible)Blocks.DRIED_GHAST);
/*  351 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Items.CANDLE)
/*  352 */       .input(Character.valueOf('S'), (ItemConvertible)Items.STRING)
/*  353 */       .input(Character.valueOf('H'), (ItemConvertible)Items.HONEYCOMB)
/*  354 */       .pattern("S")
/*  355 */       .pattern("H")
/*  356 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/*  357 */       .criterion("has_honeycomb", conditionsFromItem((ItemConvertible)Items.HONEYCOMB))
/*  358 */       .offerTo(this.exporter);
/*  359 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.BLACK_CANDLE, (ItemConvertible)Items.BLACK_DYE);
/*  360 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.BLUE_CANDLE, (ItemConvertible)Items.BLUE_DYE);
/*  361 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.BROWN_CANDLE, (ItemConvertible)Items.BROWN_DYE);
/*  362 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.CYAN_CANDLE, (ItemConvertible)Items.CYAN_DYE);
/*  363 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.GRAY_CANDLE, (ItemConvertible)Items.GRAY_DYE);
/*  364 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.GREEN_CANDLE, (ItemConvertible)Items.GREEN_DYE);
/*  365 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.LIGHT_BLUE_CANDLE, (ItemConvertible)Items.LIGHT_BLUE_DYE);
/*  366 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.LIGHT_GRAY_CANDLE, (ItemConvertible)Items.LIGHT_GRAY_DYE);
/*  367 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.LIME_CANDLE, (ItemConvertible)Items.LIME_DYE);
/*  368 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.MAGENTA_CANDLE, (ItemConvertible)Items.MAGENTA_DYE);
/*  369 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.ORANGE_CANDLE, (ItemConvertible)Items.ORANGE_DYE);
/*  370 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.PINK_CANDLE, (ItemConvertible)Items.PINK_DYE);
/*  371 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.PURPLE_CANDLE, (ItemConvertible)Items.PURPLE_DYE);
/*  372 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.RED_CANDLE, (ItemConvertible)Items.RED_DYE);
/*  373 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.WHITE_CANDLE, (ItemConvertible)Items.WHITE_DYE);
/*  374 */     offerCandleDyeingRecipe((ItemConvertible)Blocks.YELLOW_CANDLE, (ItemConvertible)Items.YELLOW_DYE);
/*  375 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PACKED_MUD, 1)
/*  376 */       .input((ItemConvertible)Blocks.MUD)
/*  377 */       .input((ItemConvertible)Items.WHEAT)
/*  378 */       .criterion("has_mud", conditionsFromItem((ItemConvertible)Blocks.MUD))
/*  379 */       .offerTo(this.exporter);
/*  380 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MUD_BRICKS, 4)
/*  381 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.PACKED_MUD)
/*  382 */       .pattern("##")
/*  383 */       .pattern("##")
/*  384 */       .criterion("has_packed_mud", conditionsFromItem((ItemConvertible)Blocks.PACKED_MUD))
/*  385 */       .offerTo(this.exporter);
/*  386 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MUDDY_MANGROVE_ROOTS, 1)
/*  387 */       .input((ItemConvertible)Blocks.MUD)
/*  388 */       .input((ItemConvertible)Items.MANGROVE_ROOTS)
/*  389 */       .criterion("has_mangrove_roots", conditionsFromItem((ItemConvertible)Blocks.MANGROVE_ROOTS))
/*  390 */       .offerTo(this.exporter);
/*  391 */     createShaped(RecipeCategory.TRANSPORTATION, (ItemConvertible)Blocks.ACTIVATOR_RAIL, 6)
/*  392 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.REDSTONE_TORCH)
/*  393 */       .input(Character.valueOf('S'), (ItemConvertible)Items.STICK)
/*  394 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/*  395 */       .pattern("XSX")
/*  396 */       .pattern("X#X")
/*  397 */       .pattern("XSX")
/*  398 */       .criterion("has_rail", conditionsFromItem((ItemConvertible)Blocks.RAIL))
/*  399 */       .offerTo(this.exporter);
/*  400 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.ANDESITE, 2)
/*  401 */       .input((ItemConvertible)Blocks.DIORITE)
/*  402 */       .input((ItemConvertible)Blocks.COBBLESTONE)
/*  403 */       .criterion("has_stone", conditionsFromItem((ItemConvertible)Blocks.DIORITE))
/*  404 */       .offerTo(this.exporter);
/*  405 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.ANVIL)
/*  406 */       .input(Character.valueOf('I'), (ItemConvertible)Blocks.IRON_BLOCK)
/*  407 */       .input(Character.valueOf('i'), (ItemConvertible)Items.IRON_INGOT)
/*  408 */       .pattern("III")
/*  409 */       .pattern(" i ")
/*  410 */       .pattern("iii")
/*  411 */       .criterion("has_iron_block", conditionsFromItem((ItemConvertible)Blocks.IRON_BLOCK))
/*  412 */       .offerTo(this.exporter);
/*  413 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Items.ARMOR_STAND)
/*  414 */       .input(Character.valueOf('/'), (ItemConvertible)Items.STICK)
/*  415 */       .input(Character.valueOf('_'), (ItemConvertible)Blocks.SMOOTH_STONE_SLAB)
/*  416 */       .pattern("///")
/*  417 */       .pattern(" / ")
/*  418 */       .pattern("/_/")
/*  419 */       .criterion("has_stone_slab", conditionsFromItem((ItemConvertible)Blocks.SMOOTH_STONE_SLAB))
/*  420 */       .offerTo(this.exporter);
/*  421 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.ARROW, 4)
/*  422 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  423 */       .input(Character.valueOf('X'), (ItemConvertible)Items.FLINT)
/*  424 */       .input(Character.valueOf('Y'), (ItemConvertible)Items.FEATHER)
/*  425 */       .pattern("X")
/*  426 */       .pattern("#")
/*  427 */       .pattern("Y")
/*  428 */       .criterion("has_feather", conditionsFromItem((ItemConvertible)Items.FEATHER))
/*  429 */       .criterion("has_flint", conditionsFromItem((ItemConvertible)Items.FLINT))
/*  430 */       .offerTo(this.exporter);
/*  431 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BARREL, 1)
/*  432 */       .input(Character.valueOf('P'), ItemTags.PLANKS)
/*  433 */       .input(Character.valueOf('S'), ItemTags.WOODEN_SLABS)
/*  434 */       .pattern("PSP")
/*  435 */       .pattern("P P")
/*  436 */       .pattern("PSP")
/*  437 */       .criterion("has_planks", conditionsFromTag(ItemTags.PLANKS))
/*  438 */       .criterion("has_wood_slab", conditionsFromTag(ItemTags.WOODEN_SLABS))
/*  439 */       .offerTo(this.exporter);
/*  440 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Blocks.BEACON)
/*  441 */       .input(Character.valueOf('S'), (ItemConvertible)Items.NETHER_STAR)
/*  442 */       .input(Character.valueOf('G'), (ItemConvertible)Blocks.GLASS)
/*  443 */       .input(Character.valueOf('O'), (ItemConvertible)Blocks.OBSIDIAN)
/*  444 */       .pattern("GGG")
/*  445 */       .pattern("GSG")
/*  446 */       .pattern("OOO")
/*  447 */       .criterion("has_nether_star", conditionsFromItem((ItemConvertible)Items.NETHER_STAR))
/*  448 */       .offerTo(this.exporter);
/*  449 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BEEHIVE)
/*  450 */       .input(Character.valueOf('P'), ItemTags.PLANKS)
/*  451 */       .input(Character.valueOf('H'), (ItemConvertible)Items.HONEYCOMB)
/*  452 */       .pattern("PPP")
/*  453 */       .pattern("HHH")
/*  454 */       .pattern("PPP")
/*  455 */       .criterion("has_honeycomb", conditionsFromItem((ItemConvertible)Items.HONEYCOMB))
/*  456 */       .offerTo(this.exporter);
/*  457 */     createShapeless(RecipeCategory.FOOD, (ItemConvertible)Items.BEETROOT_SOUP)
/*  458 */       .input((ItemConvertible)Items.BOWL)
/*  459 */       .input((ItemConvertible)Items.BEETROOT, 6)
/*  460 */       .criterion("has_beetroot", conditionsFromItem((ItemConvertible)Items.BEETROOT))
/*  461 */       .offerTo(this.exporter);
/*  462 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.BLACK_DYE)
/*  463 */       .input((ItemConvertible)Items.INK_SAC)
/*  464 */       .group("black_dye")
/*  465 */       .criterion("has_ink_sac", conditionsFromItem((ItemConvertible)Items.INK_SAC))
/*  466 */       .offerTo(this.exporter);
/*  467 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.BLACK_DYE, (ItemConvertible)Blocks.WITHER_ROSE, "black_dye");
/*  468 */     createShapeless(RecipeCategory.BREWING, (ItemConvertible)Items.BLAZE_POWDER, 2)
/*  469 */       .input((ItemConvertible)Items.BLAZE_ROD)
/*  470 */       .criterion("has_blaze_rod", conditionsFromItem((ItemConvertible)Items.BLAZE_ROD))
/*  471 */       .offerTo(this.exporter);
/*  472 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.BLUE_DYE)
/*  473 */       .input((ItemConvertible)Items.LAPIS_LAZULI)
/*  474 */       .group("blue_dye")
/*  475 */       .criterion("has_lapis_lazuli", conditionsFromItem((ItemConvertible)Items.LAPIS_LAZULI))
/*  476 */       .offerTo(this.exporter);
/*  477 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.BLUE_DYE, (ItemConvertible)Blocks.CORNFLOWER, "blue_dye");
/*  478 */     offerCompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BLUE_ICE, (ItemConvertible)Blocks.PACKED_ICE);
/*  479 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.BONE_MEAL, 3)
/*  480 */       .input((ItemConvertible)Items.BONE)
/*  481 */       .group("bonemeal")
/*  482 */       .criterion("has_bone", conditionsFromItem((ItemConvertible)Items.BONE))
/*  483 */       .offerTo(this.exporter);
/*  484 */     offerReversibleCompactingRecipesWithReverseRecipeGroup(RecipeCategory.MISC, (ItemConvertible)Items.BONE_MEAL, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.BONE_BLOCK, "bone_meal_from_bone_block", "bonemeal");
/*      */ 
/*      */     
/*  487 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.BOOK)
/*  488 */       .input((ItemConvertible)Items.PAPER, 3)
/*  489 */       .input((ItemConvertible)Items.LEATHER)
/*  490 */       .criterion("has_paper", conditionsFromItem((ItemConvertible)Items.PAPER))
/*  491 */       .offerTo(this.exporter);
/*  492 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BOOKSHELF)
/*  493 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/*  494 */       .input(Character.valueOf('X'), (ItemConvertible)Items.BOOK)
/*  495 */       .pattern("###")
/*  496 */       .pattern("XXX")
/*  497 */       .pattern("###")
/*  498 */       .criterion("has_book", conditionsFromItem((ItemConvertible)Items.BOOK))
/*  499 */       .offerTo(this.exporter);
/*  500 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.BOW)
/*  501 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  502 */       .input(Character.valueOf('X'), (ItemConvertible)Items.STRING)
/*  503 */       .pattern(" #X")
/*  504 */       .pattern("# X")
/*  505 */       .pattern(" #X")
/*  506 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/*  507 */       .offerTo(this.exporter);
/*  508 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Items.BOWL, 4)
/*  509 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/*  510 */       .pattern("# #")
/*  511 */       .pattern(" # ")
/*  512 */       .criterion("has_brown_mushroom", conditionsFromItem((ItemConvertible)Blocks.BROWN_MUSHROOM))
/*  513 */       .criterion("has_red_mushroom", conditionsFromItem((ItemConvertible)Blocks.RED_MUSHROOM))
/*  514 */       .criterion("has_mushroom_stew", conditionsFromItem((ItemConvertible)Items.MUSHROOM_STEW))
/*  515 */       .offerTo(this.exporter);
/*  516 */     createShaped(RecipeCategory.FOOD, (ItemConvertible)Items.BREAD)
/*  517 */       .input(Character.valueOf('#'), (ItemConvertible)Items.WHEAT)
/*  518 */       .pattern("###")
/*  519 */       .criterion("has_wheat", conditionsFromItem((ItemConvertible)Items.WHEAT))
/*  520 */       .offerTo(this.exporter);
/*  521 */     createShaped(RecipeCategory.BREWING, (ItemConvertible)Blocks.BREWING_STAND)
/*  522 */       .input(Character.valueOf('B'), (ItemConvertible)Items.BLAZE_ROD)
/*  523 */       .input(Character.valueOf('#'), ItemTags.STONE_CRAFTING_MATERIALS)
/*  524 */       .pattern(" B ")
/*  525 */       .pattern("###")
/*  526 */       .criterion("has_blaze_rod", conditionsFromItem((ItemConvertible)Items.BLAZE_ROD))
/*  527 */       .offerTo(this.exporter);
/*  528 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BRICKS)
/*  529 */       .input(Character.valueOf('#'), (ItemConvertible)Items.BRICK)
/*  530 */       .pattern("##")
/*  531 */       .pattern("##")
/*  532 */       .criterion("has_brick", conditionsFromItem((ItemConvertible)Items.BRICK))
/*  533 */       .offerTo(this.exporter);
/*  534 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.BROWN_DYE)
/*  535 */       .input((ItemConvertible)Items.COCOA_BEANS)
/*  536 */       .group("brown_dye")
/*  537 */       .criterion("has_cocoa_beans", conditionsFromItem((ItemConvertible)Items.COCOA_BEANS))
/*  538 */       .offerTo(this.exporter);
/*  539 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Items.BUCKET)
/*  540 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/*  541 */       .pattern("# #")
/*  542 */       .pattern(" # ")
/*  543 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/*  544 */       .offerTo(this.exporter);
/*  545 */     createShaped(RecipeCategory.FOOD, (ItemConvertible)Blocks.CAKE)
/*  546 */       .input(Character.valueOf('A'), (ItemConvertible)Items.MILK_BUCKET)
/*  547 */       .input(Character.valueOf('B'), (ItemConvertible)Items.SUGAR)
/*  548 */       .input(Character.valueOf('C'), (ItemConvertible)Items.WHEAT)
/*  549 */       .input(Character.valueOf('E'), ItemTags.EGGS)
/*  550 */       .pattern("AAA")
/*  551 */       .pattern("BEB")
/*  552 */       .pattern("CCC")
/*  553 */       .criterion("has_egg", conditionsFromTag(ItemTags.EGGS))
/*  554 */       .offerTo(this.exporter);
/*  555 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.CAMPFIRE)
/*  556 */       .input(Character.valueOf('L'), ItemTags.LOGS)
/*  557 */       .input(Character.valueOf('S'), (ItemConvertible)Items.STICK)
/*  558 */       .input(Character.valueOf('C'), ItemTags.COALS)
/*  559 */       .pattern(" S ")
/*  560 */       .pattern("SCS")
/*  561 */       .pattern("LLL")
/*  562 */       .criterion("has_stick", conditionsFromItem((ItemConvertible)Items.STICK))
/*  563 */       .criterion("has_coal", conditionsFromTag(ItemTags.COALS))
/*  564 */       .offerTo(this.exporter);
/*  565 */     createShaped(RecipeCategory.TRANSPORTATION, (ItemConvertible)Items.CARROT_ON_A_STICK)
/*  566 */       .input(Character.valueOf('#'), (ItemConvertible)Items.FISHING_ROD)
/*  567 */       .input(Character.valueOf('X'), (ItemConvertible)Items.CARROT)
/*  568 */       .pattern("# ")
/*  569 */       .pattern(" X")
/*  570 */       .criterion("has_carrot", conditionsFromItem((ItemConvertible)Items.CARROT))
/*  571 */       .offerTo(this.exporter);
/*  572 */     createShaped(RecipeCategory.TRANSPORTATION, (ItemConvertible)Items.WARPED_FUNGUS_ON_A_STICK)
/*  573 */       .input(Character.valueOf('#'), (ItemConvertible)Items.FISHING_ROD)
/*  574 */       .input(Character.valueOf('X'), (ItemConvertible)Items.WARPED_FUNGUS)
/*  575 */       .pattern("# ")
/*  576 */       .pattern(" X")
/*  577 */       .criterion("has_warped_fungus", conditionsFromItem((ItemConvertible)Items.WARPED_FUNGUS))
/*  578 */       .offerTo(this.exporter);
/*  579 */     createShaped(RecipeCategory.BREWING, (ItemConvertible)Blocks.CAULDRON)
/*  580 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/*  581 */       .pattern("# #")
/*  582 */       .pattern("# #")
/*  583 */       .pattern("###")
/*  584 */       .criterion("has_water_bucket", conditionsFromItem((ItemConvertible)Items.WATER_BUCKET))
/*  585 */       .offerTo(this.exporter);
/*  586 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.COMPOSTER)
/*  587 */       .input(Character.valueOf('#'), ItemTags.WOODEN_SLABS)
/*  588 */       .pattern("# #")
/*  589 */       .pattern("# #")
/*  590 */       .pattern("###")
/*  591 */       .criterion("has_wood_slab", conditionsFromTag(ItemTags.WOODEN_SLABS))
/*  592 */       .offerTo(this.exporter);
/*  593 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.CHEST)
/*  594 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/*  595 */       .pattern("###")
/*  596 */       .pattern("# #")
/*  597 */       .pattern("###")
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  603 */       .criterion("has_lots_of_items", Criteria.INVENTORY_CHANGED.create((CriterionConditions)new InventoryChangedCriterion.Conditions(Optional.empty(), new InventoryChangedCriterion.Conditions.Slots(NumberRange.IntRange.atLeast(10), NumberRange.IntRange.ANY, NumberRange.IntRange.ANY), List.of())))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  609 */       .offerTo(this.exporter);
/*  610 */     createShapeless(RecipeCategory.TRANSPORTATION, (ItemConvertible)Items.CHEST_MINECART)
/*  611 */       .input((ItemConvertible)Blocks.CHEST)
/*  612 */       .input((ItemConvertible)Items.MINECART)
/*  613 */       .criterion("has_minecart", conditionsFromItem((ItemConvertible)Items.MINECART))
/*  614 */       .offerTo(this.exporter);
/*  615 */     offerChestBoatRecipe((ItemConvertible)Items.ACACIA_CHEST_BOAT, (ItemConvertible)Items.ACACIA_BOAT);
/*  616 */     offerChestBoatRecipe((ItemConvertible)Items.BIRCH_CHEST_BOAT, (ItemConvertible)Items.BIRCH_BOAT);
/*  617 */     offerChestBoatRecipe((ItemConvertible)Items.DARK_OAK_CHEST_BOAT, (ItemConvertible)Items.DARK_OAK_BOAT);
/*  618 */     offerChestBoatRecipe((ItemConvertible)Items.PALE_OAK_CHEST_BOAT, (ItemConvertible)Items.PALE_OAK_BOAT);
/*  619 */     offerChestBoatRecipe((ItemConvertible)Items.JUNGLE_CHEST_BOAT, (ItemConvertible)Items.JUNGLE_BOAT);
/*  620 */     offerChestBoatRecipe((ItemConvertible)Items.OAK_CHEST_BOAT, (ItemConvertible)Items.OAK_BOAT);
/*  621 */     offerChestBoatRecipe((ItemConvertible)Items.SPRUCE_CHEST_BOAT, (ItemConvertible)Items.SPRUCE_BOAT);
/*  622 */     offerChestBoatRecipe((ItemConvertible)Items.MANGROVE_CHEST_BOAT, (ItemConvertible)Items.MANGROVE_BOAT);
/*  623 */     createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK, Ingredient.ofItem((ItemConvertible)Blocks.QUARTZ_SLAB))
/*  624 */       .criterion("has_chiseled_quartz_block", conditionsFromItem((ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK))
/*  625 */       .criterion("has_quartz_block", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_BLOCK))
/*  626 */       .criterion("has_quartz_pillar", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_PILLAR))
/*  627 */       .offerTo(this.exporter);
/*  628 */     createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_STONE_BRICKS, Ingredient.ofItem((ItemConvertible)Blocks.STONE_BRICK_SLAB))
/*  629 */       .criterion("has_tag", conditionsFromTag(ItemTags.STONE_BRICKS))
/*  630 */       .offerTo(this.exporter);
/*  631 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CLAY, (ItemConvertible)Items.CLAY_BALL);
/*  632 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.CLOCK)
/*  633 */       .input(Character.valueOf('#'), (ItemConvertible)Items.GOLD_INGOT)
/*  634 */       .input(Character.valueOf('X'), (ItemConvertible)Items.REDSTONE)
/*  635 */       .pattern(" # ")
/*  636 */       .pattern("#X#")
/*  637 */       .pattern(" # ")
/*  638 */       .criterion("has_redstone", conditionsFromItem((ItemConvertible)Items.REDSTONE))
/*  639 */       .offerTo(this.exporter);
/*  640 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.COAL, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.COAL_BLOCK);
/*  641 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.COARSE_DIRT, 4)
/*  642 */       .input(Character.valueOf('D'), (ItemConvertible)Blocks.DIRT)
/*  643 */       .input(Character.valueOf('G'), (ItemConvertible)Blocks.GRAVEL)
/*  644 */       .pattern("DG")
/*  645 */       .pattern("GD")
/*  646 */       .criterion("has_gravel", conditionsFromItem((ItemConvertible)Blocks.GRAVEL))
/*  647 */       .offerTo(this.exporter);
/*  648 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.COMPARATOR)
/*  649 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.REDSTONE_TORCH)
/*  650 */       .input(Character.valueOf('X'), (ItemConvertible)Items.QUARTZ)
/*  651 */       .input(Character.valueOf('I'), (ItemConvertible)Blocks.STONE)
/*  652 */       .pattern(" # ")
/*  653 */       .pattern("#X#")
/*  654 */       .pattern("III")
/*  655 */       .criterion("has_quartz", conditionsFromItem((ItemConvertible)Items.QUARTZ))
/*  656 */       .offerTo(this.exporter);
/*  657 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.COMPASS)
/*  658 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/*  659 */       .input(Character.valueOf('X'), (ItemConvertible)Items.REDSTONE)
/*  660 */       .pattern(" # ")
/*  661 */       .pattern("#X#")
/*  662 */       .pattern(" # ")
/*  663 */       .criterion("has_redstone", conditionsFromItem((ItemConvertible)Items.REDSTONE))
/*  664 */       .offerTo(this.exporter);
/*  665 */     createShaped(RecipeCategory.FOOD, (ItemConvertible)Items.COOKIE, 8)
/*  666 */       .input(Character.valueOf('#'), (ItemConvertible)Items.WHEAT)
/*  667 */       .input(Character.valueOf('X'), (ItemConvertible)Items.COCOA_BEANS)
/*  668 */       .pattern("#X#")
/*  669 */       .criterion("has_cocoa", conditionsFromItem((ItemConvertible)Items.COCOA_BEANS))
/*  670 */       .offerTo(this.exporter);
/*  671 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.CRAFTING_TABLE)
/*  672 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/*  673 */       .pattern("##")
/*  674 */       .pattern("##")
/*  675 */       .criterion("unlock_right_away", TickCriterion.Conditions.createTick())
/*  676 */       .showNotification(false)
/*  677 */       .offerTo(this.exporter);
/*  678 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.CROSSBOW)
/*  679 */       .input(Character.valueOf('~'), (ItemConvertible)Items.STRING)
/*  680 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  681 */       .input(Character.valueOf('&'), (ItemConvertible)Items.IRON_INGOT)
/*  682 */       .input(Character.valueOf('$'), (ItemConvertible)Blocks.TRIPWIRE_HOOK)
/*  683 */       .pattern("#&#")
/*  684 */       .pattern("~$~")
/*  685 */       .pattern(" # ")
/*  686 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/*  687 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/*  688 */       .criterion("has_tripwire_hook", conditionsFromItem((ItemConvertible)Blocks.TRIPWIRE_HOOK))
/*  689 */       .offerTo(this.exporter);
/*  690 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.LOOM)
/*  691 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/*  692 */       .input(Character.valueOf('@'), (ItemConvertible)Items.STRING)
/*  693 */       .pattern("@@")
/*  694 */       .pattern("##")
/*  695 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/*  696 */       .offerTo(this.exporter);
/*  697 */     createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_RED_SANDSTONE, Ingredient.ofItem((ItemConvertible)Blocks.RED_SANDSTONE_SLAB))
/*  698 */       .criterion("has_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.RED_SANDSTONE))
/*  699 */       .criterion("has_chiseled_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.CHISELED_RED_SANDSTONE))
/*  700 */       .criterion("has_cut_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.CUT_RED_SANDSTONE))
/*  701 */       .offerTo(this.exporter);
/*  702 */     offerChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_SANDSTONE, (ItemConvertible)Blocks.SANDSTONE_SLAB);
/*  703 */     offerReversibleCompactingRecipesWithReverseRecipeGroup(RecipeCategory.MISC, (ItemConvertible)Items.COPPER_INGOT, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.COPPER_BLOCK, getRecipeName((ItemConvertible)Items.COPPER_INGOT), getItemPath((ItemConvertible)Items.COPPER_INGOT));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  711 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.COPPER_INGOT, 9)
/*  712 */       .input((ItemConvertible)Blocks.WAXED_COPPER_BLOCK)
/*  713 */       .group(getItemPath((ItemConvertible)Items.COPPER_INGOT))
/*  714 */       .criterion(hasItem((ItemConvertible)Blocks.WAXED_COPPER_BLOCK), conditionsFromItem((ItemConvertible)Blocks.WAXED_COPPER_BLOCK))
/*  715 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Items.COPPER_INGOT, (ItemConvertible)Blocks.WAXED_COPPER_BLOCK));
/*  716 */     offerWaxingRecipes(FeatureSet.of(FeatureFlags.VANILLA));
/*  717 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.CYAN_DYE, 2)
/*  718 */       .input((ItemConvertible)Items.BLUE_DYE)
/*  719 */       .input((ItemConvertible)Items.GREEN_DYE)
/*  720 */       .group("cyan_dye")
/*  721 */       .criterion("has_green_dye", conditionsFromItem((ItemConvertible)Items.GREEN_DYE))
/*  722 */       .criterion("has_blue_dye", conditionsFromItem((ItemConvertible)Items.BLUE_DYE))
/*  723 */       .offerTo(this.exporter);
/*  724 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DARK_PRISMARINE)
/*  725 */       .input(Character.valueOf('S'), (ItemConvertible)Items.PRISMARINE_SHARD)
/*  726 */       .input(Character.valueOf('I'), (ItemConvertible)Items.BLACK_DYE)
/*  727 */       .pattern("SSS")
/*  728 */       .pattern("SIS")
/*  729 */       .pattern("SSS")
/*  730 */       .criterion("has_prismarine_shard", conditionsFromItem((ItemConvertible)Items.PRISMARINE_SHARD))
/*  731 */       .offerTo(this.exporter);
/*  732 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.DAYLIGHT_DETECTOR)
/*  733 */       .input(Character.valueOf('Q'), (ItemConvertible)Items.QUARTZ)
/*  734 */       .input(Character.valueOf('G'), (ItemConvertible)Blocks.GLASS)
/*  735 */       .input(Character.valueOf('W'), ItemTags.WOODEN_SLABS)
/*  736 */       .pattern("GGG")
/*  737 */       .pattern("QQQ")
/*  738 */       .pattern("WWW")
/*  739 */       .criterion("has_quartz", conditionsFromItem((ItemConvertible)Items.QUARTZ))
/*  740 */       .offerTo(this.exporter);
/*  741 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICKS, 4)
/*  742 */       .input(Character.valueOf('S'), (ItemConvertible)Blocks.POLISHED_DEEPSLATE)
/*  743 */       .pattern("SS")
/*  744 */       .pattern("SS")
/*  745 */       .criterion("has_polished_deepslate", conditionsFromItem((ItemConvertible)Blocks.POLISHED_DEEPSLATE))
/*  746 */       .offerTo(this.exporter);
/*  747 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILES, 4)
/*  748 */       .input(Character.valueOf('S'), (ItemConvertible)Blocks.DEEPSLATE_BRICKS)
/*  749 */       .pattern("SS")
/*  750 */       .pattern("SS")
/*  751 */       .criterion("has_deepslate_bricks", conditionsFromItem((ItemConvertible)Blocks.DEEPSLATE_BRICKS))
/*  752 */       .offerTo(this.exporter);
/*  753 */     createShaped(RecipeCategory.TRANSPORTATION, (ItemConvertible)Blocks.DETECTOR_RAIL, 6)
/*  754 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/*  755 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.STONE_PRESSURE_PLATE)
/*  756 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/*  757 */       .pattern("X X")
/*  758 */       .pattern("X#X")
/*  759 */       .pattern("XRX")
/*  760 */       .criterion("has_rail", conditionsFromItem((ItemConvertible)Blocks.RAIL))
/*  761 */       .offerTo(this.exporter);
/*  762 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.DIAMOND_AXE)
/*  763 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  764 */       .input(Character.valueOf('X'), ItemTags.DIAMOND_TOOL_MATERIALS)
/*  765 */       .pattern("XX")
/*  766 */       .pattern("X#")
/*  767 */       .pattern(" #")
/*  768 */       .criterion("has_diamond", conditionsFromTag(ItemTags.DIAMOND_TOOL_MATERIALS))
/*  769 */       .offerTo(this.exporter);
/*  770 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.DIAMOND, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.DIAMOND_BLOCK);
/*  771 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.DIAMOND_BOOTS)
/*  772 */       .input(Character.valueOf('X'), (ItemConvertible)Items.DIAMOND)
/*  773 */       .pattern("X X")
/*  774 */       .pattern("X X")
/*  775 */       .criterion("has_diamond", conditionsFromItem((ItemConvertible)Items.DIAMOND))
/*  776 */       .offerTo(this.exporter);
/*  777 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.DIAMOND_CHESTPLATE)
/*  778 */       .input(Character.valueOf('X'), (ItemConvertible)Items.DIAMOND)
/*  779 */       .pattern("X X")
/*  780 */       .pattern("XXX")
/*  781 */       .pattern("XXX")
/*  782 */       .criterion("has_diamond", conditionsFromItem((ItemConvertible)Items.DIAMOND))
/*  783 */       .offerTo(this.exporter);
/*  784 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.DIAMOND_HELMET)
/*  785 */       .input(Character.valueOf('X'), (ItemConvertible)Items.DIAMOND)
/*  786 */       .pattern("XXX")
/*  787 */       .pattern("X X")
/*  788 */       .criterion("has_diamond", conditionsFromItem((ItemConvertible)Items.DIAMOND))
/*  789 */       .offerTo(this.exporter);
/*  790 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.DIAMOND_HOE)
/*  791 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  792 */       .input(Character.valueOf('X'), ItemTags.DIAMOND_TOOL_MATERIALS)
/*  793 */       .pattern("XX")
/*  794 */       .pattern(" #")
/*  795 */       .pattern(" #")
/*  796 */       .criterion("has_diamond", conditionsFromTag(ItemTags.DIAMOND_TOOL_MATERIALS))
/*  797 */       .offerTo(this.exporter);
/*  798 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.DIAMOND_LEGGINGS)
/*  799 */       .input(Character.valueOf('X'), (ItemConvertible)Items.DIAMOND)
/*  800 */       .pattern("XXX")
/*  801 */       .pattern("X X")
/*  802 */       .pattern("X X")
/*  803 */       .criterion("has_diamond", conditionsFromItem((ItemConvertible)Items.DIAMOND))
/*  804 */       .offerTo(this.exporter);
/*  805 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.DIAMOND_PICKAXE)
/*  806 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  807 */       .input(Character.valueOf('X'), ItemTags.DIAMOND_TOOL_MATERIALS)
/*  808 */       .pattern("XXX")
/*  809 */       .pattern(" # ")
/*  810 */       .pattern(" # ")
/*  811 */       .criterion("has_diamond", conditionsFromTag(ItemTags.DIAMOND_TOOL_MATERIALS))
/*  812 */       .offerTo(this.exporter);
/*  813 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.DIAMOND_SHOVEL)
/*  814 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  815 */       .input(Character.valueOf('X'), ItemTags.DIAMOND_TOOL_MATERIALS)
/*  816 */       .pattern("X")
/*  817 */       .pattern("#")
/*  818 */       .pattern("#")
/*  819 */       .criterion("has_diamond", conditionsFromTag(ItemTags.DIAMOND_TOOL_MATERIALS))
/*  820 */       .offerTo(this.exporter);
/*  821 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.DIAMOND_SWORD)
/*  822 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  823 */       .input(Character.valueOf('X'), ItemTags.DIAMOND_TOOL_MATERIALS)
/*  824 */       .pattern("X")
/*  825 */       .pattern("X")
/*  826 */       .pattern("#")
/*  827 */       .criterion("has_diamond", conditionsFromTag(ItemTags.DIAMOND_TOOL_MATERIALS))
/*  828 */       .offerTo(this.exporter);
/*  829 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DIORITE, 2)
/*  830 */       .input(Character.valueOf('Q'), (ItemConvertible)Items.QUARTZ)
/*  831 */       .input(Character.valueOf('C'), (ItemConvertible)Blocks.COBBLESTONE)
/*  832 */       .pattern("CQ")
/*  833 */       .pattern("QC")
/*  834 */       .criterion("has_quartz", conditionsFromItem((ItemConvertible)Items.QUARTZ))
/*  835 */       .offerTo(this.exporter);
/*  836 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.DISPENSER)
/*  837 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/*  838 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.COBBLESTONE)
/*  839 */       .input(Character.valueOf('X'), (ItemConvertible)Items.BOW)
/*  840 */       .pattern("###")
/*  841 */       .pattern("#X#")
/*  842 */       .pattern("#R#")
/*  843 */       .criterion("has_bow", conditionsFromItem((ItemConvertible)Items.BOW))
/*  844 */       .offerTo(this.exporter);
/*  845 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DRIPSTONE_BLOCK, (ItemConvertible)Items.POINTED_DRIPSTONE);
/*  846 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.DROPPER)
/*  847 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/*  848 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.COBBLESTONE)
/*  849 */       .pattern("###")
/*  850 */       .pattern("# #")
/*  851 */       .pattern("#R#")
/*  852 */       .criterion("has_redstone", conditionsFromItem((ItemConvertible)Items.REDSTONE))
/*  853 */       .offerTo(this.exporter);
/*  854 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.EMERALD, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.EMERALD_BLOCK);
/*  855 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.ENCHANTING_TABLE)
/*  856 */       .input(Character.valueOf('B'), (ItemConvertible)Items.BOOK)
/*  857 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.OBSIDIAN)
/*  858 */       .input(Character.valueOf('D'), (ItemConvertible)Items.DIAMOND)
/*  859 */       .pattern(" B ")
/*  860 */       .pattern("D#D")
/*  861 */       .pattern("###")
/*  862 */       .criterion("has_obsidian", conditionsFromItem((ItemConvertible)Blocks.OBSIDIAN))
/*  863 */       .offerTo(this.exporter);
/*  864 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.ENDER_CHEST)
/*  865 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.OBSIDIAN)
/*  866 */       .input(Character.valueOf('E'), (ItemConvertible)Items.ENDER_EYE)
/*  867 */       .pattern("###")
/*  868 */       .pattern("#E#")
/*  869 */       .pattern("###")
/*  870 */       .criterion("has_ender_eye", conditionsFromItem((ItemConvertible)Items.ENDER_EYE))
/*  871 */       .offerTo(this.exporter);
/*  872 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.ENDER_EYE)
/*  873 */       .input((ItemConvertible)Items.ENDER_PEARL)
/*  874 */       .input((ItemConvertible)Items.BLAZE_POWDER)
/*  875 */       .criterion("has_blaze_powder", conditionsFromItem((ItemConvertible)Items.BLAZE_POWDER))
/*  876 */       .offerTo(this.exporter);
/*  877 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.END_STONE_BRICKS, 4)
/*  878 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.END_STONE)
/*  879 */       .pattern("##")
/*  880 */       .pattern("##")
/*  881 */       .criterion("has_end_stone", conditionsFromItem((ItemConvertible)Blocks.END_STONE))
/*  882 */       .offerTo(this.exporter);
/*  883 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Items.END_CRYSTAL)
/*  884 */       .input(Character.valueOf('T'), (ItemConvertible)Items.GHAST_TEAR)
/*  885 */       .input(Character.valueOf('E'), (ItemConvertible)Items.ENDER_EYE)
/*  886 */       .input(Character.valueOf('G'), (ItemConvertible)Blocks.GLASS)
/*  887 */       .pattern("GGG")
/*  888 */       .pattern("GEG")
/*  889 */       .pattern("GTG")
/*  890 */       .criterion("has_ender_eye", conditionsFromItem((ItemConvertible)Items.ENDER_EYE))
/*  891 */       .offerTo(this.exporter);
/*  892 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.END_ROD, 4)
/*  893 */       .input(Character.valueOf('#'), (ItemConvertible)Items.POPPED_CHORUS_FRUIT)
/*  894 */       .input(Character.valueOf('/'), (ItemConvertible)Items.BLAZE_ROD)
/*  895 */       .pattern("/")
/*  896 */       .pattern("#")
/*  897 */       .criterion("has_chorus_fruit_popped", conditionsFromItem((ItemConvertible)Items.POPPED_CHORUS_FRUIT))
/*  898 */       .offerTo(this.exporter);
/*  899 */     createShapeless(RecipeCategory.BREWING, (ItemConvertible)Items.FERMENTED_SPIDER_EYE)
/*  900 */       .input((ItemConvertible)Items.SPIDER_EYE)
/*  901 */       .input((ItemConvertible)Blocks.BROWN_MUSHROOM)
/*  902 */       .input((ItemConvertible)Items.SUGAR)
/*  903 */       .criterion("has_spider_eye", conditionsFromItem((ItemConvertible)Items.SPIDER_EYE))
/*  904 */       .offerTo(this.exporter);
/*  905 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.FIRE_CHARGE, 3)
/*  906 */       .input((ItemConvertible)Items.GUNPOWDER)
/*  907 */       .input((ItemConvertible)Items.BLAZE_POWDER)
/*  908 */       .input(Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.COAL, (ItemConvertible)Items.CHARCOAL
/*  909 */           })).criterion("has_blaze_powder", conditionsFromItem((ItemConvertible)Items.BLAZE_POWDER))
/*  910 */       .offerTo(this.exporter);
/*  911 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.FIREWORK_ROCKET, 3)
/*  912 */       .input((ItemConvertible)Items.GUNPOWDER)
/*  913 */       .input((ItemConvertible)Items.PAPER)
/*  914 */       .criterion("has_gunpowder", conditionsFromItem((ItemConvertible)Items.GUNPOWDER))
/*  915 */       .offerTo(this.exporter, "firework_rocket_simple");
/*  916 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.FISHING_ROD)
/*  917 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  918 */       .input(Character.valueOf('X'), (ItemConvertible)Items.STRING)
/*  919 */       .pattern("  #")
/*  920 */       .pattern(" #X")
/*  921 */       .pattern("# X")
/*  922 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/*  923 */       .offerTo(this.exporter);
/*  924 */     createShapeless(RecipeCategory.TOOLS, (ItemConvertible)Items.FLINT_AND_STEEL)
/*  925 */       .input((ItemConvertible)Items.IRON_INGOT)
/*  926 */       .input((ItemConvertible)Items.FLINT)
/*  927 */       .criterion("has_flint", conditionsFromItem((ItemConvertible)Items.FLINT))
/*  928 */       .criterion("has_obsidian", conditionsFromItem((ItemConvertible)Blocks.OBSIDIAN))
/*  929 */       .offerTo(this.exporter);
/*  930 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.FLOWER_POT)
/*  931 */       .input(Character.valueOf('#'), (ItemConvertible)Items.BRICK)
/*  932 */       .pattern("# #")
/*  933 */       .pattern(" # ")
/*  934 */       .criterion("has_brick", conditionsFromItem((ItemConvertible)Items.BRICK))
/*  935 */       .offerTo(this.exporter);
/*  936 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.FURNACE)
/*  937 */       .input(Character.valueOf('#'), ItemTags.STONE_CRAFTING_MATERIALS)
/*  938 */       .pattern("###")
/*  939 */       .pattern("# #")
/*  940 */       .pattern("###")
/*  941 */       .criterion("has_cobblestone", conditionsFromTag(ItemTags.STONE_CRAFTING_MATERIALS))
/*  942 */       .offerTo(this.exporter);
/*  943 */     createShapeless(RecipeCategory.TRANSPORTATION, (ItemConvertible)Items.FURNACE_MINECART)
/*  944 */       .input((ItemConvertible)Blocks.FURNACE)
/*  945 */       .input((ItemConvertible)Items.MINECART)
/*  946 */       .criterion("has_minecart", conditionsFromItem((ItemConvertible)Items.MINECART))
/*  947 */       .offerTo(this.exporter);
/*  948 */     createShaped(RecipeCategory.BREWING, (ItemConvertible)Items.GLASS_BOTTLE, 3)
/*  949 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.GLASS)
/*  950 */       .pattern("# #")
/*  951 */       .pattern(" # ")
/*  952 */       .criterion("has_glass", conditionsFromItem((ItemConvertible)Blocks.GLASS))
/*  953 */       .offerTo(this.exporter);
/*  954 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.GLASS_PANE, 16)
/*  955 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.GLASS)
/*  956 */       .pattern("###")
/*  957 */       .pattern("###")
/*  958 */       .criterion("has_glass", conditionsFromItem((ItemConvertible)Blocks.GLASS))
/*  959 */       .offerTo(this.exporter);
/*  960 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.GLOWSTONE, (ItemConvertible)Items.GLOWSTONE_DUST);
/*  961 */     createShapeless(RecipeCategory.DECORATIONS, (ItemConvertible)Items.GLOW_ITEM_FRAME)
/*  962 */       .input((ItemConvertible)Items.ITEM_FRAME)
/*  963 */       .input((ItemConvertible)Items.GLOW_INK_SAC)
/*  964 */       .criterion("has_item_frame", conditionsFromItem((ItemConvertible)Items.ITEM_FRAME))
/*  965 */       .criterion("has_glow_ink_sac", conditionsFromItem((ItemConvertible)Items.GLOW_INK_SAC))
/*  966 */       .offerTo(this.exporter);
/*  967 */     createShaped(RecipeCategory.FOOD, (ItemConvertible)Items.GOLDEN_APPLE)
/*  968 */       .input(Character.valueOf('#'), (ItemConvertible)Items.GOLD_INGOT)
/*  969 */       .input(Character.valueOf('X'), (ItemConvertible)Items.APPLE)
/*  970 */       .pattern("###")
/*  971 */       .pattern("#X#")
/*  972 */       .pattern("###")
/*  973 */       .criterion("has_gold_ingot", conditionsFromItem((ItemConvertible)Items.GOLD_INGOT))
/*  974 */       .offerTo(this.exporter);
/*  975 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.GOLDEN_AXE)
/*  976 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/*  977 */       .input(Character.valueOf('X'), ItemTags.GOLD_TOOL_MATERIALS)
/*  978 */       .pattern("XX")
/*  979 */       .pattern("X#")
/*  980 */       .pattern(" #")
/*  981 */       .criterion("has_gold_ingot", conditionsFromTag(ItemTags.GOLD_TOOL_MATERIALS))
/*  982 */       .offerTo(this.exporter);
/*  983 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.GOLDEN_BOOTS)
/*  984 */       .input(Character.valueOf('X'), (ItemConvertible)Items.GOLD_INGOT)
/*  985 */       .pattern("X X")
/*  986 */       .pattern("X X")
/*  987 */       .criterion("has_gold_ingot", conditionsFromItem((ItemConvertible)Items.GOLD_INGOT))
/*  988 */       .offerTo(this.exporter);
/*  989 */     createShaped(RecipeCategory.BREWING, (ItemConvertible)Items.GOLDEN_CARROT)
/*  990 */       .input(Character.valueOf('#'), (ItemConvertible)Items.GOLD_NUGGET)
/*  991 */       .input(Character.valueOf('X'), (ItemConvertible)Items.CARROT)
/*  992 */       .pattern("###")
/*  993 */       .pattern("#X#")
/*  994 */       .pattern("###")
/*  995 */       .criterion("has_gold_nugget", conditionsFromItem((ItemConvertible)Items.GOLD_NUGGET))
/*  996 */       .offerTo(this.exporter);
/*  997 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.GOLDEN_CHESTPLATE)
/*  998 */       .input(Character.valueOf('X'), (ItemConvertible)Items.GOLD_INGOT)
/*  999 */       .pattern("X X")
/* 1000 */       .pattern("XXX")
/* 1001 */       .pattern("XXX")
/* 1002 */       .criterion("has_gold_ingot", conditionsFromItem((ItemConvertible)Items.GOLD_INGOT))
/* 1003 */       .offerTo(this.exporter);
/* 1004 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.GOLDEN_HELMET)
/* 1005 */       .input(Character.valueOf('X'), (ItemConvertible)Items.GOLD_INGOT)
/* 1006 */       .pattern("XXX")
/* 1007 */       .pattern("X X")
/* 1008 */       .criterion("has_gold_ingot", conditionsFromItem((ItemConvertible)Items.GOLD_INGOT))
/* 1009 */       .offerTo(this.exporter);
/* 1010 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.GOLDEN_HOE)
/* 1011 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1012 */       .input(Character.valueOf('X'), ItemTags.GOLD_TOOL_MATERIALS)
/* 1013 */       .pattern("XX")
/* 1014 */       .pattern(" #")
/* 1015 */       .pattern(" #")
/* 1016 */       .criterion("has_gold_ingot", conditionsFromTag(ItemTags.GOLD_TOOL_MATERIALS))
/* 1017 */       .offerTo(this.exporter);
/* 1018 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.GOLDEN_LEGGINGS)
/* 1019 */       .input(Character.valueOf('X'), (ItemConvertible)Items.GOLD_INGOT)
/* 1020 */       .pattern("XXX")
/* 1021 */       .pattern("X X")
/* 1022 */       .pattern("X X")
/* 1023 */       .criterion("has_gold_ingot", conditionsFromItem((ItemConvertible)Items.GOLD_INGOT))
/* 1024 */       .offerTo(this.exporter);
/* 1025 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.GOLDEN_PICKAXE)
/* 1026 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1027 */       .input(Character.valueOf('X'), ItemTags.GOLD_TOOL_MATERIALS)
/* 1028 */       .pattern("XXX")
/* 1029 */       .pattern(" # ")
/* 1030 */       .pattern(" # ")
/* 1031 */       .criterion("has_gold_ingot", conditionsFromTag(ItemTags.GOLD_TOOL_MATERIALS))
/* 1032 */       .offerTo(this.exporter);
/* 1033 */     createShaped(RecipeCategory.TRANSPORTATION, (ItemConvertible)Blocks.POWERED_RAIL, 6)
/* 1034 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/* 1035 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1036 */       .input(Character.valueOf('X'), (ItemConvertible)Items.GOLD_INGOT)
/* 1037 */       .pattern("X X")
/* 1038 */       .pattern("X#X")
/* 1039 */       .pattern("XRX")
/* 1040 */       .criterion("has_rail", conditionsFromItem((ItemConvertible)Blocks.RAIL))
/* 1041 */       .offerTo(this.exporter);
/* 1042 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.GOLDEN_SHOVEL)
/* 1043 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1044 */       .input(Character.valueOf('X'), ItemTags.GOLD_TOOL_MATERIALS)
/* 1045 */       .pattern("X")
/* 1046 */       .pattern("#")
/* 1047 */       .pattern("#")
/* 1048 */       .criterion("has_gold_ingot", conditionsFromTag(ItemTags.GOLD_TOOL_MATERIALS))
/* 1049 */       .offerTo(this.exporter);
/* 1050 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.GOLDEN_SWORD)
/* 1051 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1052 */       .input(Character.valueOf('X'), ItemTags.GOLD_TOOL_MATERIALS)
/* 1053 */       .pattern("X")
/* 1054 */       .pattern("X")
/* 1055 */       .pattern("#")
/* 1056 */       .criterion("has_gold_ingot", conditionsFromTag(ItemTags.GOLD_TOOL_MATERIALS))
/* 1057 */       .offerTo(this.exporter);
/* 1058 */     offerReversibleCompactingRecipesWithReverseRecipeGroup(RecipeCategory.MISC, (ItemConvertible)Items.GOLD_INGOT, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.GOLD_BLOCK, "gold_ingot_from_gold_block", "gold_ingot");
/*      */ 
/*      */     
/* 1061 */     offerReversibleCompactingRecipesWithCompactingRecipeGroup(RecipeCategory.MISC, (ItemConvertible)Items.GOLD_NUGGET, RecipeCategory.MISC, (ItemConvertible)Items.GOLD_INGOT, "gold_ingot_from_nuggets", "gold_ingot");
/*      */ 
/*      */     
/* 1064 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.GRANITE)
/* 1065 */       .input((ItemConvertible)Blocks.DIORITE)
/* 1066 */       .input((ItemConvertible)Items.QUARTZ)
/* 1067 */       .criterion("has_quartz", conditionsFromItem((ItemConvertible)Items.QUARTZ))
/* 1068 */       .offerTo(this.exporter);
/* 1069 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.GRAY_DYE, 2)
/* 1070 */       .input((ItemConvertible)Items.BLACK_DYE)
/* 1071 */       .input((ItemConvertible)Items.WHITE_DYE)
/* 1072 */       .group("gray_dye")
/* 1073 */       .criterion("has_white_dye", conditionsFromItem((ItemConvertible)Items.WHITE_DYE))
/* 1074 */       .criterion("has_black_dye", conditionsFromItem((ItemConvertible)Items.BLACK_DYE))
/* 1075 */       .offerTo(this.exporter);
/* 1076 */     offerCompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.HAY_BLOCK, (ItemConvertible)Items.WHEAT);
/* 1077 */     offerPressurePlateRecipe((ItemConvertible)Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, (ItemConvertible)Items.IRON_INGOT);
/* 1078 */     createShapeless(RecipeCategory.FOOD, (ItemConvertible)Items.HONEY_BOTTLE, 4)
/* 1079 */       .input((ItemConvertible)Items.HONEY_BLOCK)
/* 1080 */       .input((ItemConvertible)Items.GLASS_BOTTLE, 4)
/* 1081 */       .criterion("has_honey_block", conditionsFromItem((ItemConvertible)Blocks.HONEY_BLOCK))
/* 1082 */       .offerTo(this.exporter);
/* 1083 */     offer2x2CompactingRecipe(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.HONEY_BLOCK, (ItemConvertible)Items.HONEY_BOTTLE);
/* 1084 */     offer2x2CompactingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.HONEYCOMB_BLOCK, (ItemConvertible)Items.HONEYCOMB);
/* 1085 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.HOPPER)
/* 1086 */       .input(Character.valueOf('C'), (ItemConvertible)Blocks.CHEST)
/* 1087 */       .input(Character.valueOf('I'), (ItemConvertible)Items.IRON_INGOT)
/* 1088 */       .pattern("I I")
/* 1089 */       .pattern("ICI")
/* 1090 */       .pattern(" I ")
/* 1091 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1092 */       .offerTo(this.exporter);
/* 1093 */     createShapeless(RecipeCategory.TRANSPORTATION, (ItemConvertible)Items.HOPPER_MINECART)
/* 1094 */       .input((ItemConvertible)Blocks.HOPPER)
/* 1095 */       .input((ItemConvertible)Items.MINECART)
/* 1096 */       .criterion("has_minecart", conditionsFromItem((ItemConvertible)Items.MINECART))
/* 1097 */       .offerTo(this.exporter);
/* 1098 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.IRON_AXE)
/* 1099 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1100 */       .input(Character.valueOf('X'), ItemTags.IRON_TOOL_MATERIALS)
/* 1101 */       .pattern("XX")
/* 1102 */       .pattern("X#")
/* 1103 */       .pattern(" #")
/* 1104 */       .criterion("has_iron_ingot", conditionsFromTag(ItemTags.IRON_TOOL_MATERIALS))
/* 1105 */       .offerTo(this.exporter);
/* 1106 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.IRON_BARS, 16)
/* 1107 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/* 1108 */       .pattern("###")
/* 1109 */       .pattern("###")
/* 1110 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1111 */       .offerTo(this.exporter);
/* 1112 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.IRON_BOOTS)
/* 1113 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/* 1114 */       .pattern("X X")
/* 1115 */       .pattern("X X")
/* 1116 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1117 */       .offerTo(this.exporter);
/* 1118 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.IRON_CHESTPLATE)
/* 1119 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/* 1120 */       .pattern("X X")
/* 1121 */       .pattern("XXX")
/* 1122 */       .pattern("XXX")
/* 1123 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1124 */       .offerTo(this.exporter);
/* 1125 */     createDoorRecipe((ItemConvertible)Blocks.IRON_DOOR, Ingredient.ofItem((ItemConvertible)Items.IRON_INGOT))
/* 1126 */       .criterion(hasItem((ItemConvertible)Items.IRON_INGOT), conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1127 */       .offerTo(this.exporter);
/* 1128 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.IRON_HELMET)
/* 1129 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/* 1130 */       .pattern("XXX")
/* 1131 */       .pattern("X X")
/* 1132 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1133 */       .offerTo(this.exporter);
/* 1134 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.IRON_HOE)
/* 1135 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1136 */       .input(Character.valueOf('X'), ItemTags.IRON_TOOL_MATERIALS)
/* 1137 */       .pattern("XX")
/* 1138 */       .pattern(" #")
/* 1139 */       .pattern(" #")
/* 1140 */       .criterion("has_iron_ingot", conditionsFromTag(ItemTags.IRON_TOOL_MATERIALS))
/* 1141 */       .offerTo(this.exporter);
/* 1142 */     offerReversibleCompactingRecipesWithReverseRecipeGroup(RecipeCategory.MISC, (ItemConvertible)Items.IRON_INGOT, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.IRON_BLOCK, "iron_ingot_from_iron_block", "iron_ingot");
/*      */ 
/*      */     
/* 1145 */     offerReversibleCompactingRecipesWithCompactingRecipeGroup(RecipeCategory.MISC, (ItemConvertible)Items.IRON_NUGGET, RecipeCategory.MISC, (ItemConvertible)Items.IRON_INGOT, "iron_ingot_from_nuggets", "iron_ingot");
/*      */ 
/*      */     
/* 1148 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.IRON_LEGGINGS)
/* 1149 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/* 1150 */       .pattern("XXX")
/* 1151 */       .pattern("X X")
/* 1152 */       .pattern("X X")
/* 1153 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1154 */       .offerTo(this.exporter);
/* 1155 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.IRON_PICKAXE)
/* 1156 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1157 */       .input(Character.valueOf('X'), ItemTags.IRON_TOOL_MATERIALS)
/* 1158 */       .pattern("XXX")
/* 1159 */       .pattern(" # ")
/* 1160 */       .pattern(" # ")
/* 1161 */       .criterion("has_iron_ingot", conditionsFromTag(ItemTags.IRON_TOOL_MATERIALS))
/* 1162 */       .offerTo(this.exporter);
/* 1163 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.IRON_SHOVEL)
/* 1164 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1165 */       .input(Character.valueOf('X'), ItemTags.IRON_TOOL_MATERIALS)
/* 1166 */       .pattern("X")
/* 1167 */       .pattern("#")
/* 1168 */       .pattern("#")
/* 1169 */       .criterion("has_iron_ingot", conditionsFromTag(ItemTags.IRON_TOOL_MATERIALS))
/* 1170 */       .offerTo(this.exporter);
/* 1171 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.IRON_SWORD)
/* 1172 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1173 */       .input(Character.valueOf('X'), ItemTags.IRON_TOOL_MATERIALS)
/* 1174 */       .pattern("X")
/* 1175 */       .pattern("X")
/* 1176 */       .pattern("#")
/* 1177 */       .criterion("has_iron_ingot", conditionsFromTag(ItemTags.IRON_TOOL_MATERIALS))
/* 1178 */       .offerTo(this.exporter);
/* 1179 */     offer2x2CompactingRecipe(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.IRON_TRAPDOOR, (ItemConvertible)Items.IRON_INGOT);
/* 1180 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Items.ITEM_FRAME)
/* 1181 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1182 */       .input(Character.valueOf('X'), (ItemConvertible)Items.LEATHER)
/* 1183 */       .pattern("###")
/* 1184 */       .pattern("#X#")
/* 1185 */       .pattern("###")
/* 1186 */       .criterion("has_leather", conditionsFromItem((ItemConvertible)Items.LEATHER))
/* 1187 */       .offerTo(this.exporter);
/* 1188 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.JUKEBOX)
/* 1189 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 1190 */       .input(Character.valueOf('X'), (ItemConvertible)Items.DIAMOND)
/* 1191 */       .pattern("###")
/* 1192 */       .pattern("#X#")
/* 1193 */       .pattern("###")
/* 1194 */       .criterion("has_diamond", conditionsFromItem((ItemConvertible)Items.DIAMOND))
/* 1195 */       .offerTo(this.exporter);
/* 1196 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.LADDER, 3)
/* 1197 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1198 */       .pattern("# #")
/* 1199 */       .pattern("###")
/* 1200 */       .pattern("# #")
/* 1201 */       .criterion("has_stick", conditionsFromItem((ItemConvertible)Items.STICK))
/* 1202 */       .offerTo(this.exporter);
/* 1203 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.LAPIS_LAZULI, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.LAPIS_BLOCK);
/* 1204 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.LEAD, 2)
/* 1205 */       .input(Character.valueOf('~'), (ItemConvertible)Items.STRING)
/* 1206 */       .pattern("~~ ")
/* 1207 */       .pattern("~~ ")
/* 1208 */       .pattern("  ~")
/* 1209 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/* 1210 */       .offerTo(this.exporter);
/* 1211 */     offer2x2CompactingRecipe(RecipeCategory.MISC, (ItemConvertible)Items.LEATHER, (ItemConvertible)Items.RABBIT_HIDE);
/* 1212 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.LEATHER_BOOTS)
/* 1213 */       .input(Character.valueOf('X'), (ItemConvertible)Items.LEATHER)
/* 1214 */       .pattern("X X")
/* 1215 */       .pattern("X X")
/* 1216 */       .criterion("has_leather", conditionsFromItem((ItemConvertible)Items.LEATHER))
/* 1217 */       .offerTo(this.exporter);
/* 1218 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.LEATHER_CHESTPLATE)
/* 1219 */       .input(Character.valueOf('X'), (ItemConvertible)Items.LEATHER)
/* 1220 */       .pattern("X X")
/* 1221 */       .pattern("XXX")
/* 1222 */       .pattern("XXX")
/* 1223 */       .criterion("has_leather", conditionsFromItem((ItemConvertible)Items.LEATHER))
/* 1224 */       .offerTo(this.exporter);
/* 1225 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.LEATHER_HELMET)
/* 1226 */       .input(Character.valueOf('X'), (ItemConvertible)Items.LEATHER)
/* 1227 */       .pattern("XXX")
/* 1228 */       .pattern("X X")
/* 1229 */       .criterion("has_leather", conditionsFromItem((ItemConvertible)Items.LEATHER))
/* 1230 */       .offerTo(this.exporter);
/* 1231 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.LEATHER_LEGGINGS)
/* 1232 */       .input(Character.valueOf('X'), (ItemConvertible)Items.LEATHER)
/* 1233 */       .pattern("XXX")
/* 1234 */       .pattern("X X")
/* 1235 */       .pattern("X X")
/* 1236 */       .criterion("has_leather", conditionsFromItem((ItemConvertible)Items.LEATHER))
/* 1237 */       .offerTo(this.exporter);
/* 1238 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Items.LEATHER_HORSE_ARMOR)
/* 1239 */       .input(Character.valueOf('X'), (ItemConvertible)Items.LEATHER)
/* 1240 */       .pattern("X X")
/* 1241 */       .pattern("XXX")
/* 1242 */       .pattern("X X")
/* 1243 */       .criterion("has_leather", conditionsFromItem((ItemConvertible)Items.LEATHER))
/* 1244 */       .offerTo(this.exporter);
/* 1245 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.SADDLE)
/* 1246 */       .input(Character.valueOf('X'), (ItemConvertible)Items.LEATHER)
/* 1247 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/* 1248 */       .pattern(" X ")
/* 1249 */       .pattern("X#X")
/* 1250 */       .criterion("has_leather", conditionsFromItem((ItemConvertible)Items.LEATHER))
/* 1251 */       .offerTo(this.exporter);
/* 1252 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.LECTERN)
/* 1253 */       .input(Character.valueOf('S'), ItemTags.WOODEN_SLABS)
/* 1254 */       .input(Character.valueOf('B'), (ItemConvertible)Blocks.BOOKSHELF)
/* 1255 */       .pattern("SSS")
/* 1256 */       .pattern(" B ")
/* 1257 */       .pattern(" S ")
/* 1258 */       .criterion("has_book", conditionsFromItem((ItemConvertible)Items.BOOK))
/* 1259 */       .offerTo(this.exporter);
/* 1260 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.LEVER)
/* 1261 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.COBBLESTONE)
/* 1262 */       .input(Character.valueOf('X'), (ItemConvertible)Items.STICK)
/* 1263 */       .pattern("X")
/* 1264 */       .pattern("#")
/* 1265 */       .criterion("has_cobblestone", conditionsFromItem((ItemConvertible)Blocks.COBBLESTONE))
/* 1266 */       .offerTo(this.exporter);
/* 1267 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.LIGHT_BLUE_DYE, (ItemConvertible)Blocks.BLUE_ORCHID, "light_blue_dye");
/* 1268 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.LIGHT_BLUE_DYE, 2)
/* 1269 */       .input((ItemConvertible)Items.BLUE_DYE)
/* 1270 */       .input((ItemConvertible)Items.WHITE_DYE)
/* 1271 */       .group("light_blue_dye")
/* 1272 */       .criterion("has_blue_dye", conditionsFromItem((ItemConvertible)Items.BLUE_DYE))
/* 1273 */       .criterion("has_white_dye", conditionsFromItem((ItemConvertible)Items.WHITE_DYE))
/* 1274 */       .offerTo(this.exporter, "light_blue_dye_from_blue_white_dye");
/* 1275 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.LIGHT_GRAY_DYE, (ItemConvertible)Blocks.AZURE_BLUET, "light_gray_dye");
/* 1276 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.LIGHT_GRAY_DYE, 2)
/* 1277 */       .input((ItemConvertible)Items.GRAY_DYE)
/* 1278 */       .input((ItemConvertible)Items.WHITE_DYE)
/* 1279 */       .group("light_gray_dye")
/* 1280 */       .criterion("has_gray_dye", conditionsFromItem((ItemConvertible)Items.GRAY_DYE))
/* 1281 */       .criterion("has_white_dye", conditionsFromItem((ItemConvertible)Items.WHITE_DYE))
/* 1282 */       .offerTo(this.exporter, "light_gray_dye_from_gray_white_dye");
/* 1283 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.LIGHT_GRAY_DYE, 3)
/* 1284 */       .input((ItemConvertible)Items.BLACK_DYE)
/* 1285 */       .input((ItemConvertible)Items.WHITE_DYE, 2)
/* 1286 */       .group("light_gray_dye")
/* 1287 */       .criterion("has_white_dye", conditionsFromItem((ItemConvertible)Items.WHITE_DYE))
/* 1288 */       .criterion("has_black_dye", conditionsFromItem((ItemConvertible)Items.BLACK_DYE))
/* 1289 */       .offerTo(this.exporter, "light_gray_dye_from_black_white_dye");
/* 1290 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.LIGHT_GRAY_DYE, (ItemConvertible)Blocks.OXEYE_DAISY, "light_gray_dye");
/* 1291 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.LIGHT_GRAY_DYE, (ItemConvertible)Blocks.WHITE_TULIP, "light_gray_dye");
/* 1292 */     offerPressurePlateRecipe((ItemConvertible)Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE, (ItemConvertible)Items.GOLD_INGOT);
/* 1293 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.LIGHTNING_ROD)
/* 1294 */       .input(Character.valueOf('#'), (ItemConvertible)Items.COPPER_INGOT)
/* 1295 */       .pattern("#")
/* 1296 */       .pattern("#")
/* 1297 */       .pattern("#")
/* 1298 */       .criterion("has_copper_ingot", conditionsFromItem((ItemConvertible)Items.COPPER_INGOT))
/* 1299 */       .offerTo(this.exporter);
/* 1300 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.LIME_DYE, 2)
/* 1301 */       .input((ItemConvertible)Items.GREEN_DYE)
/* 1302 */       .input((ItemConvertible)Items.WHITE_DYE)
/* 1303 */       .criterion("has_green_dye", conditionsFromItem((ItemConvertible)Items.GREEN_DYE))
/* 1304 */       .criterion("has_white_dye", conditionsFromItem((ItemConvertible)Items.WHITE_DYE))
/* 1305 */       .offerTo(this.exporter);
/* 1306 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.JACK_O_LANTERN)
/* 1307 */       .input(Character.valueOf('A'), (ItemConvertible)Blocks.CARVED_PUMPKIN)
/* 1308 */       .input(Character.valueOf('B'), (ItemConvertible)Blocks.TORCH)
/* 1309 */       .pattern("A")
/* 1310 */       .pattern("B")
/* 1311 */       .criterion("has_carved_pumpkin", conditionsFromItem((ItemConvertible)Blocks.CARVED_PUMPKIN))
/* 1312 */       .offerTo(this.exporter);
/* 1313 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.MAGENTA_DYE, (ItemConvertible)Blocks.ALLIUM, "magenta_dye");
/* 1314 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.MAGENTA_DYE, 4)
/* 1315 */       .input((ItemConvertible)Items.BLUE_DYE)
/* 1316 */       .input((ItemConvertible)Items.RED_DYE, 2)
/* 1317 */       .input((ItemConvertible)Items.WHITE_DYE)
/* 1318 */       .group("magenta_dye")
/* 1319 */       .criterion("has_blue_dye", conditionsFromItem((ItemConvertible)Items.BLUE_DYE))
/* 1320 */       .criterion("has_rose_red", conditionsFromItem((ItemConvertible)Items.RED_DYE))
/* 1321 */       .criterion("has_white_dye", conditionsFromItem((ItemConvertible)Items.WHITE_DYE))
/* 1322 */       .offerTo(this.exporter, "magenta_dye_from_blue_red_white_dye");
/* 1323 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.MAGENTA_DYE, 3)
/* 1324 */       .input((ItemConvertible)Items.BLUE_DYE)
/* 1325 */       .input((ItemConvertible)Items.RED_DYE)
/* 1326 */       .input((ItemConvertible)Items.PINK_DYE)
/* 1327 */       .group("magenta_dye")
/* 1328 */       .criterion("has_pink_dye", conditionsFromItem((ItemConvertible)Items.PINK_DYE))
/* 1329 */       .criterion("has_blue_dye", conditionsFromItem((ItemConvertible)Items.BLUE_DYE))
/* 1330 */       .criterion("has_red_dye", conditionsFromItem((ItemConvertible)Items.RED_DYE))
/* 1331 */       .offerTo(this.exporter, "magenta_dye_from_blue_red_pink");
/* 1332 */     offerShapelessRecipe((ItemConvertible)Items.MAGENTA_DYE, (ItemConvertible)Blocks.LILAC, "magenta_dye", 2);
/* 1333 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.MAGENTA_DYE, 2)
/* 1334 */       .input((ItemConvertible)Items.PURPLE_DYE)
/* 1335 */       .input((ItemConvertible)Items.PINK_DYE)
/* 1336 */       .group("magenta_dye")
/* 1337 */       .criterion("has_pink_dye", conditionsFromItem((ItemConvertible)Items.PINK_DYE))
/* 1338 */       .criterion("has_purple_dye", conditionsFromItem((ItemConvertible)Items.PURPLE_DYE))
/* 1339 */       .offerTo(this.exporter, "magenta_dye_from_purple_and_pink");
/* 1340 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MAGMA_BLOCK, (ItemConvertible)Items.MAGMA_CREAM);
/* 1341 */     createShapeless(RecipeCategory.BREWING, (ItemConvertible)Items.MAGMA_CREAM)
/* 1342 */       .input((ItemConvertible)Items.BLAZE_POWDER)
/* 1343 */       .input((ItemConvertible)Items.SLIME_BALL)
/* 1344 */       .criterion("has_blaze_powder", conditionsFromItem((ItemConvertible)Items.BLAZE_POWDER))
/* 1345 */       .offerTo(this.exporter);
/* 1346 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Items.MAP)
/* 1347 */       .input(Character.valueOf('#'), (ItemConvertible)Items.PAPER)
/* 1348 */       .input(Character.valueOf('X'), (ItemConvertible)Items.COMPASS)
/* 1349 */       .pattern("###")
/* 1350 */       .pattern("#X#")
/* 1351 */       .pattern("###")
/* 1352 */       .criterion("has_compass", conditionsFromItem((ItemConvertible)Items.COMPASS))
/* 1353 */       .offerTo(this.exporter);
/* 1354 */     offerCompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MELON, (ItemConvertible)Items.MELON_SLICE, "has_melon");
/* 1355 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.MELON_SEEDS)
/* 1356 */       .input((ItemConvertible)Items.MELON_SLICE)
/* 1357 */       .criterion("has_melon", conditionsFromItem((ItemConvertible)Items.MELON_SLICE))
/* 1358 */       .offerTo(this.exporter);
/* 1359 */     createShaped(RecipeCategory.TRANSPORTATION, (ItemConvertible)Items.MINECART)
/* 1360 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/* 1361 */       .pattern("# #")
/* 1362 */       .pattern("###")
/* 1363 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1364 */       .offerTo(this.exporter);
/* 1365 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_COBBLESTONE)
/* 1366 */       .input((ItemConvertible)Blocks.COBBLESTONE)
/* 1367 */       .input((ItemConvertible)Blocks.VINE)
/* 1368 */       .group("mossy_cobblestone")
/* 1369 */       .criterion("has_vine", conditionsFromItem((ItemConvertible)Blocks.VINE))
/* 1370 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Blocks.MOSSY_COBBLESTONE, (ItemConvertible)Blocks.VINE));
/* 1371 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_STONE_BRICKS)
/* 1372 */       .input((ItemConvertible)Blocks.STONE_BRICKS)
/* 1373 */       .input((ItemConvertible)Blocks.VINE)
/* 1374 */       .group("mossy_stone_bricks")
/* 1375 */       .criterion("has_vine", conditionsFromItem((ItemConvertible)Blocks.VINE))
/* 1376 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Blocks.MOSSY_STONE_BRICKS, (ItemConvertible)Blocks.VINE));
/* 1377 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_COBBLESTONE)
/* 1378 */       .input((ItemConvertible)Blocks.COBBLESTONE)
/* 1379 */       .input((ItemConvertible)Blocks.MOSS_BLOCK)
/* 1380 */       .group("mossy_cobblestone")
/* 1381 */       .criterion("has_moss_block", conditionsFromItem((ItemConvertible)Blocks.MOSS_BLOCK))
/* 1382 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Blocks.MOSSY_COBBLESTONE, (ItemConvertible)Blocks.MOSS_BLOCK));
/* 1383 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_STONE_BRICKS)
/* 1384 */       .input((ItemConvertible)Blocks.STONE_BRICKS)
/* 1385 */       .input((ItemConvertible)Blocks.MOSS_BLOCK)
/* 1386 */       .group("mossy_stone_bricks")
/* 1387 */       .criterion("has_moss_block", conditionsFromItem((ItemConvertible)Blocks.MOSS_BLOCK))
/* 1388 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Blocks.MOSSY_STONE_BRICKS, (ItemConvertible)Blocks.MOSS_BLOCK));
/* 1389 */     createShapeless(RecipeCategory.FOOD, (ItemConvertible)Items.MUSHROOM_STEW)
/* 1390 */       .input((ItemConvertible)Blocks.BROWN_MUSHROOM)
/* 1391 */       .input((ItemConvertible)Blocks.RED_MUSHROOM)
/* 1392 */       .input((ItemConvertible)Items.BOWL)
/* 1393 */       .criterion("has_mushroom_stew", conditionsFromItem((ItemConvertible)Items.MUSHROOM_STEW))
/* 1394 */       .criterion("has_bowl", conditionsFromItem((ItemConvertible)Items.BOWL))
/* 1395 */       .criterion("has_brown_mushroom", conditionsFromItem((ItemConvertible)Blocks.BROWN_MUSHROOM))
/* 1396 */       .criterion("has_red_mushroom", conditionsFromItem((ItemConvertible)Blocks.RED_MUSHROOM))
/* 1397 */       .offerTo(this.exporter);
/* 1398 */     Registries.ITEM.stream().forEach(item -> {
/*      */           SuspiciousStewIngredient suspiciousStewIngredient = SuspiciousStewIngredient.of((ItemConvertible)item);
/*      */           if (suspiciousStewIngredient != null) {
/*      */             offerSuspiciousStewRecipe(item, suspiciousStewIngredient);
/*      */           }
/*      */         });
/* 1404 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.NETHER_BRICKS, (ItemConvertible)Items.NETHER_BRICK);
/* 1405 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RESIN_BRICKS, (ItemConvertible)Items.RESIN_BRICK);
/* 1406 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.RESIN_CLUMP, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.RESIN_BLOCK);
/* 1407 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Blocks.CREAKING_HEART)
/* 1408 */       .input(Character.valueOf('R'), (ItemConvertible)Items.RESIN_BLOCK)
/* 1409 */       .input(Character.valueOf('L'), (ItemConvertible)Blocks.PALE_OAK_LOG)
/* 1410 */       .pattern(" L ")
/* 1411 */       .pattern(" R ")
/* 1412 */       .pattern(" L ")
/* 1413 */       .criterion("has_resin_block", conditionsFromItem((ItemConvertible)Items.RESIN_BLOCK))
/* 1414 */       .offerTo(this.exporter);
/* 1415 */     offerCompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.NETHER_WART_BLOCK, (ItemConvertible)Items.NETHER_WART);
/* 1416 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.NOTE_BLOCK)
/* 1417 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 1418 */       .input(Character.valueOf('X'), (ItemConvertible)Items.REDSTONE)
/* 1419 */       .pattern("###")
/* 1420 */       .pattern("#X#")
/* 1421 */       .pattern("###")
/* 1422 */       .criterion("has_redstone", conditionsFromItem((ItemConvertible)Items.REDSTONE))
/* 1423 */       .offerTo(this.exporter);
/* 1424 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.OBSERVER)
/* 1425 */       .input(Character.valueOf('Q'), (ItemConvertible)Items.QUARTZ)
/* 1426 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/* 1427 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.COBBLESTONE)
/* 1428 */       .pattern("###")
/* 1429 */       .pattern("RRQ")
/* 1430 */       .pattern("###")
/* 1431 */       .criterion("has_quartz", conditionsFromItem((ItemConvertible)Items.QUARTZ))
/* 1432 */       .offerTo(this.exporter);
/* 1433 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.ORANGE_DYE, (ItemConvertible)Blocks.ORANGE_TULIP, "orange_dye");
/* 1434 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.ORANGE_DYE, 2)
/* 1435 */       .input((ItemConvertible)Items.RED_DYE)
/* 1436 */       .input((ItemConvertible)Items.YELLOW_DYE)
/* 1437 */       .group("orange_dye")
/* 1438 */       .criterion("has_red_dye", conditionsFromItem((ItemConvertible)Items.RED_DYE))
/* 1439 */       .criterion("has_yellow_dye", conditionsFromItem((ItemConvertible)Items.YELLOW_DYE))
/* 1440 */       .offerTo(this.exporter, "orange_dye_from_red_yellow");
/* 1441 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Items.PAINTING)
/* 1442 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1443 */       .input(Character.valueOf('X'), ItemTags.WOOL)
/* 1444 */       .pattern("###")
/* 1445 */       .pattern("#X#")
/* 1446 */       .pattern("###")
/* 1447 */       .criterion("has_wool", conditionsFromTag(ItemTags.WOOL))
/* 1448 */       .offerTo(this.exporter);
/* 1449 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Items.PAPER, 3)
/* 1450 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.SUGAR_CANE)
/* 1451 */       .pattern("###")
/* 1452 */       .criterion("has_reeds", conditionsFromItem((ItemConvertible)Blocks.SUGAR_CANE))
/* 1453 */       .offerTo(this.exporter);
/* 1454 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_PILLAR, 2)
/* 1455 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.QUARTZ_BLOCK)
/* 1456 */       .pattern("#")
/* 1457 */       .pattern("#")
/* 1458 */       .criterion("has_chiseled_quartz_block", conditionsFromItem((ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK))
/* 1459 */       .criterion("has_quartz_block", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_BLOCK))
/* 1460 */       .criterion("has_quartz_pillar", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_PILLAR))
/* 1461 */       .offerTo(this.exporter);
/* 1462 */     offerCompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PACKED_ICE, (ItemConvertible)Blocks.ICE);
/* 1463 */     offerShapelessRecipe((ItemConvertible)Items.PINK_DYE, (ItemConvertible)Blocks.PEONY, "pink_dye", 2);
/* 1464 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.PINK_DYE, (ItemConvertible)Blocks.PINK_TULIP, "pink_dye");
/* 1465 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.PINK_DYE, (ItemConvertible)Blocks.CACTUS_FLOWER, "pink_dye");
/* 1466 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.PINK_DYE, 2)
/* 1467 */       .input((ItemConvertible)Items.RED_DYE)
/* 1468 */       .input((ItemConvertible)Items.WHITE_DYE)
/* 1469 */       .group("pink_dye")
/* 1470 */       .criterion("has_white_dye", conditionsFromItem((ItemConvertible)Items.WHITE_DYE))
/* 1471 */       .criterion("has_red_dye", conditionsFromItem((ItemConvertible)Items.RED_DYE))
/* 1472 */       .offerTo(this.exporter, "pink_dye_from_red_white_dye");
/* 1473 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.PISTON)
/* 1474 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/* 1475 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.COBBLESTONE)
/* 1476 */       .input(Character.valueOf('T'), ItemTags.PLANKS)
/* 1477 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/* 1478 */       .pattern("TTT")
/* 1479 */       .pattern("#X#")
/* 1480 */       .pattern("#R#")
/* 1481 */       .criterion("has_redstone", conditionsFromItem((ItemConvertible)Items.REDSTONE))
/* 1482 */       .offerTo(this.exporter);
/* 1483 */     offerPolishedStoneRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BASALT, (ItemConvertible)Blocks.BASALT);
/* 1484 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PRISMARINE, (ItemConvertible)Items.PRISMARINE_SHARD);
/* 1485 */     offerCompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PRISMARINE_BRICKS, (ItemConvertible)Items.PRISMARINE_SHARD);
/* 1486 */     createShapeless(RecipeCategory.FOOD, (ItemConvertible)Items.PUMPKIN_PIE)
/* 1487 */       .input((ItemConvertible)Blocks.PUMPKIN)
/* 1488 */       .input((ItemConvertible)Items.SUGAR)
/* 1489 */       .input(ItemTags.EGGS)
/* 1490 */       .criterion("has_carved_pumpkin", conditionsFromItem((ItemConvertible)Blocks.CARVED_PUMPKIN))
/* 1491 */       .criterion("has_pumpkin", conditionsFromItem((ItemConvertible)Blocks.PUMPKIN))
/* 1492 */       .offerTo(this.exporter);
/* 1493 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.PUMPKIN_SEEDS, 4)
/* 1494 */       .input((ItemConvertible)Blocks.PUMPKIN)
/* 1495 */       .criterion("has_pumpkin", conditionsFromItem((ItemConvertible)Blocks.PUMPKIN))
/* 1496 */       .offerTo(this.exporter);
/* 1497 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.PURPLE_DYE, 2)
/* 1498 */       .input((ItemConvertible)Items.BLUE_DYE)
/* 1499 */       .input((ItemConvertible)Items.RED_DYE)
/* 1500 */       .criterion("has_blue_dye", conditionsFromItem((ItemConvertible)Items.BLUE_DYE))
/* 1501 */       .criterion("has_red_dye", conditionsFromItem((ItemConvertible)Items.RED_DYE))
/* 1502 */       .offerTo(this.exporter);
/* 1503 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SHULKER_BOX)
/* 1504 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.CHEST)
/* 1505 */       .input(Character.valueOf('-'), (ItemConvertible)Items.SHULKER_SHELL)
/* 1506 */       .pattern("-")
/* 1507 */       .pattern("#")
/* 1508 */       .pattern("-")
/* 1509 */       .criterion("has_shulker_shell", conditionsFromItem((ItemConvertible)Items.SHULKER_SHELL))
/* 1510 */       .offerTo(this.exporter);
/* 1511 */     generateDyedShulkerBoxes();
/* 1512 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PURPUR_BLOCK, 4)
/* 1513 */       .input(Character.valueOf('F'), (ItemConvertible)Items.POPPED_CHORUS_FRUIT)
/* 1514 */       .pattern("FF")
/* 1515 */       .pattern("FF")
/* 1516 */       .criterion("has_chorus_fruit_popped", conditionsFromItem((ItemConvertible)Items.POPPED_CHORUS_FRUIT))
/* 1517 */       .offerTo(this.exporter);
/* 1518 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PURPUR_PILLAR)
/* 1519 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.PURPUR_SLAB)
/* 1520 */       .pattern("#")
/* 1521 */       .pattern("#")
/* 1522 */       .criterion("has_purpur_block", conditionsFromItem((ItemConvertible)Blocks.PURPUR_BLOCK))
/* 1523 */       .offerTo(this.exporter);
/* 1524 */     createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PURPUR_SLAB, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.PURPUR_BLOCK, (ItemConvertible)Blocks.PURPUR_PILLAR
/* 1525 */           })).criterion("has_purpur_block", conditionsFromItem((ItemConvertible)Blocks.PURPUR_BLOCK))
/* 1526 */       .offerTo(this.exporter);
/* 1527 */     createStairsRecipe((ItemConvertible)Blocks.PURPUR_STAIRS, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.PURPUR_BLOCK, (ItemConvertible)Blocks.PURPUR_PILLAR
/* 1528 */           })).criterion("has_purpur_block", conditionsFromItem((ItemConvertible)Blocks.PURPUR_BLOCK))
/* 1529 */       .offerTo(this.exporter);
/* 1530 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_BLOCK, (ItemConvertible)Items.QUARTZ);
/* 1531 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_BRICKS, 4)
/* 1532 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.QUARTZ_BLOCK)
/* 1533 */       .pattern("##")
/* 1534 */       .pattern("##")
/* 1535 */       .criterion("has_quartz_block", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_BLOCK))
/* 1536 */       .offerTo(this.exporter);
/* 1537 */     createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_SLAB, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK, (ItemConvertible)Blocks.QUARTZ_BLOCK, (ItemConvertible)Blocks.QUARTZ_PILLAR
/*      */ 
/*      */           
/* 1540 */           })).criterion("has_chiseled_quartz_block", conditionsFromItem((ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK))
/* 1541 */       .criterion("has_quartz_block", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_BLOCK))
/* 1542 */       .criterion("has_quartz_pillar", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_PILLAR))
/* 1543 */       .offerTo(this.exporter);
/* 1544 */     createStairsRecipe((ItemConvertible)Blocks.QUARTZ_STAIRS, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK, (ItemConvertible)Blocks.QUARTZ_BLOCK, (ItemConvertible)Blocks.QUARTZ_PILLAR
/* 1545 */           })).criterion("has_chiseled_quartz_block", conditionsFromItem((ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK))
/* 1546 */       .criterion("has_quartz_block", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_BLOCK))
/* 1547 */       .criterion("has_quartz_pillar", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_PILLAR))
/* 1548 */       .offerTo(this.exporter);
/* 1549 */     createShapeless(RecipeCategory.FOOD, (ItemConvertible)Items.RABBIT_STEW)
/* 1550 */       .input((ItemConvertible)Items.BAKED_POTATO)
/* 1551 */       .input((ItemConvertible)Items.COOKED_RABBIT)
/* 1552 */       .input((ItemConvertible)Items.BOWL)
/* 1553 */       .input((ItemConvertible)Items.CARROT)
/* 1554 */       .input((ItemConvertible)Blocks.BROWN_MUSHROOM)
/* 1555 */       .group("rabbit_stew")
/* 1556 */       .criterion("has_cooked_rabbit", conditionsFromItem((ItemConvertible)Items.COOKED_RABBIT))
/* 1557 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Items.RABBIT_STEW, (ItemConvertible)Items.BROWN_MUSHROOM));
/* 1558 */     createShapeless(RecipeCategory.FOOD, (ItemConvertible)Items.RABBIT_STEW)
/* 1559 */       .input((ItemConvertible)Items.BAKED_POTATO)
/* 1560 */       .input((ItemConvertible)Items.COOKED_RABBIT)
/* 1561 */       .input((ItemConvertible)Items.BOWL)
/* 1562 */       .input((ItemConvertible)Items.CARROT)
/* 1563 */       .input((ItemConvertible)Blocks.RED_MUSHROOM)
/* 1564 */       .group("rabbit_stew")
/* 1565 */       .criterion("has_cooked_rabbit", conditionsFromItem((ItemConvertible)Items.COOKED_RABBIT))
/* 1566 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Items.RABBIT_STEW, (ItemConvertible)Items.RED_MUSHROOM));
/* 1567 */     createShaped(RecipeCategory.TRANSPORTATION, (ItemConvertible)Blocks.RAIL, 16)
/* 1568 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1569 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_INGOT)
/* 1570 */       .pattern("X X")
/* 1571 */       .pattern("X#X")
/* 1572 */       .pattern("X X")
/* 1573 */       .criterion("has_minecart", conditionsFromItem((ItemConvertible)Items.MINECART))
/* 1574 */       .offerTo(this.exporter);
/* 1575 */     offerReversibleCompactingRecipes(RecipeCategory.REDSTONE, (ItemConvertible)Items.REDSTONE, RecipeCategory.REDSTONE, (ItemConvertible)Items.REDSTONE_BLOCK);
/* 1576 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.REDSTONE_LAMP)
/* 1577 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/* 1578 */       .input(Character.valueOf('G'), (ItemConvertible)Blocks.GLOWSTONE)
/* 1579 */       .pattern(" R ")
/* 1580 */       .pattern("RGR")
/* 1581 */       .pattern(" R ")
/* 1582 */       .criterion("has_glowstone", conditionsFromItem((ItemConvertible)Blocks.GLOWSTONE))
/* 1583 */       .offerTo(this.exporter);
/* 1584 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.REDSTONE_TORCH)
/* 1585 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1586 */       .input(Character.valueOf('X'), (ItemConvertible)Items.REDSTONE)
/* 1587 */       .pattern("X")
/* 1588 */       .pattern("#")
/* 1589 */       .criterion("has_redstone", conditionsFromItem((ItemConvertible)Items.REDSTONE))
/* 1590 */       .offerTo(this.exporter);
/* 1591 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.RED_DYE, (ItemConvertible)Items.BEETROOT, "red_dye");
/* 1592 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.RED_DYE, (ItemConvertible)Blocks.POPPY, "red_dye");
/* 1593 */     offerShapelessRecipe((ItemConvertible)Items.RED_DYE, (ItemConvertible)Blocks.ROSE_BUSH, "red_dye", 2);
/* 1594 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.ORANGE_DYE, (ItemConvertible)Blocks.OPEN_EYEBLOSSOM, "orange_dye");
/* 1595 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.GRAY_DYE, (ItemConvertible)Blocks.CLOSED_EYEBLOSSOM, "gray_dye");
/* 1596 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.RED_DYE)
/* 1597 */       .input((ItemConvertible)Blocks.RED_TULIP)
/* 1598 */       .group("red_dye")
/* 1599 */       .criterion("has_red_flower", conditionsFromItem((ItemConvertible)Blocks.RED_TULIP))
/* 1600 */       .offerTo(this.exporter, "red_dye_from_tulip");
/* 1601 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RED_NETHER_BRICKS)
/* 1602 */       .input(Character.valueOf('W'), (ItemConvertible)Items.NETHER_WART)
/* 1603 */       .input(Character.valueOf('N'), (ItemConvertible)Items.NETHER_BRICK)
/* 1604 */       .pattern("NW")
/* 1605 */       .pattern("WN")
/* 1606 */       .criterion("has_nether_wart", conditionsFromItem((ItemConvertible)Items.NETHER_WART))
/* 1607 */       .offerTo(this.exporter);
/* 1608 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RED_SANDSTONE)
/* 1609 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.RED_SAND)
/* 1610 */       .pattern("##")
/* 1611 */       .pattern("##")
/* 1612 */       .criterion("has_sand", conditionsFromItem((ItemConvertible)Blocks.RED_SAND))
/* 1613 */       .offerTo(this.exporter);
/* 1614 */     createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RED_SANDSTONE_SLAB, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.RED_SANDSTONE, (ItemConvertible)Blocks.CHISELED_RED_SANDSTONE
/* 1615 */           })).criterion("has_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.RED_SANDSTONE))
/* 1616 */       .criterion("has_chiseled_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.CHISELED_RED_SANDSTONE))
/* 1617 */       .offerTo(this.exporter);
/* 1618 */     createStairsRecipe((ItemConvertible)Blocks.RED_SANDSTONE_STAIRS, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.RED_SANDSTONE, (ItemConvertible)Blocks.CHISELED_RED_SANDSTONE, (ItemConvertible)Blocks.CUT_RED_SANDSTONE
/* 1619 */           })).criterion("has_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.RED_SANDSTONE))
/* 1620 */       .criterion("has_chiseled_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.CHISELED_RED_SANDSTONE))
/* 1621 */       .criterion("has_cut_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.CUT_RED_SANDSTONE))
/* 1622 */       .offerTo(this.exporter);
/* 1623 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.REPEATER)
/* 1624 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.REDSTONE_TORCH)
/* 1625 */       .input(Character.valueOf('X'), (ItemConvertible)Items.REDSTONE)
/* 1626 */       .input(Character.valueOf('I'), (ItemConvertible)Blocks.STONE)
/* 1627 */       .pattern("#X#")
/* 1628 */       .pattern("III")
/* 1629 */       .criterion("has_redstone_torch", conditionsFromItem((ItemConvertible)Blocks.REDSTONE_TORCH))
/* 1630 */       .offerTo(this.exporter);
/* 1631 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SANDSTONE, (ItemConvertible)Blocks.SAND);
/* 1632 */     createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SANDSTONE_SLAB, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.SANDSTONE, (ItemConvertible)Blocks.CHISELED_SANDSTONE
/* 1633 */           })).criterion("has_sandstone", conditionsFromItem((ItemConvertible)Blocks.SANDSTONE))
/* 1634 */       .criterion("has_chiseled_sandstone", conditionsFromItem((ItemConvertible)Blocks.CHISELED_SANDSTONE))
/* 1635 */       .offerTo(this.exporter);
/* 1636 */     createStairsRecipe((ItemConvertible)Blocks.SANDSTONE_STAIRS, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.SANDSTONE, (ItemConvertible)Blocks.CHISELED_SANDSTONE, (ItemConvertible)Blocks.CUT_SANDSTONE
/* 1637 */           })).criterion("has_sandstone", conditionsFromItem((ItemConvertible)Blocks.SANDSTONE))
/* 1638 */       .criterion("has_chiseled_sandstone", conditionsFromItem((ItemConvertible)Blocks.CHISELED_SANDSTONE))
/* 1639 */       .criterion("has_cut_sandstone", conditionsFromItem((ItemConvertible)Blocks.CUT_SANDSTONE))
/* 1640 */       .offerTo(this.exporter);
/* 1641 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SEA_LANTERN)
/* 1642 */       .input(Character.valueOf('S'), (ItemConvertible)Items.PRISMARINE_SHARD)
/* 1643 */       .input(Character.valueOf('C'), (ItemConvertible)Items.PRISMARINE_CRYSTALS)
/* 1644 */       .pattern("SCS")
/* 1645 */       .pattern("CCC")
/* 1646 */       .pattern("SCS")
/* 1647 */       .criterion("has_prismarine_crystals", conditionsFromItem((ItemConvertible)Items.PRISMARINE_CRYSTALS))
/* 1648 */       .offerTo(this.exporter);
/* 1649 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.SHEARS)
/* 1650 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/* 1651 */       .pattern(" #")
/* 1652 */       .pattern("# ")
/* 1653 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1654 */       .offerTo(this.exporter);
/* 1655 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.SHIELD)
/* 1656 */       .input(Character.valueOf('W'), ItemTags.WOODEN_TOOL_MATERIALS)
/* 1657 */       .input(Character.valueOf('o'), (ItemConvertible)Items.IRON_INGOT)
/* 1658 */       .pattern("WoW")
/* 1659 */       .pattern("WWW")
/* 1660 */       .pattern(" W ")
/* 1661 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1662 */       .offerTo(this.exporter);
/* 1663 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.SLIME_BALL, RecipeCategory.REDSTONE, (ItemConvertible)Items.SLIME_BLOCK);
/* 1664 */     offerCutCopperRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_RED_SANDSTONE, (ItemConvertible)Blocks.RED_SANDSTONE);
/* 1665 */     offerCutCopperRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_SANDSTONE, (ItemConvertible)Blocks.SANDSTONE);
/* 1666 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SNOW_BLOCK, (ItemConvertible)Items.SNOWBALL);
/* 1667 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SNOW, 6)
/* 1668 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.SNOW_BLOCK)
/* 1669 */       .pattern("###")
/* 1670 */       .criterion("has_snowball", conditionsFromItem((ItemConvertible)Items.SNOWBALL))
/* 1671 */       .offerTo(this.exporter);
/* 1672 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SOUL_CAMPFIRE)
/* 1673 */       .input(Character.valueOf('L'), ItemTags.LOGS)
/* 1674 */       .input(Character.valueOf('S'), (ItemConvertible)Items.STICK)
/* 1675 */       .input(Character.valueOf('#'), ItemTags.SOUL_FIRE_BASE_BLOCKS)
/* 1676 */       .pattern(" S ")
/* 1677 */       .pattern("S#S")
/* 1678 */       .pattern("LLL")
/* 1679 */       .criterion("has_soul_sand", conditionsFromTag(ItemTags.SOUL_FIRE_BASE_BLOCKS))
/* 1680 */       .offerTo(this.exporter);
/* 1681 */     createShaped(RecipeCategory.BREWING, (ItemConvertible)Items.GLISTERING_MELON_SLICE)
/* 1682 */       .input(Character.valueOf('#'), (ItemConvertible)Items.GOLD_NUGGET)
/* 1683 */       .input(Character.valueOf('X'), (ItemConvertible)Items.MELON_SLICE)
/* 1684 */       .pattern("###")
/* 1685 */       .pattern("#X#")
/* 1686 */       .pattern("###")
/* 1687 */       .criterion("has_melon", conditionsFromItem((ItemConvertible)Items.MELON_SLICE))
/* 1688 */       .offerTo(this.exporter);
/* 1689 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.SPECTRAL_ARROW, 2)
/* 1690 */       .input(Character.valueOf('#'), (ItemConvertible)Items.GLOWSTONE_DUST)
/* 1691 */       .input(Character.valueOf('X'), (ItemConvertible)Items.ARROW)
/* 1692 */       .pattern(" # ")
/* 1693 */       .pattern("#X#")
/* 1694 */       .pattern(" # ")
/* 1695 */       .criterion("has_glowstone_dust", conditionsFromItem((ItemConvertible)Items.GLOWSTONE_DUST))
/* 1696 */       .offerTo(this.exporter);
/* 1697 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.SPYGLASS)
/* 1698 */       .input(Character.valueOf('#'), (ItemConvertible)Items.AMETHYST_SHARD)
/* 1699 */       .input(Character.valueOf('X'), (ItemConvertible)Items.COPPER_INGOT)
/* 1700 */       .pattern(" # ")
/* 1701 */       .pattern(" X ")
/* 1702 */       .pattern(" X ")
/* 1703 */       .criterion("has_amethyst_shard", conditionsFromItem((ItemConvertible)Items.AMETHYST_SHARD))
/* 1704 */       .offerTo(this.exporter);
/* 1705 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Items.STICK, 4)
/* 1706 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 1707 */       .pattern("#")
/* 1708 */       .pattern("#")
/* 1709 */       .group("sticks")
/* 1710 */       .criterion("has_planks", conditionsFromTag(ItemTags.PLANKS))
/* 1711 */       .offerTo(this.exporter);
/* 1712 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Items.STICK, 1)
/* 1713 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.BAMBOO)
/* 1714 */       .pattern("#")
/* 1715 */       .pattern("#")
/* 1716 */       .group("sticks")
/* 1717 */       .criterion("has_bamboo", conditionsFromItem((ItemConvertible)Blocks.BAMBOO))
/* 1718 */       .offerTo(this.exporter, "stick_from_bamboo_item");
/* 1719 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.STICKY_PISTON)
/* 1720 */       .input(Character.valueOf('P'), (ItemConvertible)Blocks.PISTON)
/* 1721 */       .input(Character.valueOf('S'), (ItemConvertible)Items.SLIME_BALL)
/* 1722 */       .pattern("S")
/* 1723 */       .pattern("P")
/* 1724 */       .criterion("has_slime_ball", conditionsFromItem((ItemConvertible)Items.SLIME_BALL))
/* 1725 */       .offerTo(this.exporter);
/* 1726 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_BRICKS, 4)
/* 1727 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.STONE)
/* 1728 */       .pattern("##")
/* 1729 */       .pattern("##")
/* 1730 */       .criterion("has_stone", conditionsFromItem((ItemConvertible)Blocks.STONE))
/* 1731 */       .offerTo(this.exporter);
/* 1732 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.STONE_AXE)
/* 1733 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1734 */       .input(Character.valueOf('X'), ItemTags.STONE_TOOL_MATERIALS)
/* 1735 */       .pattern("XX")
/* 1736 */       .pattern("X#")
/* 1737 */       .pattern(" #")
/* 1738 */       .criterion("has_cobblestone", conditionsFromTag(ItemTags.STONE_TOOL_MATERIALS))
/* 1739 */       .offerTo(this.exporter);
/* 1740 */     createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_BRICK_SLAB, Ingredient.ofItem((ItemConvertible)Blocks.STONE_BRICKS))
/* 1741 */       .criterion("has_stone_bricks", conditionsFromTag(ItemTags.STONE_BRICKS))
/* 1742 */       .offerTo(this.exporter);
/* 1743 */     createStairsRecipe((ItemConvertible)Blocks.STONE_BRICK_STAIRS, Ingredient.ofItem((ItemConvertible)Blocks.STONE_BRICKS))
/* 1744 */       .criterion("has_stone_bricks", conditionsFromTag(ItemTags.STONE_BRICKS))
/* 1745 */       .offerTo(this.exporter);
/* 1746 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.STONE_HOE)
/* 1747 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1748 */       .input(Character.valueOf('X'), ItemTags.STONE_TOOL_MATERIALS)
/* 1749 */       .pattern("XX")
/* 1750 */       .pattern(" #")
/* 1751 */       .pattern(" #")
/* 1752 */       .criterion("has_cobblestone", conditionsFromTag(ItemTags.STONE_TOOL_MATERIALS))
/* 1753 */       .offerTo(this.exporter);
/* 1754 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.STONE_PICKAXE)
/* 1755 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1756 */       .input(Character.valueOf('X'), ItemTags.STONE_TOOL_MATERIALS)
/* 1757 */       .pattern("XXX")
/* 1758 */       .pattern(" # ")
/* 1759 */       .pattern(" # ")
/* 1760 */       .criterion("has_cobblestone", conditionsFromTag(ItemTags.STONE_TOOL_MATERIALS))
/* 1761 */       .offerTo(this.exporter);
/* 1762 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.STONE_SHOVEL)
/* 1763 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1764 */       .input(Character.valueOf('X'), ItemTags.STONE_TOOL_MATERIALS)
/* 1765 */       .pattern("X")
/* 1766 */       .pattern("#")
/* 1767 */       .pattern("#")
/* 1768 */       .criterion("has_cobblestone", conditionsFromTag(ItemTags.STONE_TOOL_MATERIALS))
/* 1769 */       .offerTo(this.exporter);
/* 1770 */     offerSlabRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_STONE_SLAB, (ItemConvertible)Blocks.SMOOTH_STONE);
/* 1771 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.STONE_SWORD)
/* 1772 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1773 */       .input(Character.valueOf('X'), ItemTags.STONE_TOOL_MATERIALS)
/* 1774 */       .pattern("X")
/* 1775 */       .pattern("X")
/* 1776 */       .pattern("#")
/* 1777 */       .criterion("has_cobblestone", conditionsFromTag(ItemTags.STONE_TOOL_MATERIALS))
/* 1778 */       .offerTo(this.exporter);
/* 1779 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WHITE_WOOL)
/* 1780 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STRING)
/* 1781 */       .pattern("##")
/* 1782 */       .pattern("##")
/* 1783 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/* 1784 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Blocks.WHITE_WOOL, (ItemConvertible)Items.STRING));
/* 1785 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.SUGAR, (ItemConvertible)Blocks.SUGAR_CANE, "sugar");
/* 1786 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.SUGAR, 3)
/* 1787 */       .input((ItemConvertible)Items.HONEY_BOTTLE)
/* 1788 */       .group("sugar")
/* 1789 */       .criterion("has_honey_bottle", conditionsFromItem((ItemConvertible)Items.HONEY_BOTTLE))
/* 1790 */       .offerTo(this.exporter, convertBetween((ItemConvertible)Items.SUGAR, (ItemConvertible)Items.HONEY_BOTTLE));
/* 1791 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.TARGET)
/* 1792 */       .input(Character.valueOf('H'), (ItemConvertible)Items.HAY_BLOCK)
/* 1793 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/* 1794 */       .pattern(" R ")
/* 1795 */       .pattern("RHR")
/* 1796 */       .pattern(" R ")
/* 1797 */       .criterion("has_redstone", conditionsFromItem((ItemConvertible)Items.REDSTONE))
/* 1798 */       .criterion("has_hay_block", conditionsFromItem((ItemConvertible)Blocks.HAY_BLOCK))
/* 1799 */       .offerTo(this.exporter);
/* 1800 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.TNT)
/* 1801 */       .input(Character.valueOf('#'), Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Blocks.SAND, (ItemConvertible)Blocks.RED_SAND
/* 1802 */           })).input(Character.valueOf('X'), (ItemConvertible)Items.GUNPOWDER)
/* 1803 */       .pattern("X#X")
/* 1804 */       .pattern("#X#")
/* 1805 */       .pattern("X#X")
/* 1806 */       .criterion("has_gunpowder", conditionsFromItem((ItemConvertible)Items.GUNPOWDER))
/* 1807 */       .offerTo(this.exporter);
/* 1808 */     createShapeless(RecipeCategory.TRANSPORTATION, (ItemConvertible)Items.TNT_MINECART)
/* 1809 */       .input((ItemConvertible)Blocks.TNT)
/* 1810 */       .input((ItemConvertible)Items.MINECART)
/* 1811 */       .criterion("has_minecart", conditionsFromItem((ItemConvertible)Items.MINECART))
/* 1812 */       .offerTo(this.exporter);
/* 1813 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.TORCH, 4)
/* 1814 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1815 */       .input(Character.valueOf('X'), Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.COAL, (ItemConvertible)Items.CHARCOAL
/* 1816 */           })).pattern("X")
/* 1817 */       .pattern("#")
/* 1818 */       .criterion("has_stone_pickaxe", conditionsFromItem((ItemConvertible)Items.STONE_PICKAXE))
/* 1819 */       .offerTo(this.exporter);
/* 1820 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SOUL_TORCH, 4)
/* 1821 */       .input(Character.valueOf('X'), Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.COAL, (ItemConvertible)Items.CHARCOAL
/* 1822 */           })).input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1823 */       .input(Character.valueOf('S'), ItemTags.SOUL_FIRE_BASE_BLOCKS)
/* 1824 */       .pattern("X")
/* 1825 */       .pattern("#")
/* 1826 */       .pattern("S")
/* 1827 */       .criterion("has_soul_sand", conditionsFromTag(ItemTags.SOUL_FIRE_BASE_BLOCKS))
/* 1828 */       .offerTo(this.exporter);
/* 1829 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.LANTERN)
/* 1830 */       .input(Character.valueOf('#'), (ItemConvertible)Items.TORCH)
/* 1831 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_NUGGET)
/* 1832 */       .pattern("XXX")
/* 1833 */       .pattern("X#X")
/* 1834 */       .pattern("XXX")
/* 1835 */       .criterion("has_iron_nugget", conditionsFromItem((ItemConvertible)Items.IRON_NUGGET))
/* 1836 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 1837 */       .offerTo(this.exporter);
/* 1838 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SOUL_LANTERN)
/* 1839 */       .input(Character.valueOf('#'), (ItemConvertible)Items.SOUL_TORCH)
/* 1840 */       .input(Character.valueOf('X'), (ItemConvertible)Items.IRON_NUGGET)
/* 1841 */       .pattern("XXX")
/* 1842 */       .pattern("X#X")
/* 1843 */       .pattern("XXX")
/* 1844 */       .criterion("has_soul_torch", conditionsFromItem((ItemConvertible)Items.SOUL_TORCH))
/* 1845 */       .offerTo(this.exporter);
/* 1846 */     createShapeless(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.TRAPPED_CHEST)
/* 1847 */       .input((ItemConvertible)Blocks.CHEST)
/* 1848 */       .input((ItemConvertible)Blocks.TRIPWIRE_HOOK)
/* 1849 */       .criterion("has_tripwire_hook", conditionsFromItem((ItemConvertible)Blocks.TRIPWIRE_HOOK))
/* 1850 */       .offerTo(this.exporter);
/* 1851 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.TRIPWIRE_HOOK, 2)
/* 1852 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 1853 */       .input(Character.valueOf('S'), (ItemConvertible)Items.STICK)
/* 1854 */       .input(Character.valueOf('I'), (ItemConvertible)Items.IRON_INGOT)
/* 1855 */       .pattern("I")
/* 1856 */       .pattern("S")
/* 1857 */       .pattern("#")
/* 1858 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/* 1859 */       .offerTo(this.exporter);
/* 1860 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.TURTLE_HELMET)
/* 1861 */       .input(Character.valueOf('X'), (ItemConvertible)Items.TURTLE_SCUTE)
/* 1862 */       .pattern("XXX")
/* 1863 */       .pattern("X X")
/* 1864 */       .criterion("has_turtle_scute", conditionsFromItem((ItemConvertible)Items.TURTLE_SCUTE))
/* 1865 */       .offerTo(this.exporter);
/* 1866 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.WOLF_ARMOR)
/* 1867 */       .input(Character.valueOf('X'), (ItemConvertible)Items.ARMADILLO_SCUTE)
/* 1868 */       .pattern("X  ")
/* 1869 */       .pattern("XXX")
/* 1870 */       .pattern("X X")
/* 1871 */       .criterion("has_armadillo_scute", conditionsFromItem((ItemConvertible)Items.ARMADILLO_SCUTE))
/* 1872 */       .offerTo(this.exporter);
/* 1873 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.WHEAT, 9)
/* 1874 */       .input((ItemConvertible)Blocks.HAY_BLOCK)
/* 1875 */       .criterion("has_hay_block", conditionsFromItem((ItemConvertible)Blocks.HAY_BLOCK))
/* 1876 */       .offerTo(this.exporter);
/* 1877 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.WHITE_DYE)
/* 1878 */       .input((ItemConvertible)Items.BONE_MEAL)
/* 1879 */       .group("white_dye")
/* 1880 */       .criterion("has_bone_meal", conditionsFromItem((ItemConvertible)Items.BONE_MEAL))
/* 1881 */       .offerTo(this.exporter);
/* 1882 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.WHITE_DYE, (ItemConvertible)Blocks.LILY_OF_THE_VALLEY, "white_dye");
/* 1883 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.WOODEN_AXE)
/* 1884 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1885 */       .input(Character.valueOf('X'), ItemTags.WOODEN_TOOL_MATERIALS)
/* 1886 */       .pattern("XX")
/* 1887 */       .pattern("X#")
/* 1888 */       .pattern(" #")
/* 1889 */       .criterion("has_stick", conditionsFromItem((ItemConvertible)Items.STICK))
/* 1890 */       .offerTo(this.exporter);
/* 1891 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.WOODEN_HOE)
/* 1892 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1893 */       .input(Character.valueOf('X'), ItemTags.WOODEN_TOOL_MATERIALS)
/* 1894 */       .pattern("XX")
/* 1895 */       .pattern(" #")
/* 1896 */       .pattern(" #")
/* 1897 */       .criterion("has_stick", conditionsFromItem((ItemConvertible)Items.STICK))
/* 1898 */       .offerTo(this.exporter);
/* 1899 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.WOODEN_PICKAXE)
/* 1900 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1901 */       .input(Character.valueOf('X'), ItemTags.WOODEN_TOOL_MATERIALS)
/* 1902 */       .pattern("XXX")
/* 1903 */       .pattern(" # ")
/* 1904 */       .pattern(" # ")
/* 1905 */       .criterion("has_stick", conditionsFromItem((ItemConvertible)Items.STICK))
/* 1906 */       .offerTo(this.exporter);
/* 1907 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.WOODEN_SHOVEL)
/* 1908 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1909 */       .input(Character.valueOf('X'), ItemTags.WOODEN_TOOL_MATERIALS)
/* 1910 */       .pattern("X")
/* 1911 */       .pattern("#")
/* 1912 */       .pattern("#")
/* 1913 */       .criterion("has_stick", conditionsFromItem((ItemConvertible)Items.STICK))
/* 1914 */       .offerTo(this.exporter);
/* 1915 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.WOODEN_SWORD)
/* 1916 */       .input(Character.valueOf('#'), (ItemConvertible)Items.STICK)
/* 1917 */       .input(Character.valueOf('X'), ItemTags.WOODEN_TOOL_MATERIALS)
/* 1918 */       .pattern("X")
/* 1919 */       .pattern("X")
/* 1920 */       .pattern("#")
/* 1921 */       .criterion("has_stick", conditionsFromItem((ItemConvertible)Items.STICK))
/* 1922 */       .offerTo(this.exporter);
/* 1923 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.WRITABLE_BOOK)
/* 1924 */       .input((ItemConvertible)Items.BOOK)
/* 1925 */       .input((ItemConvertible)Items.INK_SAC)
/* 1926 */       .input((ItemConvertible)Items.FEATHER)
/* 1927 */       .criterion("has_book", conditionsFromItem((ItemConvertible)Items.BOOK))
/* 1928 */       .offerTo(this.exporter);
/* 1929 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.YELLOW_DYE, (ItemConvertible)Blocks.DANDELION, "yellow_dye");
/* 1930 */     offerShapelessRecipe((ItemConvertible)Items.YELLOW_DYE, (ItemConvertible)Blocks.SUNFLOWER, "yellow_dye", 2);
/* 1931 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.YELLOW_DYE, (ItemConvertible)Blocks.WILDFLOWERS, "yellow_dye");
/* 1932 */     offerReversibleCompactingRecipes(RecipeCategory.FOOD, (ItemConvertible)Items.DRIED_KELP, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.DRIED_KELP_BLOCK);
/* 1933 */     createShaped(RecipeCategory.MISC, (ItemConvertible)Blocks.CONDUIT)
/* 1934 */       .input(Character.valueOf('#'), (ItemConvertible)Items.NAUTILUS_SHELL)
/* 1935 */       .input(Character.valueOf('X'), (ItemConvertible)Items.HEART_OF_THE_SEA)
/* 1936 */       .pattern("###")
/* 1937 */       .pattern("#X#")
/* 1938 */       .pattern("###")
/* 1939 */       .criterion("has_nautilus_core", conditionsFromItem((ItemConvertible)Items.HEART_OF_THE_SEA))
/* 1940 */       .criterion("has_nautilus_shell", conditionsFromItem((ItemConvertible)Items.NAUTILUS_SHELL))
/* 1941 */       .offerTo(this.exporter);
/* 1942 */     offerWallRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.RED_SANDSTONE_WALL, (ItemConvertible)Blocks.RED_SANDSTONE);
/* 1943 */     offerWallRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.STONE_BRICK_WALL, (ItemConvertible)Blocks.STONE_BRICKS);
/* 1944 */     offerWallRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SANDSTONE_WALL, (ItemConvertible)Blocks.SANDSTONE);
/* 1945 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.FIELD_MASONED_BANNER_PATTERN)
/* 1946 */       .input((ItemConvertible)Items.PAPER)
/* 1947 */       .input((ItemConvertible)Blocks.BRICKS)
/* 1948 */       .criterion("has_bricks", conditionsFromItem((ItemConvertible)Blocks.BRICKS))
/* 1949 */       .offerTo(this.exporter);
/* 1950 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.BORDURE_INDENTED_BANNER_PATTERN)
/* 1951 */       .input((ItemConvertible)Items.PAPER)
/* 1952 */       .input((ItemConvertible)Blocks.VINE)
/* 1953 */       .criterion("has_vines", conditionsFromItem((ItemConvertible)Blocks.VINE))
/* 1954 */       .offerTo(this.exporter);
/* 1955 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.CREEPER_BANNER_PATTERN)
/* 1956 */       .input((ItemConvertible)Items.PAPER)
/* 1957 */       .input((ItemConvertible)Items.CREEPER_HEAD)
/* 1958 */       .criterion("has_creeper_head", conditionsFromItem((ItemConvertible)Items.CREEPER_HEAD))
/* 1959 */       .offerTo(this.exporter);
/* 1960 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.SKULL_BANNER_PATTERN)
/* 1961 */       .input((ItemConvertible)Items.PAPER)
/* 1962 */       .input((ItemConvertible)Items.WITHER_SKELETON_SKULL)
/* 1963 */       .criterion("has_wither_skeleton_skull", conditionsFromItem((ItemConvertible)Items.WITHER_SKELETON_SKULL))
/* 1964 */       .offerTo(this.exporter);
/* 1965 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.FLOWER_BANNER_PATTERN)
/* 1966 */       .input((ItemConvertible)Items.PAPER)
/* 1967 */       .input((ItemConvertible)Blocks.OXEYE_DAISY)
/* 1968 */       .criterion("has_oxeye_daisy", conditionsFromItem((ItemConvertible)Blocks.OXEYE_DAISY))
/* 1969 */       .offerTo(this.exporter);
/* 1970 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.MOJANG_BANNER_PATTERN)
/* 1971 */       .input((ItemConvertible)Items.PAPER)
/* 1972 */       .input((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE)
/* 1973 */       .criterion("has_enchanted_golden_apple", conditionsFromItem((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE))
/* 1974 */       .offerTo(this.exporter);
/* 1975 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SCAFFOLDING, 6)
/* 1976 */       .input(Character.valueOf('~'), (ItemConvertible)Items.STRING)
/* 1977 */       .input(Character.valueOf('I'), (ItemConvertible)Blocks.BAMBOO)
/* 1978 */       .pattern("I~I")
/* 1979 */       .pattern("I I")
/* 1980 */       .pattern("I I")
/* 1981 */       .criterion("has_bamboo", conditionsFromItem((ItemConvertible)Blocks.BAMBOO))
/* 1982 */       .offerTo(this.exporter);
/* 1983 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.GRINDSTONE)
/* 1984 */       .input(Character.valueOf('I'), (ItemConvertible)Items.STICK)
/* 1985 */       .input(Character.valueOf('-'), (ItemConvertible)Blocks.STONE_SLAB)
/* 1986 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 1987 */       .pattern("I-I")
/* 1988 */       .pattern("# #")
/* 1989 */       .criterion("has_stone_slab", conditionsFromItem((ItemConvertible)Blocks.STONE_SLAB))
/* 1990 */       .offerTo(this.exporter);
/* 1991 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BLAST_FURNACE)
/* 1992 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.SMOOTH_STONE)
/* 1993 */       .input(Character.valueOf('X'), (ItemConvertible)Blocks.FURNACE)
/* 1994 */       .input(Character.valueOf('I'), (ItemConvertible)Items.IRON_INGOT)
/* 1995 */       .pattern("III")
/* 1996 */       .pattern("IXI")
/* 1997 */       .pattern("###")
/* 1998 */       .criterion("has_smooth_stone", conditionsFromItem((ItemConvertible)Blocks.SMOOTH_STONE))
/* 1999 */       .offerTo(this.exporter);
/* 2000 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SMOKER)
/* 2001 */       .input(Character.valueOf('#'), ItemTags.LOGS)
/* 2002 */       .input(Character.valueOf('X'), (ItemConvertible)Blocks.FURNACE)
/* 2003 */       .pattern(" # ")
/* 2004 */       .pattern("#X#")
/* 2005 */       .pattern(" # ")
/* 2006 */       .criterion("has_furnace", conditionsFromItem((ItemConvertible)Blocks.FURNACE))
/* 2007 */       .offerTo(this.exporter);
/* 2008 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.CARTOGRAPHY_TABLE)
/* 2009 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 2010 */       .input(Character.valueOf('@'), (ItemConvertible)Items.PAPER)
/* 2011 */       .pattern("@@")
/* 2012 */       .pattern("##")
/* 2013 */       .pattern("##")
/* 2014 */       .criterion("has_paper", conditionsFromItem((ItemConvertible)Items.PAPER))
/* 2015 */       .offerTo(this.exporter);
/* 2016 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SMITHING_TABLE)
/* 2017 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 2018 */       .input(Character.valueOf('@'), (ItemConvertible)Items.IRON_INGOT)
/* 2019 */       .pattern("@@")
/* 2020 */       .pattern("##")
/* 2021 */       .pattern("##")
/* 2022 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 2023 */       .offerTo(this.exporter);
/* 2024 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.FLETCHING_TABLE)
/* 2025 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 2026 */       .input(Character.valueOf('@'), (ItemConvertible)Items.FLINT)
/* 2027 */       .pattern("@@")
/* 2028 */       .pattern("##")
/* 2029 */       .pattern("##")
/* 2030 */       .criterion("has_flint", conditionsFromItem((ItemConvertible)Items.FLINT))
/* 2031 */       .offerTo(this.exporter);
/* 2032 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.STONECUTTER)
/* 2033 */       .input(Character.valueOf('I'), (ItemConvertible)Items.IRON_INGOT)
/* 2034 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.STONE)
/* 2035 */       .pattern(" I ")
/* 2036 */       .pattern("###")
/* 2037 */       .criterion("has_stone", conditionsFromItem((ItemConvertible)Blocks.STONE))
/* 2038 */       .offerTo(this.exporter);
/* 2039 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.LODESTONE)
/* 2040 */       .input(Character.valueOf('S'), (ItemConvertible)Items.CHISELED_STONE_BRICKS)
/* 2041 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/* 2042 */       .pattern("SSS")
/* 2043 */       .pattern("S#S")
/* 2044 */       .pattern("SSS")
/* 2045 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 2046 */       .criterion("has_lodestone", conditionsFromItem((ItemConvertible)Items.LODESTONE))
/* 2047 */       .offerTo(this.exporter);
/* 2048 */     offerReversibleCompactingRecipesWithReverseRecipeGroup(RecipeCategory.MISC, (ItemConvertible)Items.NETHERITE_INGOT, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.NETHERITE_BLOCK, "netherite_ingot_from_netherite_block", "netherite_ingot");
/*      */ 
/*      */     
/* 2051 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.NETHERITE_INGOT)
/* 2052 */       .input((ItemConvertible)Items.NETHERITE_SCRAP, 4)
/* 2053 */       .input((ItemConvertible)Items.GOLD_INGOT, 4)
/* 2054 */       .group("netherite_ingot")
/* 2055 */       .criterion("has_netherite_scrap", conditionsFromItem((ItemConvertible)Items.NETHERITE_SCRAP))
/* 2056 */       .offerTo(this.exporter);
/* 2057 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.RESPAWN_ANCHOR)
/* 2058 */       .input(Character.valueOf('O'), (ItemConvertible)Blocks.CRYING_OBSIDIAN)
/* 2059 */       .input(Character.valueOf('G'), (ItemConvertible)Blocks.GLOWSTONE)
/* 2060 */       .pattern("OOO")
/* 2061 */       .pattern("GGG")
/* 2062 */       .pattern("OOO")
/* 2063 */       .criterion("has_obsidian", conditionsFromItem((ItemConvertible)Blocks.CRYING_OBSIDIAN))
/* 2064 */       .offerTo(this.exporter);
/* 2065 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.CHAIN)
/* 2066 */       .input(Character.valueOf('I'), (ItemConvertible)Items.IRON_INGOT)
/* 2067 */       .input(Character.valueOf('N'), (ItemConvertible)Items.IRON_NUGGET)
/* 2068 */       .pattern("N")
/* 2069 */       .pattern("I")
/* 2070 */       .pattern("N")
/* 2071 */       .criterion("has_iron_nugget", conditionsFromItem((ItemConvertible)Items.IRON_NUGGET))
/* 2072 */       .criterion("has_iron_ingot", conditionsFromItem((ItemConvertible)Items.IRON_INGOT))
/* 2073 */       .offerTo(this.exporter);
/* 2074 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TINTED_GLASS, 2)
/* 2075 */       .input(Character.valueOf('G'), (ItemConvertible)Blocks.GLASS)
/* 2076 */       .input(Character.valueOf('S'), (ItemConvertible)Items.AMETHYST_SHARD)
/* 2077 */       .pattern(" S ")
/* 2078 */       .pattern("SGS")
/* 2079 */       .pattern(" S ")
/* 2080 */       .criterion("has_amethyst_shard", conditionsFromItem((ItemConvertible)Items.AMETHYST_SHARD))
/* 2081 */       .offerTo(this.exporter);
/* 2082 */     offer2x2CompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.AMETHYST_BLOCK, (ItemConvertible)Items.AMETHYST_SHARD);
/* 2083 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.RECOVERY_COMPASS)
/* 2084 */       .input(Character.valueOf('C'), (ItemConvertible)Items.COMPASS)
/* 2085 */       .input(Character.valueOf('S'), (ItemConvertible)Items.ECHO_SHARD)
/* 2086 */       .pattern("SSS")
/* 2087 */       .pattern("SCS")
/* 2088 */       .pattern("SSS")
/* 2089 */       .criterion("has_echo_shard", conditionsFromItem((ItemConvertible)Items.ECHO_SHARD))
/* 2090 */       .offerTo(this.exporter);
/* 2091 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Items.CALIBRATED_SCULK_SENSOR)
/* 2092 */       .input(Character.valueOf('#'), (ItemConvertible)Items.AMETHYST_SHARD)
/* 2093 */       .input(Character.valueOf('X'), (ItemConvertible)Items.SCULK_SENSOR)
/* 2094 */       .pattern(" # ")
/* 2095 */       .pattern("#X#")
/* 2096 */       .criterion("has_amethyst_shard", conditionsFromItem((ItemConvertible)Items.AMETHYST_SHARD))
/* 2097 */       .offerTo(this.exporter);
/* 2098 */     offerCompactingRecipe(RecipeCategory.MISC, (ItemConvertible)Items.MUSIC_DISC_5, (ItemConvertible)Items.DISC_FRAGMENT_5);
/* 2099 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.ArmorDyeRecipe::new).offerTo(this.exporter, "armor_dye");
/* 2100 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.BannerDuplicateRecipe::new).offerTo(this.exporter, "banner_duplicate");
/* 2101 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.BookCloningRecipe::new).offerTo(this.exporter, "book_cloning");
/* 2102 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.FireworkRocketRecipe::new).offerTo(this.exporter, "firework_rocket");
/* 2103 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.FireworkStarRecipe::new).offerTo(this.exporter, "firework_star");
/* 2104 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.FireworkStarFadeRecipe::new).offerTo(this.exporter, "firework_star_fade");
/* 2105 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.MapCloningRecipe::new).offerTo(this.exporter, "map_cloning");
/* 2106 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.MapExtendingRecipe::new).offerTo(this.exporter, "map_extending");
/* 2107 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.RepairItemRecipe::new).offerTo(this.exporter, "repair_item");
/* 2108 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.ShieldDecorationRecipe::new).offerTo(this.exporter, "shield_decoration");
/* 2109 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.TippedArrowRecipe::new).offerTo(this.exporter, "tipped_arrow");
/* 2110 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.POTATO), RecipeCategory.FOOD, (ItemConvertible)Items.BAKED_POTATO, 0.35F, 200)
/* 2111 */       .criterion("has_potato", conditionsFromItem((ItemConvertible)Items.POTATO))
/* 2112 */       .offerTo(this.exporter);
/* 2113 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.CLAY_BALL), RecipeCategory.MISC, (ItemConvertible)Items.BRICK, 0.3F, 200)
/* 2114 */       .criterion("has_clay_ball", conditionsFromItem((ItemConvertible)Items.CLAY_BALL))
/* 2115 */       .offerTo(this.exporter);
/* 2116 */     CookingRecipeJsonBuilder.createSmelting(ingredientFromTag(ItemTags.LOGS_THAT_BURN), RecipeCategory.MISC, (ItemConvertible)Items.CHARCOAL, 0.15F, 200)
/* 2117 */       .criterion("has_log", conditionsFromTag(ItemTags.LOGS_THAT_BURN))
/* 2118 */       .offerTo(this.exporter);
/* 2119 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.CHORUS_FRUIT), RecipeCategory.MISC, (ItemConvertible)Items.POPPED_CHORUS_FRUIT, 0.1F, 200)
/* 2120 */       .criterion("has_chorus_fruit", conditionsFromItem((ItemConvertible)Items.CHORUS_FRUIT))
/* 2121 */       .offerTo(this.exporter);
/* 2122 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.BEEF), RecipeCategory.FOOD, (ItemConvertible)Items.COOKED_BEEF, 0.35F, 200)
/* 2123 */       .criterion("has_beef", conditionsFromItem((ItemConvertible)Items.BEEF))
/* 2124 */       .offerTo(this.exporter);
/* 2125 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.CHICKEN), RecipeCategory.FOOD, (ItemConvertible)Items.COOKED_CHICKEN, 0.35F, 200)
/* 2126 */       .criterion("has_chicken", conditionsFromItem((ItemConvertible)Items.CHICKEN))
/* 2127 */       .offerTo(this.exporter);
/* 2128 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.COD), RecipeCategory.FOOD, (ItemConvertible)Items.COOKED_COD, 0.35F, 200)
/* 2129 */       .criterion("has_cod", conditionsFromItem((ItemConvertible)Items.COD))
/* 2130 */       .offerTo(this.exporter);
/* 2131 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.KELP), RecipeCategory.FOOD, (ItemConvertible)Items.DRIED_KELP, 0.1F, 200)
/* 2132 */       .criterion("has_kelp", conditionsFromItem((ItemConvertible)Blocks.KELP))
/* 2133 */       .offerTo(this.exporter, getSmeltingItemPath((ItemConvertible)Items.DRIED_KELP));
/* 2134 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.SALMON), RecipeCategory.FOOD, (ItemConvertible)Items.COOKED_SALMON, 0.35F, 200)
/* 2135 */       .criterion("has_salmon", conditionsFromItem((ItemConvertible)Items.SALMON))
/* 2136 */       .offerTo(this.exporter);
/* 2137 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.MUTTON), RecipeCategory.FOOD, (ItemConvertible)Items.COOKED_MUTTON, 0.35F, 200)
/* 2138 */       .criterion("has_mutton", conditionsFromItem((ItemConvertible)Items.MUTTON))
/* 2139 */       .offerTo(this.exporter);
/* 2140 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.PORKCHOP), RecipeCategory.FOOD, (ItemConvertible)Items.COOKED_PORKCHOP, 0.35F, 200)
/* 2141 */       .criterion("has_porkchop", conditionsFromItem((ItemConvertible)Items.PORKCHOP))
/* 2142 */       .offerTo(this.exporter);
/* 2143 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.RABBIT), RecipeCategory.FOOD, (ItemConvertible)Items.COOKED_RABBIT, 0.35F, 200)
/* 2144 */       .criterion("has_rabbit", conditionsFromItem((ItemConvertible)Items.RABBIT))
/* 2145 */       .offerTo(this.exporter);
/* 2146 */     offerSmelting((List<ItemConvertible>)COAL_ORES, RecipeCategory.MISC, (ItemConvertible)Items.COAL, 0.1F, 200, "coal");
/* 2147 */     offerSmelting((List<ItemConvertible>)IRON_ORES, RecipeCategory.MISC, (ItemConvertible)Items.IRON_INGOT, 0.7F, 200, "iron_ingot");
/* 2148 */     offerSmelting((List<ItemConvertible>)COPPER_ORES, RecipeCategory.MISC, (ItemConvertible)Items.COPPER_INGOT, 0.7F, 200, "copper_ingot");
/* 2149 */     offerSmelting((List<ItemConvertible>)GOLD_ORES, RecipeCategory.MISC, (ItemConvertible)Items.GOLD_INGOT, 1.0F, 200, "gold_ingot");
/* 2150 */     offerSmelting((List<ItemConvertible>)DIAMOND_ORES, RecipeCategory.MISC, (ItemConvertible)Items.DIAMOND, 1.0F, 200, "diamond");
/* 2151 */     offerSmelting((List<ItemConvertible>)LAPIS_ORES, RecipeCategory.MISC, (ItemConvertible)Items.LAPIS_LAZULI, 0.2F, 200, "lapis_lazuli");
/* 2152 */     offerSmelting((List<ItemConvertible>)REDSTONE_ORES, RecipeCategory.REDSTONE, (ItemConvertible)Items.REDSTONE, 0.7F, 200, "redstone");
/* 2153 */     offerSmelting((List<ItemConvertible>)EMERALD_ORES, RecipeCategory.MISC, (ItemConvertible)Items.EMERALD, 1.0F, 200, "emerald");
/* 2154 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.RAW_IRON, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.RAW_IRON_BLOCK);
/* 2155 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.RAW_COPPER, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.RAW_COPPER_BLOCK);
/* 2156 */     offerReversibleCompactingRecipes(RecipeCategory.MISC, (ItemConvertible)Items.RAW_GOLD, RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Items.RAW_GOLD_BLOCK);
/* 2157 */     CookingRecipeJsonBuilder.createSmelting(ingredientFromTag(ItemTags.SMELTS_TO_GLASS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.GLASS.asItem(), 0.1F, 200)
/* 2158 */       .criterion("has_smelts_to_glass", conditionsFromTag(ItemTags.SMELTS_TO_GLASS))
/* 2159 */       .offerTo(this.exporter);
/* 2160 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.SEA_PICKLE), RecipeCategory.MISC, (ItemConvertible)Items.LIME_DYE, 0.1F, 200)
/* 2161 */       .criterion("has_sea_pickle", conditionsFromItem((ItemConvertible)Blocks.SEA_PICKLE))
/* 2162 */       .offerTo(this.exporter, getSmeltingItemPath((ItemConvertible)Items.LIME_DYE));
/* 2163 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.CACTUS.asItem()), RecipeCategory.MISC, (ItemConvertible)Items.GREEN_DYE, 1.0F, 200)
/* 2164 */       .criterion("has_cactus", conditionsFromItem((ItemConvertible)Blocks.CACTUS))
/* 2165 */       .offerTo(this.exporter);
/*      */ 
/*      */     
/* 2168 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.GOLDEN_PICKAXE, (ItemConvertible)Items.GOLDEN_SHOVEL, (ItemConvertible)Items.GOLDEN_AXE, (ItemConvertible)Items.GOLDEN_HOE, (ItemConvertible)Items.GOLDEN_SWORD, (ItemConvertible)Items.GOLDEN_HELMET, (ItemConvertible)Items.GOLDEN_CHESTPLATE, (ItemConvertible)Items.GOLDEN_LEGGINGS, (ItemConvertible)Items.GOLDEN_BOOTS, (ItemConvertible)Items.GOLDEN_HORSE_ARMOR }, ), RecipeCategory.MISC, (ItemConvertible)Items.GOLD_NUGGET, 0.1F, 200)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2184 */       .criterion("has_golden_pickaxe", conditionsFromItem((ItemConvertible)Items.GOLDEN_PICKAXE))
/* 2185 */       .criterion("has_golden_shovel", conditionsFromItem((ItemConvertible)Items.GOLDEN_SHOVEL))
/* 2186 */       .criterion("has_golden_axe", conditionsFromItem((ItemConvertible)Items.GOLDEN_AXE))
/* 2187 */       .criterion("has_golden_hoe", conditionsFromItem((ItemConvertible)Items.GOLDEN_HOE))
/* 2188 */       .criterion("has_golden_sword", conditionsFromItem((ItemConvertible)Items.GOLDEN_SWORD))
/* 2189 */       .criterion("has_golden_helmet", conditionsFromItem((ItemConvertible)Items.GOLDEN_HELMET))
/* 2190 */       .criterion("has_golden_chestplate", conditionsFromItem((ItemConvertible)Items.GOLDEN_CHESTPLATE))
/* 2191 */       .criterion("has_golden_leggings", conditionsFromItem((ItemConvertible)Items.GOLDEN_LEGGINGS))
/* 2192 */       .criterion("has_golden_boots", conditionsFromItem((ItemConvertible)Items.GOLDEN_BOOTS))
/* 2193 */       .criterion("has_golden_horse_armor", conditionsFromItem((ItemConvertible)Items.GOLDEN_HORSE_ARMOR))
/* 2194 */       .offerTo(this.exporter, getSmeltingItemPath((ItemConvertible)Items.GOLD_NUGGET));
/*      */ 
/*      */     
/* 2197 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.IRON_PICKAXE, (ItemConvertible)Items.IRON_SHOVEL, (ItemConvertible)Items.IRON_AXE, (ItemConvertible)Items.IRON_HOE, (ItemConvertible)Items.IRON_SWORD, (ItemConvertible)Items.IRON_HELMET, (ItemConvertible)Items.IRON_CHESTPLATE, (ItemConvertible)Items.IRON_LEGGINGS, (ItemConvertible)Items.IRON_BOOTS, (ItemConvertible)Items.IRON_HORSE_ARMOR, (ItemConvertible)Items.CHAINMAIL_HELMET, (ItemConvertible)Items.CHAINMAIL_CHESTPLATE, (ItemConvertible)Items.CHAINMAIL_LEGGINGS, (ItemConvertible)Items.CHAINMAIL_BOOTS }, ), RecipeCategory.MISC, (ItemConvertible)Items.IRON_NUGGET, 0.1F, 200)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2217 */       .criterion("has_iron_pickaxe", conditionsFromItem((ItemConvertible)Items.IRON_PICKAXE))
/* 2218 */       .criterion("has_iron_shovel", conditionsFromItem((ItemConvertible)Items.IRON_SHOVEL))
/* 2219 */       .criterion("has_iron_axe", conditionsFromItem((ItemConvertible)Items.IRON_AXE))
/* 2220 */       .criterion("has_iron_hoe", conditionsFromItem((ItemConvertible)Items.IRON_HOE))
/* 2221 */       .criterion("has_iron_sword", conditionsFromItem((ItemConvertible)Items.IRON_SWORD))
/* 2222 */       .criterion("has_iron_helmet", conditionsFromItem((ItemConvertible)Items.IRON_HELMET))
/* 2223 */       .criterion("has_iron_chestplate", conditionsFromItem((ItemConvertible)Items.IRON_CHESTPLATE))
/* 2224 */       .criterion("has_iron_leggings", conditionsFromItem((ItemConvertible)Items.IRON_LEGGINGS))
/* 2225 */       .criterion("has_iron_boots", conditionsFromItem((ItemConvertible)Items.IRON_BOOTS))
/* 2226 */       .criterion("has_iron_horse_armor", conditionsFromItem((ItemConvertible)Items.IRON_HORSE_ARMOR))
/* 2227 */       .criterion("has_chainmail_helmet", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_HELMET))
/* 2228 */       .criterion("has_chainmail_chestplate", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_CHESTPLATE))
/* 2229 */       .criterion("has_chainmail_leggings", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_LEGGINGS))
/* 2230 */       .criterion("has_chainmail_boots", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_BOOTS))
/* 2231 */       .offerTo(this.exporter, getSmeltingItemPath((ItemConvertible)Items.IRON_NUGGET));
/* 2232 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.CLAY), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TERRACOTTA.asItem(), 0.35F, 200)
/* 2233 */       .criterion("has_clay_block", conditionsFromItem((ItemConvertible)Blocks.CLAY))
/* 2234 */       .offerTo(this.exporter);
/* 2235 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.NETHERRACK), RecipeCategory.MISC, (ItemConvertible)Items.NETHER_BRICK, 0.1F, 200)
/* 2236 */       .criterion("has_netherrack", conditionsFromItem((ItemConvertible)Blocks.NETHERRACK))
/* 2237 */       .offerTo(this.exporter);
/* 2238 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Items.RESIN_CLUMP), RecipeCategory.MISC, (ItemConvertible)Items.RESIN_BRICK, 0.1F, 200)
/* 2239 */       .criterion("has_resin_clump", conditionsFromItem((ItemConvertible)Blocks.RESIN_CLUMP))
/* 2240 */       .offerTo(this.exporter);
/* 2241 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.NETHER_QUARTZ_ORE), RecipeCategory.MISC, (ItemConvertible)Items.QUARTZ, 0.2F, 200)
/* 2242 */       .criterion("has_nether_quartz_ore", conditionsFromItem((ItemConvertible)Blocks.NETHER_QUARTZ_ORE))
/* 2243 */       .offerTo(this.exporter);
/* 2244 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.WET_SPONGE), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SPONGE.asItem(), 0.15F, 200)
/* 2245 */       .criterion("has_wet_sponge", conditionsFromItem((ItemConvertible)Blocks.WET_SPONGE))
/* 2246 */       .offerTo(this.exporter);
/* 2247 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.COBBLESTONE), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE.asItem(), 0.1F, 200)
/* 2248 */       .criterion("has_cobblestone", conditionsFromItem((ItemConvertible)Blocks.COBBLESTONE))
/* 2249 */       .offerTo(this.exporter);
/* 2250 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.STONE), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_STONE.asItem(), 0.1F, 200)
/* 2251 */       .criterion("has_stone", conditionsFromItem((ItemConvertible)Blocks.STONE))
/* 2252 */       .offerTo(this.exporter);
/* 2253 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.SANDSTONE), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_SANDSTONE.asItem(), 0.1F, 200)
/* 2254 */       .criterion("has_sandstone", conditionsFromItem((ItemConvertible)Blocks.SANDSTONE))
/* 2255 */       .offerTo(this.exporter);
/*      */     
/* 2257 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.RED_SANDSTONE), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_RED_SANDSTONE.asItem(), 0.1F, 200)
/*      */       
/* 2259 */       .criterion("has_red_sandstone", conditionsFromItem((ItemConvertible)Blocks.RED_SANDSTONE))
/* 2260 */       .offerTo(this.exporter);
/* 2261 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.QUARTZ_BLOCK), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_QUARTZ.asItem(), 0.1F, 200)
/* 2262 */       .criterion("has_quartz_block", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_BLOCK))
/* 2263 */       .offerTo(this.exporter);
/*      */     
/* 2265 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.STONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CRACKED_STONE_BRICKS.asItem(), 0.1F, 200)
/*      */       
/* 2267 */       .criterion("has_stone_bricks", conditionsFromItem((ItemConvertible)Blocks.STONE_BRICKS))
/* 2268 */       .offerTo(this.exporter);
/*      */     
/* 2270 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.BLACK_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BLACK_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2272 */       .criterion("has_black_terracotta", conditionsFromItem((ItemConvertible)Blocks.BLACK_TERRACOTTA))
/* 2273 */       .offerTo(this.exporter);
/*      */     
/* 2275 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.BLUE_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BLUE_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2277 */       .criterion("has_blue_terracotta", conditionsFromItem((ItemConvertible)Blocks.BLUE_TERRACOTTA))
/* 2278 */       .offerTo(this.exporter);
/*      */     
/* 2280 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.BROWN_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BROWN_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2282 */       .criterion("has_brown_terracotta", conditionsFromItem((ItemConvertible)Blocks.BROWN_TERRACOTTA))
/* 2283 */       .offerTo(this.exporter);
/*      */     
/* 2285 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.CYAN_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.CYAN_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2287 */       .criterion("has_cyan_terracotta", conditionsFromItem((ItemConvertible)Blocks.CYAN_TERRACOTTA))
/* 2288 */       .offerTo(this.exporter);
/*      */     
/* 2290 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.GRAY_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.GRAY_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2292 */       .criterion("has_gray_terracotta", conditionsFromItem((ItemConvertible)Blocks.GRAY_TERRACOTTA))
/* 2293 */       .offerTo(this.exporter);
/*      */     
/* 2295 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.GREEN_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.GREEN_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2297 */       .criterion("has_green_terracotta", conditionsFromItem((ItemConvertible)Blocks.GREEN_TERRACOTTA))
/* 2298 */       .offerTo(this.exporter);
/*      */     
/* 2300 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.LIGHT_BLUE_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.LIGHT_BLUE_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2302 */       .criterion("has_light_blue_terracotta", conditionsFromItem((ItemConvertible)Blocks.LIGHT_BLUE_TERRACOTTA))
/* 2303 */       .offerTo(this.exporter);
/*      */     
/* 2305 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.LIGHT_GRAY_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.LIGHT_GRAY_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2307 */       .criterion("has_light_gray_terracotta", conditionsFromItem((ItemConvertible)Blocks.LIGHT_GRAY_TERRACOTTA))
/* 2308 */       .offerTo(this.exporter);
/*      */     
/* 2310 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.LIME_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.LIME_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2312 */       .criterion("has_lime_terracotta", conditionsFromItem((ItemConvertible)Blocks.LIME_TERRACOTTA))
/* 2313 */       .offerTo(this.exporter);
/*      */     
/* 2315 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.MAGENTA_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.MAGENTA_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2317 */       .criterion("has_magenta_terracotta", conditionsFromItem((ItemConvertible)Blocks.MAGENTA_TERRACOTTA))
/* 2318 */       .offerTo(this.exporter);
/*      */     
/* 2320 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.ORANGE_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.ORANGE_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2322 */       .criterion("has_orange_terracotta", conditionsFromItem((ItemConvertible)Blocks.ORANGE_TERRACOTTA))
/* 2323 */       .offerTo(this.exporter);
/*      */     
/* 2325 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.PINK_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.PINK_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2327 */       .criterion("has_pink_terracotta", conditionsFromItem((ItemConvertible)Blocks.PINK_TERRACOTTA))
/* 2328 */       .offerTo(this.exporter);
/*      */     
/* 2330 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.PURPLE_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.PURPLE_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2332 */       .criterion("has_purple_terracotta", conditionsFromItem((ItemConvertible)Blocks.PURPLE_TERRACOTTA))
/* 2333 */       .offerTo(this.exporter);
/*      */     
/* 2335 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.RED_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.RED_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2337 */       .criterion("has_red_terracotta", conditionsFromItem((ItemConvertible)Blocks.RED_TERRACOTTA))
/* 2338 */       .offerTo(this.exporter);
/*      */     
/* 2340 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.WHITE_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.WHITE_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2342 */       .criterion("has_white_terracotta", conditionsFromItem((ItemConvertible)Blocks.WHITE_TERRACOTTA))
/* 2343 */       .offerTo(this.exporter);
/*      */     
/* 2345 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.YELLOW_TERRACOTTA), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.YELLOW_GLAZED_TERRACOTTA.asItem(), 0.1F, 200)
/*      */       
/* 2347 */       .criterion("has_yellow_terracotta", conditionsFromItem((ItemConvertible)Blocks.YELLOW_TERRACOTTA))
/* 2348 */       .offerTo(this.exporter);
/* 2349 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.ANCIENT_DEBRIS), RecipeCategory.MISC, (ItemConvertible)Items.NETHERITE_SCRAP, 2.0F, 200)
/* 2350 */       .criterion("has_ancient_debris", conditionsFromItem((ItemConvertible)Blocks.ANCIENT_DEBRIS))
/* 2351 */       .offerTo(this.exporter);
/* 2352 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.BASALT), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_BASALT, 0.1F, 200)
/* 2353 */       .criterion("has_basalt", conditionsFromItem((ItemConvertible)Blocks.BASALT))
/* 2354 */       .offerTo(this.exporter);
/* 2355 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem((ItemConvertible)Blocks.COBBLED_DEEPSLATE), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE, 0.1F, 200)
/* 2356 */       .criterion("has_cobbled_deepslate", conditionsFromItem((ItemConvertible)Blocks.COBBLED_DEEPSLATE))
/* 2357 */       .offerTo(this.exporter);
/* 2358 */     CookingRecipeJsonBuilder.createSmelting(ingredientFromTag(ItemTags.LEAVES), RecipeCategory.MISC, (ItemConvertible)Blocks.LEAF_LITTER, 0.1F, 200)
/* 2359 */       .criterion("has_leaves", conditionsFromTag(ItemTags.LEAVES))
/* 2360 */       .offerTo(this.exporter);
/* 2361 */     offerBlasting((List<ItemConvertible>)COAL_ORES, RecipeCategory.MISC, (ItemConvertible)Items.COAL, 0.1F, 100, "coal");
/* 2362 */     offerBlasting((List<ItemConvertible>)IRON_ORES, RecipeCategory.MISC, (ItemConvertible)Items.IRON_INGOT, 0.7F, 100, "iron_ingot");
/* 2363 */     offerBlasting((List<ItemConvertible>)COPPER_ORES, RecipeCategory.MISC, (ItemConvertible)Items.COPPER_INGOT, 0.7F, 100, "copper_ingot");
/* 2364 */     offerBlasting((List<ItemConvertible>)GOLD_ORES, RecipeCategory.MISC, (ItemConvertible)Items.GOLD_INGOT, 1.0F, 100, "gold_ingot");
/* 2365 */     offerBlasting((List<ItemConvertible>)DIAMOND_ORES, RecipeCategory.MISC, (ItemConvertible)Items.DIAMOND, 1.0F, 100, "diamond");
/* 2366 */     offerBlasting((List<ItemConvertible>)LAPIS_ORES, RecipeCategory.MISC, (ItemConvertible)Items.LAPIS_LAZULI, 0.2F, 100, "lapis_lazuli");
/* 2367 */     offerBlasting((List<ItemConvertible>)REDSTONE_ORES, RecipeCategory.REDSTONE, (ItemConvertible)Items.REDSTONE, 0.7F, 100, "redstone");
/* 2368 */     offerBlasting((List<ItemConvertible>)EMERALD_ORES, RecipeCategory.MISC, (ItemConvertible)Items.EMERALD, 1.0F, 100, "emerald");
/* 2369 */     CookingRecipeJsonBuilder.createBlasting(Ingredient.ofItem((ItemConvertible)Blocks.NETHER_QUARTZ_ORE), RecipeCategory.MISC, (ItemConvertible)Items.QUARTZ, 0.2F, 100)
/* 2370 */       .criterion("has_nether_quartz_ore", conditionsFromItem((ItemConvertible)Blocks.NETHER_QUARTZ_ORE))
/* 2371 */       .offerTo(this.exporter, getBlastingItemPath((ItemConvertible)Items.QUARTZ));
/*      */ 
/*      */     
/* 2374 */     CookingRecipeJsonBuilder.createBlasting(Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.GOLDEN_PICKAXE, (ItemConvertible)Items.GOLDEN_SHOVEL, (ItemConvertible)Items.GOLDEN_AXE, (ItemConvertible)Items.GOLDEN_HOE, (ItemConvertible)Items.GOLDEN_SWORD, (ItemConvertible)Items.GOLDEN_HELMET, (ItemConvertible)Items.GOLDEN_CHESTPLATE, (ItemConvertible)Items.GOLDEN_LEGGINGS, (ItemConvertible)Items.GOLDEN_BOOTS, (ItemConvertible)Items.GOLDEN_HORSE_ARMOR }, ), RecipeCategory.MISC, (ItemConvertible)Items.GOLD_NUGGET, 0.1F, 100)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2390 */       .criterion("has_golden_pickaxe", conditionsFromItem((ItemConvertible)Items.GOLDEN_PICKAXE))
/* 2391 */       .criterion("has_golden_shovel", conditionsFromItem((ItemConvertible)Items.GOLDEN_SHOVEL))
/* 2392 */       .criterion("has_golden_axe", conditionsFromItem((ItemConvertible)Items.GOLDEN_AXE))
/* 2393 */       .criterion("has_golden_hoe", conditionsFromItem((ItemConvertible)Items.GOLDEN_HOE))
/* 2394 */       .criterion("has_golden_sword", conditionsFromItem((ItemConvertible)Items.GOLDEN_SWORD))
/* 2395 */       .criterion("has_golden_helmet", conditionsFromItem((ItemConvertible)Items.GOLDEN_HELMET))
/* 2396 */       .criterion("has_golden_chestplate", conditionsFromItem((ItemConvertible)Items.GOLDEN_CHESTPLATE))
/* 2397 */       .criterion("has_golden_leggings", conditionsFromItem((ItemConvertible)Items.GOLDEN_LEGGINGS))
/* 2398 */       .criterion("has_golden_boots", conditionsFromItem((ItemConvertible)Items.GOLDEN_BOOTS))
/* 2399 */       .criterion("has_golden_horse_armor", conditionsFromItem((ItemConvertible)Items.GOLDEN_HORSE_ARMOR))
/* 2400 */       .offerTo(this.exporter, getBlastingItemPath((ItemConvertible)Items.GOLD_NUGGET));
/*      */ 
/*      */     
/* 2403 */     CookingRecipeJsonBuilder.createBlasting(Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.IRON_PICKAXE, (ItemConvertible)Items.IRON_SHOVEL, (ItemConvertible)Items.IRON_AXE, (ItemConvertible)Items.IRON_HOE, (ItemConvertible)Items.IRON_SWORD, (ItemConvertible)Items.IRON_HELMET, (ItemConvertible)Items.IRON_CHESTPLATE, (ItemConvertible)Items.IRON_LEGGINGS, (ItemConvertible)Items.IRON_BOOTS, (ItemConvertible)Items.IRON_HORSE_ARMOR, (ItemConvertible)Items.CHAINMAIL_HELMET, (ItemConvertible)Items.CHAINMAIL_CHESTPLATE, (ItemConvertible)Items.CHAINMAIL_LEGGINGS, (ItemConvertible)Items.CHAINMAIL_BOOTS }, ), RecipeCategory.MISC, (ItemConvertible)Items.IRON_NUGGET, 0.1F, 100)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2423 */       .criterion("has_iron_pickaxe", conditionsFromItem((ItemConvertible)Items.IRON_PICKAXE))
/* 2424 */       .criterion("has_iron_shovel", conditionsFromItem((ItemConvertible)Items.IRON_SHOVEL))
/* 2425 */       .criterion("has_iron_axe", conditionsFromItem((ItemConvertible)Items.IRON_AXE))
/* 2426 */       .criterion("has_iron_hoe", conditionsFromItem((ItemConvertible)Items.IRON_HOE))
/* 2427 */       .criterion("has_iron_sword", conditionsFromItem((ItemConvertible)Items.IRON_SWORD))
/* 2428 */       .criterion("has_iron_helmet", conditionsFromItem((ItemConvertible)Items.IRON_HELMET))
/* 2429 */       .criterion("has_iron_chestplate", conditionsFromItem((ItemConvertible)Items.IRON_CHESTPLATE))
/* 2430 */       .criterion("has_iron_leggings", conditionsFromItem((ItemConvertible)Items.IRON_LEGGINGS))
/* 2431 */       .criterion("has_iron_boots", conditionsFromItem((ItemConvertible)Items.IRON_BOOTS))
/* 2432 */       .criterion("has_iron_horse_armor", conditionsFromItem((ItemConvertible)Items.IRON_HORSE_ARMOR))
/* 2433 */       .criterion("has_chainmail_helmet", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_HELMET))
/* 2434 */       .criterion("has_chainmail_chestplate", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_CHESTPLATE))
/* 2435 */       .criterion("has_chainmail_leggings", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_LEGGINGS))
/* 2436 */       .criterion("has_chainmail_boots", conditionsFromItem((ItemConvertible)Items.CHAINMAIL_BOOTS))
/* 2437 */       .offerTo(this.exporter, getBlastingItemPath((ItemConvertible)Items.IRON_NUGGET));
/* 2438 */     CookingRecipeJsonBuilder.createBlasting(Ingredient.ofItem((ItemConvertible)Blocks.ANCIENT_DEBRIS), RecipeCategory.MISC, (ItemConvertible)Items.NETHERITE_SCRAP, 2.0F, 100)
/* 2439 */       .criterion("has_ancient_debris", conditionsFromItem((ItemConvertible)Blocks.ANCIENT_DEBRIS))
/* 2440 */       .offerTo(this.exporter, getBlastingItemPath((ItemConvertible)Items.NETHERITE_SCRAP));
/* 2441 */     generateCookingRecipes("smoking", RecipeSerializer.SMOKING, net.minecraft.recipe.SmokingRecipe::new, 100);
/* 2442 */     generateCookingRecipes("campfire_cooking", RecipeSerializer.CAMPFIRE_COOKING, net.minecraft.recipe.CampfireCookingRecipe::new, 600);
/* 2443 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_SLAB, (ItemConvertible)Blocks.STONE, 2);
/* 2444 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_STAIRS, (ItemConvertible)Blocks.STONE);
/* 2445 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_BRICKS, (ItemConvertible)Blocks.STONE);
/* 2446 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_BRICK_SLAB, (ItemConvertible)Blocks.STONE, 2);
/* 2447 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_BRICK_STAIRS, (ItemConvertible)Blocks.STONE);
/* 2448 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.STONE), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_STONE_BRICKS)
/* 2449 */       .criterion("has_stone", conditionsFromItem((ItemConvertible)Blocks.STONE))
/* 2450 */       .offerTo(this.exporter, "chiseled_stone_bricks_stone_from_stonecutting");
/* 2451 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.STONE), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.STONE_BRICK_WALL)
/* 2452 */       .criterion("has_stone", conditionsFromItem((ItemConvertible)Blocks.STONE))
/* 2453 */       .offerTo(this.exporter, "stone_brick_walls_from_stone_stonecutting");
/* 2454 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_SANDSTONE, (ItemConvertible)Blocks.SANDSTONE);
/* 2455 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SANDSTONE_SLAB, (ItemConvertible)Blocks.SANDSTONE, 2);
/* 2456 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_SANDSTONE_SLAB, (ItemConvertible)Blocks.SANDSTONE, 2);
/* 2457 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_SANDSTONE_SLAB, (ItemConvertible)Blocks.CUT_SANDSTONE, 2);
/* 2458 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SANDSTONE_STAIRS, (ItemConvertible)Blocks.SANDSTONE);
/* 2459 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.SANDSTONE_WALL, (ItemConvertible)Blocks.SANDSTONE);
/* 2460 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_SANDSTONE, (ItemConvertible)Blocks.SANDSTONE);
/* 2461 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_RED_SANDSTONE, (ItemConvertible)Blocks.RED_SANDSTONE);
/* 2462 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RED_SANDSTONE_SLAB, (ItemConvertible)Blocks.RED_SANDSTONE, 2);
/* 2463 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_RED_SANDSTONE_SLAB, (ItemConvertible)Blocks.RED_SANDSTONE, 2);
/* 2464 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_RED_SANDSTONE_SLAB, (ItemConvertible)Blocks.CUT_RED_SANDSTONE, 2);
/* 2465 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RED_SANDSTONE_STAIRS, (ItemConvertible)Blocks.RED_SANDSTONE);
/* 2466 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.RED_SANDSTONE_WALL, (ItemConvertible)Blocks.RED_SANDSTONE);
/* 2467 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_RED_SANDSTONE, (ItemConvertible)Blocks.RED_SANDSTONE);
/* 2468 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.QUARTZ_BLOCK), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_SLAB, 2)
/* 2469 */       .criterion("has_quartz_block", conditionsFromItem((ItemConvertible)Blocks.QUARTZ_BLOCK))
/* 2470 */       .offerTo(this.exporter, "quartz_slab_from_stonecutting");
/* 2471 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_STAIRS, (ItemConvertible)Blocks.QUARTZ_BLOCK);
/* 2472 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_PILLAR, (ItemConvertible)Blocks.QUARTZ_BLOCK);
/* 2473 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_QUARTZ_BLOCK, (ItemConvertible)Blocks.QUARTZ_BLOCK);
/* 2474 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.QUARTZ_BRICKS, (ItemConvertible)Blocks.QUARTZ_BLOCK);
/* 2475 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.COBBLESTONE_STAIRS, (ItemConvertible)Blocks.COBBLESTONE);
/* 2476 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.COBBLESTONE_SLAB, (ItemConvertible)Blocks.COBBLESTONE, 2);
/* 2477 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.COBBLESTONE_WALL, (ItemConvertible)Blocks.COBBLESTONE);
/* 2478 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_BRICK_SLAB, (ItemConvertible)Blocks.STONE_BRICKS, 2);
/* 2479 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.STONE_BRICK_STAIRS, (ItemConvertible)Blocks.STONE_BRICKS);
/* 2480 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.STONE_BRICKS), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.STONE_BRICK_WALL)
/* 2481 */       .criterion("has_stone_bricks", conditionsFromItem((ItemConvertible)Blocks.STONE_BRICKS))
/* 2482 */       .offerTo(this.exporter, "stone_brick_wall_from_stone_bricks_stonecutting");
/* 2483 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_STONE_BRICKS, (ItemConvertible)Blocks.STONE_BRICKS);
/* 2484 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BRICK_SLAB, (ItemConvertible)Blocks.BRICKS, 2);
/* 2485 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BRICK_STAIRS, (ItemConvertible)Blocks.BRICKS);
/* 2486 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BRICK_WALL, (ItemConvertible)Blocks.BRICKS);
/* 2487 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MUD_BRICK_SLAB, (ItemConvertible)Blocks.MUD_BRICKS, 2);
/* 2488 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MUD_BRICK_STAIRS, (ItemConvertible)Blocks.MUD_BRICKS);
/* 2489 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.MUD_BRICK_WALL, (ItemConvertible)Blocks.MUD_BRICKS);
/* 2490 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.NETHER_BRICK_SLAB, (ItemConvertible)Blocks.NETHER_BRICKS, 2);
/* 2491 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.NETHER_BRICK_STAIRS, (ItemConvertible)Blocks.NETHER_BRICKS);
/* 2492 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.NETHER_BRICK_WALL, (ItemConvertible)Blocks.NETHER_BRICKS);
/* 2493 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_NETHER_BRICKS, (ItemConvertible)Blocks.NETHER_BRICKS);
/* 2494 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RESIN_BRICK_SLAB, (ItemConvertible)Blocks.RESIN_BRICKS, 2);
/* 2495 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RESIN_BRICK_STAIRS, (ItemConvertible)Blocks.RESIN_BRICKS);
/* 2496 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.RESIN_BRICK_WALL, (ItemConvertible)Blocks.RESIN_BRICKS);
/* 2497 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_RESIN_BRICKS, (ItemConvertible)Blocks.RESIN_BRICKS);
/* 2498 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RED_NETHER_BRICK_SLAB, (ItemConvertible)Blocks.RED_NETHER_BRICKS, 2);
/* 2499 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.RED_NETHER_BRICK_STAIRS, (ItemConvertible)Blocks.RED_NETHER_BRICKS);
/* 2500 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.RED_NETHER_BRICK_WALL, (ItemConvertible)Blocks.RED_NETHER_BRICKS);
/* 2501 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PURPUR_SLAB, (ItemConvertible)Blocks.PURPUR_BLOCK, 2);
/* 2502 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PURPUR_STAIRS, (ItemConvertible)Blocks.PURPUR_BLOCK);
/* 2503 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PURPUR_PILLAR, (ItemConvertible)Blocks.PURPUR_BLOCK);
/* 2504 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PRISMARINE_SLAB, (ItemConvertible)Blocks.PRISMARINE, 2);
/* 2505 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PRISMARINE_STAIRS, (ItemConvertible)Blocks.PRISMARINE);
/* 2506 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.PRISMARINE_WALL, (ItemConvertible)Blocks.PRISMARINE);
/* 2507 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.PRISMARINE_BRICKS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PRISMARINE_BRICK_SLAB, 2)
/* 2508 */       .criterion("has_prismarine_brick", conditionsFromItem((ItemConvertible)Blocks.PRISMARINE_BRICKS))
/* 2509 */       .offerTo(this.exporter, "prismarine_brick_slab_from_prismarine_stonecutting");
/* 2510 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.PRISMARINE_BRICKS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.PRISMARINE_BRICK_STAIRS)
/* 2511 */       .criterion("has_prismarine_brick", conditionsFromItem((ItemConvertible)Blocks.PRISMARINE_BRICKS))
/* 2512 */       .offerTo(this.exporter, "prismarine_brick_stairs_from_prismarine_stonecutting");
/* 2513 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DARK_PRISMARINE_SLAB, (ItemConvertible)Blocks.DARK_PRISMARINE, 2);
/* 2514 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DARK_PRISMARINE_STAIRS, (ItemConvertible)Blocks.DARK_PRISMARINE);
/* 2515 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.ANDESITE_SLAB, (ItemConvertible)Blocks.ANDESITE, 2);
/* 2516 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.ANDESITE_STAIRS, (ItemConvertible)Blocks.ANDESITE);
/* 2517 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.ANDESITE_WALL, (ItemConvertible)Blocks.ANDESITE);
/* 2518 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_ANDESITE, (ItemConvertible)Blocks.ANDESITE);
/* 2519 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_ANDESITE_SLAB, (ItemConvertible)Blocks.ANDESITE, 2);
/* 2520 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_ANDESITE_STAIRS, (ItemConvertible)Blocks.ANDESITE);
/* 2521 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_ANDESITE_SLAB, (ItemConvertible)Blocks.POLISHED_ANDESITE, 2);
/* 2522 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_ANDESITE_STAIRS, (ItemConvertible)Blocks.POLISHED_ANDESITE);
/* 2523 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BASALT, (ItemConvertible)Blocks.BASALT);
/* 2524 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.GRANITE_SLAB, (ItemConvertible)Blocks.GRANITE, 2);
/* 2525 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.GRANITE_STAIRS, (ItemConvertible)Blocks.GRANITE);
/* 2526 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.GRANITE_WALL, (ItemConvertible)Blocks.GRANITE);
/* 2527 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_GRANITE, (ItemConvertible)Blocks.GRANITE);
/* 2528 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_GRANITE_SLAB, (ItemConvertible)Blocks.GRANITE, 2);
/* 2529 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_GRANITE_STAIRS, (ItemConvertible)Blocks.GRANITE);
/* 2530 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_GRANITE_SLAB, (ItemConvertible)Blocks.POLISHED_GRANITE, 2);
/* 2531 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_GRANITE_STAIRS, (ItemConvertible)Blocks.POLISHED_GRANITE);
/* 2532 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DIORITE_SLAB, (ItemConvertible)Blocks.DIORITE, 2);
/* 2533 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DIORITE_STAIRS, (ItemConvertible)Blocks.DIORITE);
/* 2534 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DIORITE_WALL, (ItemConvertible)Blocks.DIORITE);
/* 2535 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DIORITE, (ItemConvertible)Blocks.DIORITE);
/* 2536 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DIORITE_SLAB, (ItemConvertible)Blocks.DIORITE, 2);
/* 2537 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DIORITE_STAIRS, (ItemConvertible)Blocks.DIORITE);
/* 2538 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DIORITE_SLAB, (ItemConvertible)Blocks.POLISHED_DIORITE, 2);
/* 2539 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DIORITE_STAIRS, (ItemConvertible)Blocks.POLISHED_DIORITE);
/*      */     
/* 2541 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.MOSSY_STONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_STONE_BRICK_SLAB, 2)
/*      */       
/* 2543 */       .criterion("has_mossy_stone_bricks", conditionsFromItem((ItemConvertible)Blocks.MOSSY_STONE_BRICKS))
/* 2544 */       .offerTo(this.exporter, "mossy_stone_brick_slab_from_mossy_stone_brick_stonecutting");
/*      */     
/* 2546 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.MOSSY_STONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_STONE_BRICK_STAIRS)
/*      */       
/* 2548 */       .criterion("has_mossy_stone_bricks", conditionsFromItem((ItemConvertible)Blocks.MOSSY_STONE_BRICKS))
/* 2549 */       .offerTo(this.exporter, "mossy_stone_brick_stairs_from_mossy_stone_brick_stonecutting");
/* 2550 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.MOSSY_STONE_BRICKS), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.MOSSY_STONE_BRICK_WALL)
/* 2551 */       .criterion("has_mossy_stone_bricks", conditionsFromItem((ItemConvertible)Blocks.MOSSY_STONE_BRICKS))
/* 2552 */       .offerTo(this.exporter, "mossy_stone_brick_wall_from_mossy_stone_brick_stonecutting");
/* 2553 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_COBBLESTONE_SLAB, (ItemConvertible)Blocks.MOSSY_COBBLESTONE, 2);
/* 2554 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.MOSSY_COBBLESTONE_STAIRS, (ItemConvertible)Blocks.MOSSY_COBBLESTONE);
/* 2555 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.MOSSY_COBBLESTONE_WALL, (ItemConvertible)Blocks.MOSSY_COBBLESTONE);
/* 2556 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_SANDSTONE_SLAB, (ItemConvertible)Blocks.SMOOTH_SANDSTONE, 2);
/* 2557 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_SANDSTONE_STAIRS, (ItemConvertible)Blocks.SMOOTH_SANDSTONE);
/* 2558 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_RED_SANDSTONE_SLAB, (ItemConvertible)Blocks.SMOOTH_RED_SANDSTONE, 2);
/* 2559 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_RED_SANDSTONE_STAIRS, (ItemConvertible)Blocks.SMOOTH_RED_SANDSTONE);
/* 2560 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_QUARTZ_SLAB, (ItemConvertible)Blocks.SMOOTH_QUARTZ, 2);
/* 2561 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_QUARTZ_STAIRS, (ItemConvertible)Blocks.SMOOTH_QUARTZ);
/* 2562 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.END_STONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.END_STONE_BRICK_SLAB, 2)
/* 2563 */       .criterion("has_end_stone_brick", conditionsFromItem((ItemConvertible)Blocks.END_STONE_BRICKS))
/* 2564 */       .offerTo(this.exporter, "end_stone_brick_slab_from_end_stone_brick_stonecutting");
/* 2565 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.END_STONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.END_STONE_BRICK_STAIRS)
/* 2566 */       .criterion("has_end_stone_brick", conditionsFromItem((ItemConvertible)Blocks.END_STONE_BRICKS))
/* 2567 */       .offerTo(this.exporter, "end_stone_brick_stairs_from_end_stone_brick_stonecutting");
/* 2568 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem((ItemConvertible)Blocks.END_STONE_BRICKS), RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.END_STONE_BRICK_WALL)
/* 2569 */       .criterion("has_end_stone_brick", conditionsFromItem((ItemConvertible)Blocks.END_STONE_BRICKS))
/* 2570 */       .offerTo(this.exporter, "end_stone_brick_wall_from_end_stone_brick_stonecutting");
/* 2571 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.END_STONE_BRICKS, (ItemConvertible)Blocks.END_STONE);
/* 2572 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.END_STONE_BRICK_SLAB, (ItemConvertible)Blocks.END_STONE, 2);
/* 2573 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.END_STONE_BRICK_STAIRS, (ItemConvertible)Blocks.END_STONE);
/* 2574 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.END_STONE_BRICK_WALL, (ItemConvertible)Blocks.END_STONE);
/* 2575 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.SMOOTH_STONE_SLAB, (ItemConvertible)Blocks.SMOOTH_STONE, 2);
/* 2576 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BLACKSTONE_SLAB, (ItemConvertible)Blocks.BLACKSTONE, 2);
/* 2577 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BLACKSTONE_STAIRS, (ItemConvertible)Blocks.BLACKSTONE);
/* 2578 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BLACKSTONE_WALL, (ItemConvertible)Blocks.BLACKSTONE);
/* 2579 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE, (ItemConvertible)Blocks.BLACKSTONE);
/* 2580 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_WALL, (ItemConvertible)Blocks.BLACKSTONE);
/* 2581 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_SLAB, (ItemConvertible)Blocks.BLACKSTONE, 2);
/* 2582 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_STAIRS, (ItemConvertible)Blocks.BLACKSTONE);
/* 2583 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_POLISHED_BLACKSTONE, (ItemConvertible)Blocks.BLACKSTONE);
/* 2584 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICKS, (ItemConvertible)Blocks.BLACKSTONE);
/* 2585 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, (ItemConvertible)Blocks.BLACKSTONE, 2);
/* 2586 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS, (ItemConvertible)Blocks.BLACKSTONE);
/* 2587 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_WALL, (ItemConvertible)Blocks.BLACKSTONE);
/* 2588 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_SLAB, (ItemConvertible)Blocks.POLISHED_BLACKSTONE, 2);
/* 2589 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_STAIRS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE);
/* 2590 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE);
/* 2591 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_WALL, (ItemConvertible)Blocks.POLISHED_BLACKSTONE);
/* 2592 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, (ItemConvertible)Blocks.POLISHED_BLACKSTONE, 2);
/* 2593 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE);
/* 2594 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_WALL, (ItemConvertible)Blocks.POLISHED_BLACKSTONE);
/* 2595 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_POLISHED_BLACKSTONE, (ItemConvertible)Blocks.POLISHED_BLACKSTONE);
/* 2596 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_SLAB, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICKS, 2);
/* 2597 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICKS);
/* 2598 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICK_WALL, (ItemConvertible)Blocks.POLISHED_BLACKSTONE_BRICKS);
/* 2599 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_COPPER_SLAB, (ItemConvertible)Blocks.CUT_COPPER, 2);
/* 2600 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_COPPER_STAIRS, (ItemConvertible)Blocks.CUT_COPPER);
/* 2601 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER, 2);
/* 2602 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER);
/* 2603 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER, 2);
/* 2604 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER);
/* 2605 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER, 2);
/* 2606 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER);
/* 2607 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_CUT_COPPER, 2);
/* 2608 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_CUT_COPPER);
/* 2609 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER, 2);
/* 2610 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER);
/* 2611 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER, 2);
/* 2612 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER);
/* 2613 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER, 2);
/* 2614 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER);
/* 2615 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_COPPER, (ItemConvertible)Blocks.COPPER_BLOCK, 4);
/* 2616 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_COPPER_STAIRS, (ItemConvertible)Blocks.COPPER_BLOCK, 4);
/* 2617 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CUT_COPPER_SLAB, (ItemConvertible)Blocks.COPPER_BLOCK, 8);
/* 2618 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER, (ItemConvertible)Blocks.EXPOSED_COPPER, 4);
/* 2619 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.EXPOSED_COPPER, 4);
/* 2620 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.EXPOSED_COPPER, 8);
/* 2621 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER, (ItemConvertible)Blocks.WEATHERED_COPPER, 4);
/* 2622 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WEATHERED_COPPER, 4);
/* 2623 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WEATHERED_COPPER, 8);
/* 2624 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER, (ItemConvertible)Blocks.OXIDIZED_COPPER, 4);
/* 2625 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.OXIDIZED_COPPER, 4);
/* 2626 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.OXIDIZED_COPPER, 8);
/* 2627 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_CUT_COPPER, (ItemConvertible)Blocks.WAXED_COPPER_BLOCK, 4);
/* 2628 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_COPPER_BLOCK, 4);
/* 2629 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_COPPER_BLOCK, 8);
/* 2630 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER, (ItemConvertible)Blocks.WAXED_EXPOSED_COPPER, 4);
/* 2631 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_EXPOSED_COPPER, 4);
/* 2632 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_EXPOSED_COPPER, 8);
/* 2633 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER, (ItemConvertible)Blocks.WAXED_WEATHERED_COPPER, 4);
/* 2634 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_WEATHERED_COPPER, 4);
/* 2635 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_WEATHERED_COPPER, 8);
/* 2636 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER, (ItemConvertible)Blocks.WAXED_OXIDIZED_COPPER, 4);
/* 2637 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER_STAIRS, (ItemConvertible)Blocks.WAXED_OXIDIZED_COPPER, 4);
/* 2638 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER_SLAB, (ItemConvertible)Blocks.WAXED_OXIDIZED_COPPER, 8);
/* 2639 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE_SLAB, (ItemConvertible)Blocks.COBBLED_DEEPSLATE, 2);
/* 2640 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE_STAIRS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2641 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE_WALL, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2642 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_DEEPSLATE, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2643 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2644 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE_SLAB, (ItemConvertible)Blocks.COBBLED_DEEPSLATE, 2);
/* 2645 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE_STAIRS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2646 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE_WALL, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2647 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICKS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2648 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_SLAB, (ItemConvertible)Blocks.COBBLED_DEEPSLATE, 2);
/* 2649 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_STAIRS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2650 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_WALL, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2651 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILES, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2652 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_SLAB, (ItemConvertible)Blocks.COBBLED_DEEPSLATE, 2);
/* 2653 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_STAIRS, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2654 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DEEPSLATE_TILE_WALL, (ItemConvertible)Blocks.COBBLED_DEEPSLATE);
/* 2655 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE_SLAB, (ItemConvertible)Blocks.POLISHED_DEEPSLATE, 2);
/* 2656 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE_STAIRS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2657 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE_WALL, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2658 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICKS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2659 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_SLAB, (ItemConvertible)Blocks.POLISHED_DEEPSLATE, 2);
/* 2660 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_STAIRS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2661 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_WALL, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2662 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILES, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2663 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_SLAB, (ItemConvertible)Blocks.POLISHED_DEEPSLATE, 2);
/* 2664 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_STAIRS, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2665 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DEEPSLATE_TILE_WALL, (ItemConvertible)Blocks.POLISHED_DEEPSLATE);
/* 2666 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_SLAB, (ItemConvertible)Blocks.DEEPSLATE_BRICKS, 2);
/* 2667 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_STAIRS, (ItemConvertible)Blocks.DEEPSLATE_BRICKS);
/* 2668 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DEEPSLATE_BRICK_WALL, (ItemConvertible)Blocks.DEEPSLATE_BRICKS);
/* 2669 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILES, (ItemConvertible)Blocks.DEEPSLATE_BRICKS);
/* 2670 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_SLAB, (ItemConvertible)Blocks.DEEPSLATE_BRICKS, 2);
/* 2671 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_STAIRS, (ItemConvertible)Blocks.DEEPSLATE_BRICKS);
/* 2672 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DEEPSLATE_TILE_WALL, (ItemConvertible)Blocks.DEEPSLATE_BRICKS);
/* 2673 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_SLAB, (ItemConvertible)Blocks.DEEPSLATE_TILES, 2);
/* 2674 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.DEEPSLATE_TILE_STAIRS, (ItemConvertible)Blocks.DEEPSLATE_TILES);
/* 2675 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.DEEPSLATE_TILE_WALL, (ItemConvertible)Blocks.DEEPSLATE_TILES);
/* 2676 */     streamSmithingTemplates().forEach(template -> offerSmithingTrimRecipe(template.template(), template.patternId(), template.recipeId()));
/* 2677 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_CHESTPLATE, RecipeCategory.COMBAT, Items.NETHERITE_CHESTPLATE);
/* 2678 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_LEGGINGS, RecipeCategory.COMBAT, Items.NETHERITE_LEGGINGS);
/* 2679 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_HELMET, RecipeCategory.COMBAT, Items.NETHERITE_HELMET);
/* 2680 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_BOOTS, RecipeCategory.COMBAT, Items.NETHERITE_BOOTS);
/* 2681 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_SWORD, RecipeCategory.COMBAT, Items.NETHERITE_SWORD);
/* 2682 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_AXE, RecipeCategory.TOOLS, Items.NETHERITE_AXE);
/* 2683 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_PICKAXE, RecipeCategory.TOOLS, Items.NETHERITE_PICKAXE);
/* 2684 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_HOE, RecipeCategory.TOOLS, Items.NETHERITE_HOE);
/* 2685 */     offerNetheriteUpgradeRecipe(Items.DIAMOND_SHOVEL, RecipeCategory.TOOLS, Items.NETHERITE_SHOVEL);
/* 2686 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, (ItemConvertible)Items.NETHERRACK);
/* 2687 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.COBBLESTONE);
/* 2688 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.SANDSTONE);
/* 2689 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.COBBLESTONE);
/* 2690 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.MOSSY_COBBLESTONE);
/* 2691 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.COBBLED_DEEPSLATE);
/* 2692 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.END_STONE);
/* 2693 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.COBBLESTONE);
/* 2694 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.PRISMARINE);
/* 2695 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.BLACKSTONE);
/* 2696 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.NETHERRACK);
/* 2697 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.PURPUR_BLOCK);
/* 2698 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.COBBLED_DEEPSLATE);
/* 2699 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.TERRACOTTA);
/* 2700 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.TERRACOTTA);
/* 2701 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.TERRACOTTA);
/* 2702 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.TERRACOTTA);
/* 2703 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE, (ItemConvertible)Items.BREEZE_ROD);
/* 2704 */     offerSmithingTemplateCopyingRecipe((ItemConvertible)Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE, Ingredient.ofItems(new ItemConvertible[] { (ItemConvertible)Items.COPPER_BLOCK, (ItemConvertible)Items.WAXED_COPPER_BLOCK }));
/* 2705 */     offerCompactingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.BAMBOO_BLOCK, (ItemConvertible)Items.BAMBOO);
/* 2706 */     offerPlanksRecipe((ItemConvertible)Blocks.BAMBOO_PLANKS, ItemTags.BAMBOO_BLOCKS, 2);
/* 2707 */     offerMosaicRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.BAMBOO_MOSAIC, (ItemConvertible)Blocks.BAMBOO_SLAB);
/* 2708 */     offerBoatRecipe((ItemConvertible)Items.BAMBOO_RAFT, (ItemConvertible)Blocks.BAMBOO_PLANKS);
/* 2709 */     offerChestBoatRecipe((ItemConvertible)Items.BAMBOO_CHEST_RAFT, (ItemConvertible)Items.BAMBOO_RAFT);
/* 2710 */     offerHangingSignRecipe((ItemConvertible)Items.OAK_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_OAK_LOG);
/* 2711 */     offerHangingSignRecipe((ItemConvertible)Items.SPRUCE_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_SPRUCE_LOG);
/* 2712 */     offerHangingSignRecipe((ItemConvertible)Items.BIRCH_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_BIRCH_LOG);
/* 2713 */     offerHangingSignRecipe((ItemConvertible)Items.JUNGLE_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_JUNGLE_LOG);
/* 2714 */     offerHangingSignRecipe((ItemConvertible)Items.ACACIA_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_ACACIA_LOG);
/* 2715 */     offerHangingSignRecipe((ItemConvertible)Items.CHERRY_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_CHERRY_LOG);
/* 2716 */     offerHangingSignRecipe((ItemConvertible)Items.DARK_OAK_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_DARK_OAK_LOG);
/* 2717 */     offerHangingSignRecipe((ItemConvertible)Items.PALE_OAK_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_PALE_OAK_LOG);
/* 2718 */     offerHangingSignRecipe((ItemConvertible)Items.MANGROVE_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_MANGROVE_LOG);
/* 2719 */     offerHangingSignRecipe((ItemConvertible)Items.BAMBOO_HANGING_SIGN, (ItemConvertible)Items.STRIPPED_BAMBOO_BLOCK);
/* 2720 */     offerHangingSignRecipe((ItemConvertible)Items.CRIMSON_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_CRIMSON_STEM);
/* 2721 */     offerHangingSignRecipe((ItemConvertible)Items.WARPED_HANGING_SIGN, (ItemConvertible)Blocks.STRIPPED_WARPED_STEM);
/* 2722 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_BOOKSHELF)
/* 2723 */       .input(Character.valueOf('#'), ItemTags.PLANKS)
/* 2724 */       .input(Character.valueOf('X'), ItemTags.WOODEN_SLABS)
/* 2725 */       .pattern("###")
/* 2726 */       .pattern("XXX")
/* 2727 */       .pattern("###")
/* 2728 */       .criterion("has_book", conditionsFromItem((ItemConvertible)Items.BOOK))
/* 2729 */       .offerTo(this.exporter);
/* 2730 */     offerSingleOutputShapelessRecipe((ItemConvertible)Items.ORANGE_DYE, (ItemConvertible)Blocks.TORCHFLOWER, "orange_dye");
/* 2731 */     offerShapelessRecipe((ItemConvertible)Items.CYAN_DYE, (ItemConvertible)Blocks.PITCHER_PLANT, "cyan_dye", 2);
/* 2732 */     offerPlanksRecipe2((ItemConvertible)Blocks.CHERRY_PLANKS, ItemTags.CHERRY_LOGS, 4);
/* 2733 */     offerBarkBlockRecipe((ItemConvertible)Blocks.CHERRY_WOOD, (ItemConvertible)Blocks.CHERRY_LOG);
/* 2734 */     offerBarkBlockRecipe((ItemConvertible)Blocks.STRIPPED_CHERRY_WOOD, (ItemConvertible)Blocks.STRIPPED_CHERRY_LOG);
/* 2735 */     offerBoatRecipe((ItemConvertible)Items.CHERRY_BOAT, (ItemConvertible)Blocks.CHERRY_PLANKS);
/* 2736 */     offerChestBoatRecipe((ItemConvertible)Items.CHERRY_CHEST_BOAT, (ItemConvertible)Items.CHERRY_BOAT);
/* 2737 */     offerShapelessRecipe((ItemConvertible)Items.PINK_DYE, (ItemConvertible)Items.PINK_PETALS, "pink_dye", 1);
/* 2738 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.BRUSH)
/* 2739 */       .input(Character.valueOf('X'), (ItemConvertible)Items.FEATHER)
/* 2740 */       .input(Character.valueOf('#'), (ItemConvertible)Items.COPPER_INGOT)
/* 2741 */       .input(Character.valueOf('I'), (ItemConvertible)Items.STICK)
/* 2742 */       .pattern("X")
/* 2743 */       .pattern("#")
/* 2744 */       .pattern("I")
/* 2745 */       .criterion("has_copper_ingot", conditionsFromItem((ItemConvertible)Items.COPPER_INGOT))
/* 2746 */       .offerTo(this.exporter);
/* 2747 */     createShaped(RecipeCategory.DECORATIONS, (ItemConvertible)Items.DECORATED_POT)
/* 2748 */       .input(Character.valueOf('#'), (ItemConvertible)Items.BRICK)
/* 2749 */       .pattern(" # ")
/* 2750 */       .pattern("# #")
/* 2751 */       .pattern(" # ")
/* 2752 */       .criterion("has_brick", conditionsFromTag(ItemTags.DECORATED_POT_INGREDIENTS))
/* 2753 */       .offerTo(this.exporter, "decorated_pot_simple");
/* 2754 */     ComplexRecipeJsonBuilder.create(net.minecraft.recipe.CraftingDecoratedPotRecipe::new).offerTo(this.exporter, "decorated_pot");
/* 2755 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)Blocks.CRAFTER)
/* 2756 */       .input(Character.valueOf('#'), (ItemConvertible)Items.IRON_INGOT)
/* 2757 */       .input(Character.valueOf('C'), (ItemConvertible)Items.CRAFTING_TABLE)
/* 2758 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/* 2759 */       .input(Character.valueOf('D'), (ItemConvertible)Items.DROPPER)
/* 2760 */       .pattern("###")
/* 2761 */       .pattern("#C#")
/* 2762 */       .pattern("RDR")
/* 2763 */       .criterion("has_dropper", conditionsFromItem((ItemConvertible)Items.DROPPER))
/* 2764 */       .offerTo(this.exporter);
/* 2765 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_SLAB, (ItemConvertible)Blocks.TUFF, 2);
/* 2766 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_STAIRS, (ItemConvertible)Blocks.TUFF);
/* 2767 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.TUFF_WALL, (ItemConvertible)Blocks.TUFF);
/* 2768 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_TUFF, (ItemConvertible)Blocks.TUFF);
/* 2769 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_TUFF, (ItemConvertible)Blocks.TUFF);
/* 2770 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_TUFF_SLAB, (ItemConvertible)Blocks.TUFF, 2);
/* 2771 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_TUFF_STAIRS, (ItemConvertible)Blocks.TUFF);
/* 2772 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_TUFF_WALL, (ItemConvertible)Blocks.TUFF);
/* 2773 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICKS, (ItemConvertible)Blocks.TUFF);
/* 2774 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICK_SLAB, (ItemConvertible)Blocks.TUFF, 2);
/* 2775 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICK_STAIRS, (ItemConvertible)Blocks.TUFF);
/* 2776 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.TUFF_BRICK_WALL, (ItemConvertible)Blocks.TUFF);
/* 2777 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_TUFF_BRICKS, (ItemConvertible)Blocks.TUFF);
/* 2778 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_TUFF_SLAB, (ItemConvertible)Blocks.POLISHED_TUFF, 2);
/* 2779 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.POLISHED_TUFF_STAIRS, (ItemConvertible)Blocks.POLISHED_TUFF);
/* 2780 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.POLISHED_TUFF_WALL, (ItemConvertible)Blocks.POLISHED_TUFF);
/* 2781 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICKS, (ItemConvertible)Blocks.POLISHED_TUFF);
/* 2782 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICK_SLAB, (ItemConvertible)Blocks.POLISHED_TUFF, 2);
/* 2783 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICK_STAIRS, (ItemConvertible)Blocks.POLISHED_TUFF);
/* 2784 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.TUFF_BRICK_WALL, (ItemConvertible)Blocks.POLISHED_TUFF);
/* 2785 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_TUFF_BRICKS, (ItemConvertible)Blocks.POLISHED_TUFF);
/* 2786 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICK_SLAB, (ItemConvertible)Blocks.TUFF_BRICKS, 2);
/* 2787 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.TUFF_BRICK_STAIRS, (ItemConvertible)Blocks.TUFF_BRICKS);
/* 2788 */     offerStonecuttingRecipe(RecipeCategory.DECORATIONS, (ItemConvertible)Blocks.TUFF_BRICK_WALL, (ItemConvertible)Blocks.TUFF_BRICKS);
/* 2789 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_TUFF_BRICKS, (ItemConvertible)Blocks.TUFF_BRICKS);
/* 2790 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_COPPER, (ItemConvertible)Blocks.COPPER_BLOCK, 4);
/* 2791 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_CHISELED_COPPER, (ItemConvertible)Blocks.EXPOSED_COPPER, 4);
/* 2792 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_CHISELED_COPPER, (ItemConvertible)Blocks.WEATHERED_COPPER, 4);
/* 2793 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_CHISELED_COPPER, (ItemConvertible)Blocks.OXIDIZED_COPPER, 4);
/* 2794 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_COPPER_BLOCK, 4);
/* 2795 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_EXPOSED_COPPER, 4);
/* 2796 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_WEATHERED_COPPER, 4);
/* 2797 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_OXIDIZED_COPPER, 4);
/* 2798 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.CHISELED_COPPER, (ItemConvertible)Blocks.CUT_COPPER, 1);
/* 2799 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_CHISELED_COPPER, (ItemConvertible)Blocks.EXPOSED_CUT_COPPER, 1);
/* 2800 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_CHISELED_COPPER, (ItemConvertible)Blocks.WEATHERED_CUT_COPPER, 1);
/* 2801 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_CHISELED_COPPER, (ItemConvertible)Blocks.OXIDIZED_CUT_COPPER, 1);
/* 2802 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_CUT_COPPER, 1);
/* 2803 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_EXPOSED_CUT_COPPER, 1);
/* 2804 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_WEATHERED_CUT_COPPER, 1);
/* 2805 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_CHISELED_COPPER, (ItemConvertible)Blocks.WAXED_OXIDIZED_CUT_COPPER, 1);
/* 2806 */     offerGrateRecipe(Blocks.COPPER_GRATE, Blocks.COPPER_BLOCK);
/* 2807 */     offerGrateRecipe(Blocks.EXPOSED_COPPER_GRATE, Blocks.EXPOSED_COPPER);
/* 2808 */     offerGrateRecipe(Blocks.WEATHERED_COPPER_GRATE, Blocks.WEATHERED_COPPER);
/* 2809 */     offerGrateRecipe(Blocks.OXIDIZED_COPPER_GRATE, Blocks.OXIDIZED_COPPER);
/* 2810 */     offerGrateRecipe(Blocks.WAXED_COPPER_GRATE, Blocks.WAXED_COPPER_BLOCK);
/* 2811 */     offerGrateRecipe(Blocks.WAXED_EXPOSED_COPPER_GRATE, Blocks.WAXED_EXPOSED_COPPER);
/* 2812 */     offerGrateRecipe(Blocks.WAXED_WEATHERED_COPPER_GRATE, Blocks.WAXED_WEATHERED_COPPER);
/* 2813 */     offerGrateRecipe(Blocks.WAXED_OXIDIZED_COPPER_GRATE, Blocks.WAXED_OXIDIZED_COPPER);
/* 2814 */     offerBulbRecipe(Blocks.COPPER_BULB, Blocks.COPPER_BLOCK);
/* 2815 */     offerBulbRecipe(Blocks.EXPOSED_COPPER_BULB, Blocks.EXPOSED_COPPER);
/* 2816 */     offerBulbRecipe(Blocks.WEATHERED_COPPER_BULB, Blocks.WEATHERED_COPPER);
/* 2817 */     offerBulbRecipe(Blocks.OXIDIZED_COPPER_BULB, Blocks.OXIDIZED_COPPER);
/* 2818 */     offerBulbRecipe(Blocks.WAXED_COPPER_BULB, Blocks.WAXED_COPPER_BLOCK);
/* 2819 */     offerBulbRecipe(Blocks.WAXED_EXPOSED_COPPER_BULB, Blocks.WAXED_EXPOSED_COPPER);
/* 2820 */     offerBulbRecipe(Blocks.WAXED_WEATHERED_COPPER_BULB, Blocks.WAXED_WEATHERED_COPPER);
/* 2821 */     offerBulbRecipe(Blocks.WAXED_OXIDIZED_COPPER_BULB, Blocks.WAXED_OXIDIZED_COPPER);
/* 2822 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.COPPER_GRATE, (ItemConvertible)Blocks.COPPER_BLOCK, 4);
/* 2823 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.EXPOSED_COPPER_GRATE, (ItemConvertible)Blocks.EXPOSED_COPPER, 4);
/* 2824 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WEATHERED_COPPER_GRATE, (ItemConvertible)Blocks.WEATHERED_COPPER, 4);
/* 2825 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.OXIDIZED_COPPER_GRATE, (ItemConvertible)Blocks.OXIDIZED_COPPER, 4);
/* 2826 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_COPPER_GRATE, (ItemConvertible)Blocks.WAXED_COPPER_BLOCK, 4);
/* 2827 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_EXPOSED_COPPER_GRATE, (ItemConvertible)Blocks.WAXED_EXPOSED_COPPER, 4);
/* 2828 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_WEATHERED_COPPER_GRATE, (ItemConvertible)Blocks.WAXED_WEATHERED_COPPER, 4);
/* 2829 */     offerStonecuttingRecipe(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)Blocks.WAXED_OXIDIZED_COPPER_GRATE, (ItemConvertible)Blocks.WAXED_OXIDIZED_COPPER, 4);
/* 2830 */     createShapeless(RecipeCategory.MISC, (ItemConvertible)Items.WIND_CHARGE, 4)
/* 2831 */       .input((ItemConvertible)Items.BREEZE_ROD)
/* 2832 */       .criterion("has_breeze_rod", conditionsFromItem((ItemConvertible)Items.BREEZE_ROD))
/* 2833 */       .offerTo(this.exporter);
/* 2834 */     createShaped(RecipeCategory.COMBAT, (ItemConvertible)Items.MACE, 1)
/* 2835 */       .input(Character.valueOf('I'), (ItemConvertible)Items.BREEZE_ROD)
/* 2836 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.HEAVY_CORE)
/* 2837 */       .pattern(" # ")
/* 2838 */       .pattern(" I ")
/* 2839 */       .criterion("has_breeze_rod", conditionsFromItem((ItemConvertible)Items.BREEZE_ROD))
/* 2840 */       .criterion("has_heavy_core", conditionsFromItem((ItemConvertible)Blocks.HEAVY_CORE))
/* 2841 */       .offerTo(this.exporter);
/* 2842 */     createDoorRecipe((ItemConvertible)Blocks.COPPER_DOOR, Ingredient.ofItem((ItemConvertible)Items.COPPER_INGOT))
/* 2843 */       .criterion(hasItem((ItemConvertible)Items.COPPER_INGOT), conditionsFromItem((ItemConvertible)Items.COPPER_INGOT))
/* 2844 */       .offerTo(this.exporter);
/* 2845 */     createTrapdoorRecipe((ItemConvertible)Blocks.COPPER_TRAPDOOR, Ingredient.ofItem((ItemConvertible)Items.COPPER_INGOT))
/* 2846 */       .criterion(hasItem((ItemConvertible)Items.COPPER_INGOT), conditionsFromItem((ItemConvertible)Items.COPPER_INGOT))
/* 2847 */       .offerTo(this.exporter);
/* 2848 */     createShaped(RecipeCategory.TOOLS, (ItemConvertible)Items.BUNDLE)
/* 2849 */       .input(Character.valueOf('-'), (ItemConvertible)Items.STRING)
/* 2850 */       .input(Character.valueOf('#'), (ItemConvertible)Items.LEATHER)
/* 2851 */       .pattern("-")
/* 2852 */       .pattern("#")
/* 2853 */       .criterion("has_string", conditionsFromItem((ItemConvertible)Items.STRING))
/* 2854 */       .offerTo(this.exporter);
/* 2855 */     generateDyedBundles();
/*      */   }
/*      */   
/*      */   public static Stream<SmithingTemplate> streamSmithingTemplates() {
/* 2859 */     return Stream.<Pair>of(new Pair[] { 
/* 2860 */           Pair.of(Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.BOLT), 
/* 2861 */           Pair.of(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.COAST), 
/* 2862 */           Pair.of(Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.DUNE), 
/* 2863 */           Pair.of(Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.EYE), 
/* 2864 */           Pair.of(Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.FLOW), 
/* 2865 */           Pair.of(Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.HOST), 
/* 2866 */           Pair.of(Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.RAISER), 
/* 2867 */           Pair.of(Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.RIB), 
/* 2868 */           Pair.of(Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.SENTRY), 
/* 2869 */           Pair.of(Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.SHAPER), 
/* 2870 */           Pair.of(Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.SILENCE), 
/* 2871 */           Pair.of(Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.SNOUT), 
/* 2872 */           Pair.of(Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.SPIRE), 
/* 2873 */           Pair.of(Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.TIDE), 
/* 2874 */           Pair.of(Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.VEX), 
/* 2875 */           Pair.of(Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.WARD), 
/* 2876 */           Pair.of(Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.WAYFINDER), 
/* 2877 */           Pair.of(Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE, ArmorTrimPatterns.WILD)
/*      */         
/* 2879 */         }).map(pair -> {
/*      */           Item item = (Item)pair.getFirst();
/*      */           RegistryKey<ArmorTrimPattern> registryKey = (RegistryKey<ArmorTrimPattern>)pair.getSecond();
/*      */           RegistryKey<Recipe<?>> registryKey2 = RegistryKey.of(RegistryKeys.RECIPE, Identifier.ofVanilla(getItemPath((ItemConvertible)item) + "_smithing_trim"));
/*      */           return new SmithingTemplate(item, registryKey, registryKey2);
/*      */         });
/*      */   }
/*      */   
/*      */   private void generateDyedShulkerBoxes() {
/* 2888 */     Ingredient ingredient = ingredientFromTag(ItemTags.SHULKER_BOXES);
/*      */     
/* 2890 */     for (DyeColor dyeColor : DyeColor.values())
/* 2891 */       TransmuteRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, ingredient, 
/* 2892 */           Ingredient.ofItem((ItemConvertible)DyeItem.byColor(dyeColor)), ShulkerBoxBlock.get(dyeColor).asItem())
/*      */         
/* 2894 */         .group("shulker_box_dye")
/* 2895 */         .criterion("has_shulker_box", conditionsFromTag(ItemTags.SHULKER_BOXES))
/* 2896 */         .offerTo(this.exporter); 
/*      */   }
/*      */   
/*      */   private void generateDyedBundles()
/*      */   {
/* 2901 */     Ingredient ingredient = ingredientFromTag(ItemTags.BUNDLES);
/*      */     
/* 2903 */     for (DyeColor dyeColor : DyeColor.values())
/* 2904 */     { DyeItem dyeItem = DyeItem.byColor(dyeColor);
/* 2905 */       TransmuteRecipeJsonBuilder.create(RecipeCategory.TOOLS, ingredient, Ingredient.ofItem((ItemConvertible)dyeItem), BundleItem.getBundle(dyeColor))
/* 2906 */         .group("bundle_dye")
/* 2907 */         .criterion(hasItem((ItemConvertible)dyeItem), conditionsFromItem((ItemConvertible)dyeItem))
/* 2908 */         .offerTo(this.exporter); } 
/*      */   }
/*      */   public static final class SmithingTemplate extends Record {
/*      */     private final Item template;
/*      */     private final RegistryKey<ArmorTrimPattern> patternId; private final RegistryKey<Recipe<?>> recipeId; public SmithingTemplate(Item item, RegistryKey<ArmorTrimPattern> registryKey, RegistryKey<Recipe<?>> registryKey2) { this.template = item; this.patternId = registryKey; this.recipeId = registryKey2; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/data/recipe/VanillaRecipeGenerator$SmithingTemplate;
/*      */       //   0	8	1	object	Ljava/lang/Object; } public Item template() { return this.template; } public RegistryKey<ArmorTrimPattern> patternId() { return this.patternId; } public RegistryKey<Recipe<?>> recipeId() { return this.recipeId; }
/*      */   } public static class Provider extends RecipeGenerator.RecipeProvider {
/* 2914 */     public Provider(DataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) { super(dataOutput, completableFuture); }
/*      */ 
/*      */ 
/*      */     
/*      */     protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) {
/* 2919 */       return new VanillaRecipeGenerator(registries, exporter);
/*      */     }
/*      */ 
/*      */     
/*      */     public String getName() {
/* 2924 */       return "Vanilla Recipes";
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\VanillaRecipeGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */