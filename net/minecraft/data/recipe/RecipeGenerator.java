/*     */ package net.minecraft.data.recipe;
/*     */ 
/*     */ import com.google.common.collect.BiMap;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Sets;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementCriterion;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.advancement.criterion.CriterionConditions;
/*     */ import net.minecraft.advancement.criterion.EnterBlockCriterion;
/*     */ import net.minecraft.advancement.criterion.ImpossibleCriterion;
/*     */ import net.minecraft.advancement.criterion.InventoryChangedCriterion;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.SuspiciousStewIngredient;
/*     */ import net.minecraft.component.ComponentChanges;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.DataProvider;
/*     */ import net.minecraft.data.DataWriter;
/*     */ import net.minecraft.data.family.BlockFamilies;
/*     */ import net.minecraft.data.family.BlockFamily;
/*     */ import net.minecraft.item.HoneycombItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.recipe.AbstractCookingRecipe;
/*     */ import net.minecraft.recipe.Ingredient;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.recipe.RecipeSerializer;
/*     */ import net.minecraft.recipe.book.RecipeCategory;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class RecipeGenerator
/*     */ {
/*     */   protected final RegistryWrapper.WrapperLookup registries;
/*     */   private final RegistryEntryLookup<Item> itemLookup;
/*     */   protected final RecipeExporter exporter;
/*     */   private static final Map<BlockFamily.Variant, BlockFamilyRecipeFactory> VARIANT_FACTORIES;
/*     */   
/*     */   static {
/*  86 */     VARIANT_FACTORIES = (Map<BlockFamily.Variant, BlockFamilyRecipeFactory>)ImmutableMap.builder().put(BlockFamily.Variant.BUTTON, (generator, output, input) -> generator.createButtonRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.CHISELED, (generator, output, input) -> generator.createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, output, Ingredient.ofItem(input))).put(BlockFamily.Variant.CUT, (generator, output, input) -> generator.createCutCopperRecipe(RecipeCategory.BUILDING_BLOCKS, output, Ingredient.ofItem(input))).put(BlockFamily.Variant.DOOR, (generator, output, input) -> generator.createDoorRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.CUSTOM_FENCE, (generator, output, input) -> generator.createFenceRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.FENCE, (generator, output, input) -> generator.createFenceRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.CUSTOM_FENCE_GATE, (generator, output, input) -> generator.createFenceGateRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.FENCE_GATE, (generator, output, input) -> generator.createFenceGateRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.SIGN, (generator, output, input) -> generator.createSignRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.SLAB, (generator, output, input) -> generator.createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, output, Ingredient.ofItem(input))).put(BlockFamily.Variant.STAIRS, (generator, output, input) -> generator.createStairsRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.PRESSURE_PLATE, (generator, output, input) -> generator.createPressurePlateRecipe(RecipeCategory.REDSTONE, output, Ingredient.ofItem(input))).put(BlockFamily.Variant.POLISHED, (generator, output, input) -> generator.createCondensingRecipe(RecipeCategory.BUILDING_BLOCKS, output, Ingredient.ofItem(input))).put(BlockFamily.Variant.TRAPDOOR, (generator, output, input) -> generator.createTrapdoorRecipe(output, Ingredient.ofItem(input))).put(BlockFamily.Variant.WALL, (generator, output, input) -> generator.getWallRecipe(RecipeCategory.DECORATIONS, output, Ingredient.ofItem(input))).build();
/*     */   }
/*     */   
/*     */   protected RecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) {
/*  90 */     this.registries = registries;
/*  91 */     this.itemLookup = (RegistryEntryLookup<Item>)registries.getOrThrow(RegistryKeys.ITEM);
/*  92 */     this.exporter = exporter;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void generateFamilies(FeatureSet enabledFeatures) {
/*  98 */     BlockFamilies.getFamilies().filter(BlockFamily::shouldGenerateRecipes).forEach(family -> generateFamily(family, featureSet));
/*     */   }
/*     */   
/*     */   public void offerSingleOutputShapelessRecipe(ItemConvertible output, ItemConvertible input, @Nullable String group) {
/* 102 */     offerShapelessRecipe(output, input, group, 1);
/*     */   }
/*     */   
/*     */   public void offerShapelessRecipe(ItemConvertible output, ItemConvertible input, @Nullable String group, int outputCount) {
/* 106 */     createShapeless(RecipeCategory.MISC, output, outputCount)
/* 107 */       .input(input)
/* 108 */       .group(group)
/* 109 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 110 */       .offerTo(this.exporter, convertBetween(output, input));
/*     */   }
/*     */   
/*     */   public void offerSmelting(List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group) {
/* 114 */     offerMultipleOptions(RecipeSerializer.SMELTING, net.minecraft.recipe.SmeltingRecipe::new, inputs, category, output, experience, cookingTime, group, "_from_smelting");
/*     */   }
/*     */   
/*     */   public void offerBlasting(List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group) {
/* 118 */     offerMultipleOptions(RecipeSerializer.BLASTING, net.minecraft.recipe.BlastingRecipe::new, inputs, category, output, experience, cookingTime, group, "_from_blasting");
/*     */   }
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
/*     */   public final <T extends AbstractCookingRecipe> void offerMultipleOptions(RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory, List<ItemConvertible> inputs, RecipeCategory category, ItemConvertible output, float experience, int cookingTime, String group, String suffix) {
/* 132 */     for (ItemConvertible itemConvertible : inputs) {
/* 133 */       CookingRecipeJsonBuilder.<T>create(Ingredient.ofItem(itemConvertible), category, output, experience, cookingTime, serializer, recipeFactory)
/* 134 */         .group(group)
/* 135 */         .criterion(hasItem(itemConvertible), conditionsFromItem(itemConvertible))
/* 136 */         .offerTo(this.exporter, getItemPath(output) + getItemPath(output) + "_" + suffix);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void offerNetheriteUpgradeRecipe(Item input, RecipeCategory category, Item result) {
/* 142 */     SmithingTransformRecipeJsonBuilder.create(Ingredient.ofItem((ItemConvertible)Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.ofItem((ItemConvertible)input), ingredientFromTag(ItemTags.NETHERITE_TOOL_MATERIALS), category, result)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 148 */       .criterion("has_netherite_ingot", conditionsFromTag(ItemTags.NETHERITE_TOOL_MATERIALS))
/* 149 */       .offerTo(this.exporter, getItemPath((ItemConvertible)result) + "_smithing");
/*     */   }
/*     */   
/*     */   public void offerSmithingTrimRecipe(Item input, RegistryKey<ArmorTrimPattern> pattern, RegistryKey<Recipe<?>> recipeKey) {
/* 153 */     RegistryEntry.Reference<ArmorTrimPattern> reference = this.registries.getOrThrow(RegistryKeys.TRIM_PATTERN).getOrThrow(pattern);
/*     */     
/* 155 */     SmithingTrimRecipeJsonBuilder.create(Ingredient.ofItem((ItemConvertible)input), ingredientFromTag(ItemTags.TRIMMABLE_ARMOR), ingredientFromTag(ItemTags.TRIM_MATERIALS), (RegistryEntry<ArmorTrimPattern>)reference, RecipeCategory.MISC)
/*     */       
/* 157 */       .criterion("has_smithing_trim_template", conditionsFromItem((ItemConvertible)input))
/* 158 */       .offerTo(this.exporter, recipeKey);
/*     */   }
/*     */   
/*     */   public void offer2x2CompactingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 162 */     createShaped(category, output, 1)
/* 163 */       .input(Character.valueOf('#'), input)
/* 164 */       .pattern("##")
/* 165 */       .pattern("##")
/* 166 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 167 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerCompactingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input, String criterionName) {
/* 171 */     createShapeless(category, output).input(input, 9).criterion(criterionName, conditionsFromItem(input)).offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerCompactingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 175 */     offerCompactingRecipe(category, output, input, hasItem(input));
/*     */   }
/*     */   
/*     */   public void offerPlanksRecipe2(ItemConvertible output, TagKey<Item> logTag, int count) {
/* 179 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, output, count)
/* 180 */       .input(logTag)
/* 181 */       .group("planks")
/* 182 */       .criterion("has_log", conditionsFromTag(logTag))
/* 183 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerPlanksRecipe(ItemConvertible output, TagKey<Item> logTag, int count) {
/* 187 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, output, count)
/* 188 */       .input(logTag)
/* 189 */       .group("planks")
/* 190 */       .criterion("has_logs", conditionsFromTag(logTag))
/* 191 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerBarkBlockRecipe(ItemConvertible output, ItemConvertible input) {
/* 195 */     createShaped(RecipeCategory.BUILDING_BLOCKS, output, 3)
/* 196 */       .input(Character.valueOf('#'), input)
/* 197 */       .pattern("##")
/* 198 */       .pattern("##")
/* 199 */       .group("bark")
/* 200 */       .criterion("has_log", conditionsFromItem(input))
/* 201 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerBoatRecipe(ItemConvertible output, ItemConvertible input) {
/* 205 */     createShaped(RecipeCategory.TRANSPORTATION, output)
/* 206 */       .input(Character.valueOf('#'), input)
/* 207 */       .pattern("# #")
/* 208 */       .pattern("###")
/* 209 */       .group("boat")
/* 210 */       .criterion("in_water", requireEnteringFluid(Blocks.WATER))
/* 211 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerChestBoatRecipe(ItemConvertible output, ItemConvertible input) {
/* 215 */     createShapeless(RecipeCategory.TRANSPORTATION, output)
/* 216 */       .input((ItemConvertible)Blocks.CHEST)
/* 217 */       .input(input)
/* 218 */       .group("chest_boat")
/* 219 */       .criterion("has_boat", conditionsFromTag(ItemTags.BOATS))
/* 220 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public final CraftingRecipeJsonBuilder createButtonRecipe(ItemConvertible output, Ingredient input) {
/* 224 */     return createShapeless(RecipeCategory.REDSTONE, output).input(input);
/*     */   }
/*     */   
/*     */   public CraftingRecipeJsonBuilder createDoorRecipe(ItemConvertible output, Ingredient input) {
/* 228 */     return createShaped(RecipeCategory.REDSTONE, output, 3).input(Character.valueOf('#'), input).pattern("##").pattern("##").pattern("##");
/*     */   }
/*     */   
/*     */   public final CraftingRecipeJsonBuilder createFenceRecipe(ItemConvertible output, Ingredient input) {
/* 232 */     int i = (output == Blocks.NETHER_BRICK_FENCE) ? 6 : 3;
/* 233 */     Item item = (output == Blocks.NETHER_BRICK_FENCE) ? Items.NETHER_BRICK : Items.STICK;
/* 234 */     return createShaped(RecipeCategory.DECORATIONS, output, i).input(Character.valueOf('W'), input).input(Character.valueOf('#'), (ItemConvertible)item).pattern("W#W").pattern("W#W");
/*     */   }
/*     */   
/*     */   public final CraftingRecipeJsonBuilder createFenceGateRecipe(ItemConvertible output, Ingredient input) {
/* 238 */     return createShaped(RecipeCategory.REDSTONE, output).input(Character.valueOf('#'), (ItemConvertible)Items.STICK).input(Character.valueOf('W'), input).pattern("#W#").pattern("#W#");
/*     */   }
/*     */   
/*     */   public void offerPressurePlateRecipe(ItemConvertible output, ItemConvertible input) {
/* 242 */     createPressurePlateRecipe(RecipeCategory.REDSTONE, output, Ingredient.ofItem(input))
/* 243 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 244 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public final CraftingRecipeJsonBuilder createPressurePlateRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) {
/* 248 */     return createShaped(category, output).input(Character.valueOf('#'), input).pattern("##");
/*     */   }
/*     */   
/*     */   public void offerSlabRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 252 */     createSlabRecipe(category, output, Ingredient.ofItem(input)).criterion(hasItem(input), conditionsFromItem(input)).offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public CraftingRecipeJsonBuilder createSlabRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) {
/* 256 */     return createShaped(category, output, 6).input(Character.valueOf('#'), input).pattern("###");
/*     */   }
/*     */   
/*     */   public CraftingRecipeJsonBuilder createStairsRecipe(ItemConvertible output, Ingredient input) {
/* 260 */     return createShaped(RecipeCategory.BUILDING_BLOCKS, output, 4).input(Character.valueOf('#'), input).pattern("#  ").pattern("## ").pattern("###");
/*     */   }
/*     */   
/*     */   public CraftingRecipeJsonBuilder createTrapdoorRecipe(ItemConvertible output, Ingredient input) {
/* 264 */     return createShaped(RecipeCategory.REDSTONE, output, 2).input(Character.valueOf('#'), input).pattern("###").pattern("###");
/*     */   }
/*     */   
/*     */   public final CraftingRecipeJsonBuilder createSignRecipe(ItemConvertible output, Ingredient input) {
/* 268 */     return createShaped(RecipeCategory.DECORATIONS, output, 3)
/* 269 */       .group("sign")
/* 270 */       .input(Character.valueOf('#'), input)
/* 271 */       .input(Character.valueOf('X'), (ItemConvertible)Items.STICK)
/* 272 */       .pattern("###")
/* 273 */       .pattern("###")
/* 274 */       .pattern(" X ");
/*     */   }
/*     */   
/*     */   public void offerHangingSignRecipe(ItemConvertible output, ItemConvertible input) {
/* 278 */     createShaped(RecipeCategory.DECORATIONS, output, 6)
/* 279 */       .group("hanging_sign")
/* 280 */       .input(Character.valueOf('#'), input)
/* 281 */       .input(Character.valueOf('X'), (ItemConvertible)Items.CHAIN)
/* 282 */       .pattern("X X")
/* 283 */       .pattern("###")
/* 284 */       .pattern("###")
/* 285 */       .criterion("has_stripped_logs", conditionsFromItem(input))
/* 286 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerDyeableRecipes(List<Item> dyes, List<Item> dyeables, String group, RecipeCategory category) {
/* 290 */     offerDyeablesRecipes(dyes, dyeables, null, group, category);
/*     */   }
/*     */   
/*     */   public void offerDyeablesRecipes(List<Item> dyes, List<Item> dyeables, @Nullable Item undyed, String group, RecipeCategory category) {
/* 294 */     for (int i = 0; i < dyes.size(); i++) {
/* 295 */       Item item = dyes.get(i);
/* 296 */       Item item2 = dyeables.get(i);
/* 297 */       Stream<Item> stream = dyeables.stream().filter(item -> !item.equals(item2));
/* 298 */       if (undyed != null) {
/* 299 */         stream = Stream.concat(stream, Stream.of(undyed));
/*     */       }
/*     */       
/* 302 */       createShapeless(category, (ItemConvertible)item2)
/* 303 */         .input((ItemConvertible)item)
/* 304 */         .input(Ingredient.ofItems(stream))
/* 305 */         .group(group)
/* 306 */         .criterion("has_needed_dye", conditionsFromItem((ItemConvertible)item))
/* 307 */         .offerTo(this.exporter, "dye_" + getItemPath((ItemConvertible)item2));
/*     */     } 
/*     */   }
/*     */   
/*     */   public void offerCarpetRecipe(ItemConvertible output, ItemConvertible input) {
/* 312 */     createShaped(RecipeCategory.DECORATIONS, output, 3)
/* 313 */       .input(Character.valueOf('#'), input)
/* 314 */       .pattern("##")
/* 315 */       .group("carpet")
/* 316 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 317 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerBedRecipe(ItemConvertible output, ItemConvertible inputWool) {
/* 321 */     createShaped(RecipeCategory.DECORATIONS, output)
/* 322 */       .input(Character.valueOf('#'), inputWool)
/* 323 */       .input(Character.valueOf('X'), ItemTags.PLANKS)
/* 324 */       .pattern("###")
/* 325 */       .pattern("XXX")
/* 326 */       .group("bed")
/* 327 */       .criterion(hasItem(inputWool), conditionsFromItem(inputWool))
/* 328 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerBannerRecipe(ItemConvertible output, ItemConvertible inputWool) {
/* 332 */     createShaped(RecipeCategory.DECORATIONS, output)
/* 333 */       .input(Character.valueOf('#'), inputWool)
/* 334 */       .input(Character.valueOf('|'), (ItemConvertible)Items.STICK)
/* 335 */       .pattern("###")
/* 336 */       .pattern("###")
/* 337 */       .pattern(" | ")
/* 338 */       .group("banner")
/* 339 */       .criterion(hasItem(inputWool), conditionsFromItem(inputWool))
/* 340 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerStainedGlassDyeingRecipe(ItemConvertible output, ItemConvertible input) {
/* 344 */     createShaped(RecipeCategory.BUILDING_BLOCKS, output, 8)
/* 345 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.GLASS)
/* 346 */       .input(Character.valueOf('X'), input)
/* 347 */       .pattern("###")
/* 348 */       .pattern("#X#")
/* 349 */       .pattern("###")
/* 350 */       .group("stained_glass")
/* 351 */       .criterion("has_glass", conditionsFromItem((ItemConvertible)Blocks.GLASS))
/* 352 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerDriedGhast(ItemConvertible output) {
/* 356 */     createShaped(RecipeCategory.BUILDING_BLOCKS, output, 1)
/* 357 */       .input(Character.valueOf('#'), (ItemConvertible)Items.GHAST_TEAR)
/* 358 */       .input(Character.valueOf('X'), (ItemConvertible)Items.SOUL_SAND)
/* 359 */       .pattern("###")
/* 360 */       .pattern("#X#")
/* 361 */       .pattern("###")
/* 362 */       .group("dry_ghast")
/* 363 */       .criterion(hasItem((ItemConvertible)Items.GHAST_TEAR), conditionsFromItem((ItemConvertible)Items.GHAST_TEAR))
/* 364 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerHarness(ItemConvertible output, ItemConvertible wool) {
/* 368 */     createShaped(RecipeCategory.COMBAT, output)
/* 369 */       .input(Character.valueOf('#'), wool)
/* 370 */       .input(Character.valueOf('G'), (ItemConvertible)Items.GLASS)
/* 371 */       .input(Character.valueOf('L'), (ItemConvertible)Items.LEATHER)
/* 372 */       .pattern("LLL")
/* 373 */       .pattern("G#G")
/* 374 */       .group("harness")
/* 375 */       .criterion("has_dried_ghast", conditionsFromItem((ItemConvertible)Blocks.DRIED_GHAST))
/* 376 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerStainedGlassPaneRecipe(ItemConvertible output, ItemConvertible input) {
/* 380 */     createShaped(RecipeCategory.DECORATIONS, output, 16)
/* 381 */       .input(Character.valueOf('#'), input)
/* 382 */       .pattern("###")
/* 383 */       .pattern("###")
/* 384 */       .group("stained_glass_pane")
/* 385 */       .criterion("has_glass", conditionsFromItem(input))
/* 386 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerStainedGlassPaneDyeingRecipe(ItemConvertible output, ItemConvertible inputDye) {
/* 390 */     createShaped(RecipeCategory.DECORATIONS, output, 8)
/* 391 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.GLASS_PANE)
/* 392 */       .input(Character.valueOf('$'), inputDye)
/* 393 */       .pattern("###")
/* 394 */       .pattern("#$#")
/* 395 */       .pattern("###")
/* 396 */       .group("stained_glass_pane")
/* 397 */       .criterion("has_glass_pane", conditionsFromItem((ItemConvertible)Blocks.GLASS_PANE))
/* 398 */       .criterion(hasItem(inputDye), conditionsFromItem(inputDye))
/* 399 */       .offerTo(this.exporter, convertBetween(output, (ItemConvertible)Blocks.GLASS_PANE));
/*     */   }
/*     */   
/*     */   public void offerTerracottaDyeingRecipe(ItemConvertible output, ItemConvertible input) {
/* 403 */     createShaped(RecipeCategory.BUILDING_BLOCKS, output, 8)
/* 404 */       .input(Character.valueOf('#'), (ItemConvertible)Blocks.TERRACOTTA)
/* 405 */       .input(Character.valueOf('X'), input)
/* 406 */       .pattern("###")
/* 407 */       .pattern("#X#")
/* 408 */       .pattern("###")
/* 409 */       .group("stained_terracotta")
/* 410 */       .criterion("has_terracotta", conditionsFromItem((ItemConvertible)Blocks.TERRACOTTA))
/* 411 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerConcretePowderDyeingRecipe(ItemConvertible output, ItemConvertible input) {
/* 415 */     createShapeless(RecipeCategory.BUILDING_BLOCKS, output, 8)
/* 416 */       .input(input)
/* 417 */       .input((ItemConvertible)Blocks.SAND, 4)
/* 418 */       .input((ItemConvertible)Blocks.GRAVEL, 4)
/* 419 */       .group("concrete_powder")
/* 420 */       .criterion("has_sand", conditionsFromItem((ItemConvertible)Blocks.SAND))
/* 421 */       .criterion("has_gravel", conditionsFromItem((ItemConvertible)Blocks.GRAVEL))
/* 422 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerCandleDyeingRecipe(ItemConvertible output, ItemConvertible input) {
/* 426 */     createShapeless(RecipeCategory.DECORATIONS, output)
/* 427 */       .input((ItemConvertible)Blocks.CANDLE)
/* 428 */       .input(input)
/* 429 */       .group("dyed_candle")
/* 430 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 431 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerWallRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 435 */     getWallRecipe(category, output, Ingredient.ofItem(input)).criterion(hasItem(input), conditionsFromItem(input)).offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public final CraftingRecipeJsonBuilder getWallRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) {
/* 439 */     return createShaped(category, output, 6).input(Character.valueOf('#'), input).pattern("###").pattern("###");
/*     */   }
/*     */   
/*     */   public void offerPolishedStoneRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 443 */     createCondensingRecipe(category, output, Ingredient.ofItem(input)).criterion(hasItem(input), conditionsFromItem(input)).offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public final CraftingRecipeJsonBuilder createCondensingRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) {
/* 447 */     return createShaped(category, output, 4).input(Character.valueOf('S'), input).pattern("SS").pattern("SS");
/*     */   }
/*     */   
/*     */   public void offerCutCopperRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 451 */     createCutCopperRecipe(category, output, Ingredient.ofItem(input)).criterion(hasItem(input), conditionsFromItem(input)).offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public final ShapedRecipeJsonBuilder createCutCopperRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) {
/* 455 */     return createShaped(category, output, 4).input(Character.valueOf('#'), input).pattern("##").pattern("##");
/*     */   }
/*     */   
/*     */   public void offerChiseledBlockRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 459 */     createChiseledBlockRecipe(category, output, Ingredient.ofItem(input)).criterion(hasItem(input), conditionsFromItem(input)).offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerMosaicRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 463 */     createShaped(category, output)
/* 464 */       .input(Character.valueOf('#'), input)
/* 465 */       .pattern("#")
/* 466 */       .pattern("#")
/* 467 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 468 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder createChiseledBlockRecipe(RecipeCategory category, ItemConvertible output, Ingredient input) {
/* 472 */     return createShaped(category, output).input(Character.valueOf('#'), input).pattern("#").pattern("#");
/*     */   }
/*     */   
/*     */   public void offerStonecuttingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input) {
/* 476 */     offerStonecuttingRecipe(category, output, input, 1);
/*     */   }
/*     */   
/*     */   public void offerStonecuttingRecipe(RecipeCategory category, ItemConvertible output, ItemConvertible input, int count) {
/* 480 */     StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItem(input), category, output, count)
/* 481 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 482 */       .offerTo(this.exporter, convertBetween(output, input) + "_stonecutting");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void offerCrackingRecipe(ItemConvertible output, ItemConvertible input) {
/* 489 */     CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItem(input), RecipeCategory.BUILDING_BLOCKS, output, 0.1F, 200)
/* 490 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 491 */       .offerTo(this.exporter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void offerReversibleCompactingRecipes(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem) {
/* 503 */     offerReversibleCompactingRecipes(reverseCategory, baseItem, compactingCategory, compactItem, getRecipeName(compactItem), null, getRecipeName(baseItem), null);
/*     */   }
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
/*     */   public void offerReversibleCompactingRecipesWithCompactingRecipeGroup(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem, String compactingId, String compactingGroup) {
/* 516 */     offerReversibleCompactingRecipes(reverseCategory, baseItem, compactingCategory, compactItem, compactingId, compactingGroup, getRecipeName(baseItem), null);
/*     */   }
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
/*     */   public void offerReversibleCompactingRecipesWithReverseRecipeGroup(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem, String reverseId, String reverseGroup) {
/* 529 */     offerReversibleCompactingRecipes(reverseCategory, baseItem, compactingCategory, compactItem, getRecipeName(compactItem), null, reverseId, reverseGroup);
/*     */   }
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
/*     */   public final void offerReversibleCompactingRecipes(RecipeCategory reverseCategory, ItemConvertible baseItem, RecipeCategory compactingCategory, ItemConvertible compactItem, String compactingId, @Nullable String compactingGroup, String reverseId, @Nullable String reverseGroup) {
/* 542 */     createShapeless(reverseCategory, baseItem, 9)
/* 543 */       .input(compactItem)
/* 544 */       .group(reverseGroup)
/* 545 */       .criterion(hasItem(compactItem), conditionsFromItem(compactItem))
/* 546 */       .offerTo(this.exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(reverseId)));
/* 547 */     createShaped(compactingCategory, compactItem)
/* 548 */       .input(Character.valueOf('#'), baseItem)
/* 549 */       .pattern("###")
/* 550 */       .pattern("###")
/* 551 */       .pattern("###")
/* 552 */       .group(compactingGroup)
/* 553 */       .criterion(hasItem(baseItem), conditionsFromItem(baseItem))
/* 554 */       .offerTo(this.exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(compactingId)));
/*     */   }
/*     */   
/*     */   public void offerSmithingTemplateCopyingRecipe(ItemConvertible template, ItemConvertible resource) {
/* 558 */     createShaped(RecipeCategory.MISC, template, 2)
/* 559 */       .input(Character.valueOf('#'), (ItemConvertible)Items.DIAMOND)
/* 560 */       .input(Character.valueOf('C'), resource)
/* 561 */       .input(Character.valueOf('S'), template)
/* 562 */       .pattern("#S#")
/* 563 */       .pattern("#C#")
/* 564 */       .pattern("###")
/* 565 */       .criterion(hasItem(template), conditionsFromItem(template))
/* 566 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerSmithingTemplateCopyingRecipe(ItemConvertible template, Ingredient resource) {
/* 570 */     createShaped(RecipeCategory.MISC, template, 2)
/* 571 */       .input(Character.valueOf('#'), (ItemConvertible)Items.DIAMOND)
/* 572 */       .input(Character.valueOf('C'), resource)
/* 573 */       .input(Character.valueOf('S'), template)
/* 574 */       .pattern("#S#")
/* 575 */       .pattern("#C#")
/* 576 */       .pattern("###")
/* 577 */       .criterion(hasItem(template), conditionsFromItem(template))
/* 578 */       .offerTo(this.exporter);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T extends AbstractCookingRecipe> void generateCookingRecipes(String cooker, RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory, int cookingTime) {
/* 584 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.BEEF, (ItemConvertible)Items.COOKED_BEEF, 0.35F);
/* 585 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.CHICKEN, (ItemConvertible)Items.COOKED_CHICKEN, 0.35F);
/* 586 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.COD, (ItemConvertible)Items.COOKED_COD, 0.35F);
/* 587 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.KELP, (ItemConvertible)Items.DRIED_KELP, 0.1F);
/* 588 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.SALMON, (ItemConvertible)Items.COOKED_SALMON, 0.35F);
/* 589 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.MUTTON, (ItemConvertible)Items.COOKED_MUTTON, 0.35F);
/* 590 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.PORKCHOP, (ItemConvertible)Items.COOKED_PORKCHOP, 0.35F);
/* 591 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.POTATO, (ItemConvertible)Items.BAKED_POTATO, 0.35F);
/* 592 */     offerFoodCookingRecipe(cooker, serializer, recipeFactory, cookingTime, (ItemConvertible)Items.RABBIT, (ItemConvertible)Items.COOKED_RABBIT, 0.35F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final <T extends AbstractCookingRecipe> void offerFoodCookingRecipe(String cooker, RecipeSerializer<T> serializer, AbstractCookingRecipe.RecipeFactory<T> recipeFactory, int cookingTime, ItemConvertible input, ItemConvertible output, float experience) {
/* 604 */     CookingRecipeJsonBuilder.<T>create(Ingredient.ofItem(input), RecipeCategory.FOOD, output, experience, cookingTime, serializer, recipeFactory)
/* 605 */       .criterion(hasItem(input), conditionsFromItem(input))
/* 606 */       .offerTo(this.exporter, getItemPath(output) + "_from_" + getItemPath(output));
/*     */   }
/*     */   
/*     */   public void offerWaxingRecipes(FeatureSet enabledFeatures) {
/* 610 */     ((BiMap)HoneycombItem.UNWAXED_TO_WAXED_BLOCKS.get()).forEach((unwaxed, waxed) -> {
/*     */           if (!waxed.getRequiredFeatures().isSubsetOf(featureSet)) {
/*     */             return;
/*     */           }
/*     */           createShapeless(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)waxed).input((ItemConvertible)unwaxed).input((ItemConvertible)Items.HONEYCOMB).group(getItemPath((ItemConvertible)waxed)).criterion(hasItem((ItemConvertible)unwaxed), conditionsFromItem((ItemConvertible)unwaxed)).offerTo(this.exporter, convertBetween((ItemConvertible)waxed, (ItemConvertible)Items.HONEYCOMB));
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void offerGrateRecipe(Block output, Block input) {
/* 626 */     createShaped(RecipeCategory.BUILDING_BLOCKS, (ItemConvertible)output, 4)
/* 627 */       .input(Character.valueOf('M'), (ItemConvertible)input)
/* 628 */       .pattern(" M ")
/* 629 */       .pattern("M M")
/* 630 */       .pattern(" M ")
/* 631 */       .criterion(hasItem((ItemConvertible)input), conditionsFromItem((ItemConvertible)input))
/* 632 */       .offerTo(this.exporter);
/*     */   }
/*     */   
/*     */   public void offerBulbRecipe(Block output, Block input) {
/* 636 */     createShaped(RecipeCategory.REDSTONE, (ItemConvertible)output, 4)
/* 637 */       .input(Character.valueOf('C'), (ItemConvertible)input)
/* 638 */       .input(Character.valueOf('R'), (ItemConvertible)Items.REDSTONE)
/* 639 */       .input(Character.valueOf('B'), (ItemConvertible)Items.BLAZE_ROD)
/* 640 */       .pattern(" C ")
/* 641 */       .pattern("CBC")
/* 642 */       .pattern(" R ")
/* 643 */       .criterion(hasItem((ItemConvertible)input), conditionsFromItem((ItemConvertible)input))
/* 644 */       .offerTo(this.exporter);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void offerSuspiciousStewRecipe(Item input, SuspiciousStewIngredient stewIngredient) {
/* 651 */     ItemStack itemStack = new ItemStack((RegistryEntry)Items.SUSPICIOUS_STEW.getRegistryEntry(), 1, ComponentChanges.builder().add(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS, stewIngredient.getStewEffects()).build());
/*     */     
/* 653 */     createShapeless(RecipeCategory.FOOD, itemStack)
/* 654 */       .input((ItemConvertible)Items.BOWL)
/* 655 */       .input((ItemConvertible)Items.BROWN_MUSHROOM)
/* 656 */       .input((ItemConvertible)Items.RED_MUSHROOM)
/* 657 */       .input((ItemConvertible)input)
/* 658 */       .group("suspicious_stew")
/* 659 */       .criterion(hasItem((ItemConvertible)input), conditionsFromItem((ItemConvertible)input))
/* 660 */       .offerTo(this.exporter, getItemPath((ItemConvertible)itemStack.getItem()) + "_from_" + getItemPath((ItemConvertible)itemStack.getItem()));
/*     */   }
/*     */   
/*     */   public void generateFamily(BlockFamily family, FeatureSet enabledFeatures) {
/* 664 */     family.getVariants().forEach((variant, block) -> {
/*     */           if (!block.getRequiredFeatures().isSubsetOf(featureSet)) {
/*     */             return;
/*     */           }
/*     */           BlockFamilyRecipeFactory blockFamilyRecipeFactory = VARIANT_FACTORIES.get(variant);
/*     */           Block block1 = getVariantRecipeInput(blockFamily, variant);
/*     */           if (blockFamilyRecipeFactory != null) {
/*     */             CraftingRecipeJsonBuilder craftingRecipeJsonBuilder = blockFamilyRecipeFactory.create(this, (ItemConvertible)block, (ItemConvertible)block1);
/*     */             blockFamily.getGroup().ifPresent(());
/*     */             craftingRecipeJsonBuilder.criterion(blockFamily.getUnlockCriterionName().orElseGet(()), conditionsFromItem((ItemConvertible)block1));
/*     */             craftingRecipeJsonBuilder.offerTo(this.exporter);
/*     */           } 
/*     */           if (variant == BlockFamily.Variant.CRACKED) {
/*     */             offerCrackingRecipe((ItemConvertible)block, (ItemConvertible)block1);
/*     */           }
/*     */         });
/*     */   }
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
/*     */   
/*     */   public final Block getVariantRecipeInput(BlockFamily family, BlockFamily.Variant variant) {
/* 696 */     if (variant == BlockFamily.Variant.CHISELED) {
/* 697 */       if (!family.getVariants().containsKey(BlockFamily.Variant.SLAB)) {
/* 698 */         throw new IllegalStateException("Slab is not defined for the family.");
/*     */       }
/* 700 */       return family.getVariant(BlockFamily.Variant.SLAB);
/*     */     } 
/*     */     
/* 703 */     return family.getBaseBlock();
/*     */   }
/*     */ 
/*     */   
/*     */   public static AdvancementCriterion<EnterBlockCriterion.Conditions> requireEnteringFluid(Block block) {
/* 708 */     return Criteria.ENTER_BLOCK.create((CriterionConditions)new EnterBlockCriterion.Conditions(Optional.empty(), Optional.of(block.getRegistryEntry()), Optional.empty()));
/*     */   }
/*     */   
/*     */   public final AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromItem(NumberRange.IntRange count, ItemConvertible item) {
/* 712 */     return conditionsFromPredicates(new ItemPredicate.Builder[] { ItemPredicate.Builder.create().items(this.itemLookup, new ItemConvertible[] { item }).count(count) });
/*     */   }
/*     */   
/*     */   public AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromItem(ItemConvertible item) {
/* 716 */     return conditionsFromPredicates(new ItemPredicate.Builder[] { ItemPredicate.Builder.create().items(this.itemLookup, new ItemConvertible[] { item }) });
/*     */   }
/*     */   
/*     */   public AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromTag(TagKey<Item> tag) {
/* 720 */     return conditionsFromPredicates(new ItemPredicate.Builder[] { ItemPredicate.Builder.create().tag(this.itemLookup, tag) });
/*     */   }
/*     */   
/*     */   public static AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromPredicates(ItemPredicate.Builder... predicates) {
/* 724 */     return conditionsFromItemPredicates((ItemPredicate[])Arrays.<ItemPredicate.Builder>stream(predicates).map(ItemPredicate.Builder::build).toArray(i -> new ItemPredicate[i]));
/*     */   }
/*     */   
/*     */   public static AdvancementCriterion<InventoryChangedCriterion.Conditions> conditionsFromItemPredicates(ItemPredicate... predicates) {
/* 728 */     return Criteria.INVENTORY_CHANGED.create((CriterionConditions)new InventoryChangedCriterion.Conditions(Optional.empty(), InventoryChangedCriterion.Conditions.Slots.ANY, List.of(predicates)));
/*     */   }
/*     */ 
/*     */   
/*     */   public static String hasItem(ItemConvertible item) {
/* 733 */     return "has_" + getItemPath(item);
/*     */   }
/*     */   
/*     */   public static String getItemPath(ItemConvertible item) {
/* 737 */     return Registries.ITEM.getId(item.asItem()).getPath();
/*     */   }
/*     */   
/*     */   public static String getRecipeName(ItemConvertible item) {
/* 741 */     return getItemPath(item);
/*     */   }
/*     */   
/*     */   public static String convertBetween(ItemConvertible to, ItemConvertible from) {
/* 745 */     return getItemPath(to) + "_from_" + getItemPath(to);
/*     */   }
/*     */   
/*     */   public static String getSmeltingItemPath(ItemConvertible item) {
/* 749 */     return getItemPath(item) + "_from_smelting";
/*     */   }
/*     */   
/*     */   public static String getBlastingItemPath(ItemConvertible item) {
/* 753 */     return getItemPath(item) + "_from_blasting";
/*     */   }
/*     */   
/*     */   public Ingredient ingredientFromTag(TagKey<Item> tag) {
/* 757 */     return Ingredient.ofTag((RegistryEntryList)this.itemLookup.getOrThrow(tag));
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder createShaped(RecipeCategory category, ItemConvertible output) {
/* 761 */     return ShapedRecipeJsonBuilder.create(this.itemLookup, category, output);
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder createShaped(RecipeCategory category, ItemConvertible output, int count) {
/* 765 */     return ShapedRecipeJsonBuilder.create(this.itemLookup, category, output, count);
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemStack output) {
/* 769 */     return ShapelessRecipeJsonBuilder.create(this.itemLookup, category, output);
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemConvertible output) {
/* 773 */     return ShapelessRecipeJsonBuilder.create(this.itemLookup, category, output);
/*     */   }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface BlockFamilyRecipeFactory
/*     */   {
/*     */     CraftingRecipeJsonBuilder create(RecipeGenerator param1RecipeGenerator, ItemConvertible param1ItemConvertible1, ItemConvertible param1ItemConvertible2);
/*     */   }
/*     */   
/*     */   public static abstract class RecipeProvider
/*     */     implements DataProvider
/*     */   {
/*     */     private final DataOutput output;
/*     */     private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*     */     
/*     */     protected RecipeProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 790 */       this.output = output;
/* 791 */       this.registriesFuture = registriesFuture;
/*     */     }
/*     */     
/*     */     public CompletableFuture<?> run(DataWriter writer)
/*     */     {
/* 796 */       return this.registriesFuture.thenCompose(registries -> {
/*     */             DataOutput.PathResolver pathResolver = this.output.getResolver(RegistryKeys.RECIPE);
/*     */             
/*     */             DataOutput.PathResolver pathResolver2 = this.output.getResolver(RegistryKeys.ADVANCEMENT);
/*     */             Set<RegistryKey<Recipe<?>>> set = Sets.newHashSet();
/*     */             List<CompletableFuture<?>> list = new ArrayList<>();
/*     */             RecipeExporter recipeExporter = new RecipeExporter(this, set, list, dataWriter, registries, pathResolver, pathResolver2)
/*     */               {
/*     */                 public void accept(RegistryKey<Recipe<?>> key, Recipe<?> recipe, @Nullable AdvancementEntry advancement)
/*     */                 {
/* 806 */                   if (!this.field_53725.add(key)) {
/* 807 */                     throw new IllegalStateException("Duplicate recipe " + String.valueOf(key.getValue()));
/*     */                   }
/* 809 */                   addRecipe(key, recipe);
/* 810 */                   if (advancement != null) {
/* 811 */                     addRecipeAdvancement(advancement);
/*     */                   }
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/*     */                 public Advancement.Builder getAdvancementBuilder() {
/* 818 */                   return Advancement.Builder.createUntelemetered().parent(CraftingRecipeJsonBuilder.ROOT);
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void addRootAdvancement() {
/* 823 */                   AdvancementEntry advancementEntry = Advancement.Builder.createUntelemetered().criterion("impossible", Criteria.IMPOSSIBLE.create((CriterionConditions)new ImpossibleCriterion.Conditions())).build(CraftingRecipeJsonBuilder.ROOT);
/*     */ 
/*     */                   
/* 826 */                   addRecipeAdvancement(advancementEntry);
/*     */                 }
/*     */                 
/*     */                 private void addRecipe(RegistryKey<Recipe<?>> key, Recipe<?> recipe) {
/* 830 */                   this.field_53726.add(DataProvider.writeCodecToPath(this.field_53727, this.registries, Recipe.CODEC, recipe, this.recipePathResolver.resolveJson(key.getValue())));
/*     */                 }
/*     */                 
/*     */                 private void addRecipeAdvancement(AdvancementEntry advancementEntry) {
/* 834 */                   this.field_53726.add(DataProvider.writeCodecToPath(this.field_53727, this.registries, Advancement.CODEC, advancementEntry.value(), this.recipeAdvancementPathResolver.resolveJson(advancementEntry.id()))); } }; getRecipeGenerator(registries, recipeExporter).generate(); return CompletableFuture.allOf((CompletableFuture<?>[])list.toArray(())); }); } protected abstract RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup param1WrapperLookup, RecipeExporter param1RecipeExporter); } class null implements RecipeExporter { null(RecipeGenerator.RecipeProvider recipeProvider, Set set, List list, DataWriter dataWriter, RegistryWrapper.WrapperLookup wrapperLookup, DataOutput.PathResolver pathResolver, DataOutput.PathResolver pathResolver2) {} private void addRecipeAdvancement(AdvancementEntry advancementEntry) { this.field_53726.add(DataProvider.writeCodecToPath(this.field_53727, this.registries, Advancement.CODEC, advancementEntry.value(), this.recipeAdvancementPathResolver.resolveJson(advancementEntry.id()))); }
/*     */     public void accept(RegistryKey<Recipe<?>> key, Recipe<?> recipe, @Nullable AdvancementEntry advancement) { if (!this.field_53725.add(key))
/*     */         throw new IllegalStateException("Duplicate recipe " + String.valueOf(key.getValue()));  addRecipe(key, recipe); if (advancement != null)
/*     */         addRecipeAdvancement(advancement);  }
/*     */     public Advancement.Builder getAdvancementBuilder() { return Advancement.Builder.createUntelemetered().parent(CraftingRecipeJsonBuilder.ROOT); }
/*     */     public void addRootAdvancement() { AdvancementEntry advancementEntry = Advancement.Builder.createUntelemetered().criterion("impossible", Criteria.IMPOSSIBLE.create((CriterionConditions)new ImpossibleCriterion.Conditions())).build(CraftingRecipeJsonBuilder.ROOT); addRecipeAdvancement(advancementEntry); } private void addRecipe(RegistryKey<Recipe<?>> key, Recipe<?> recipe) { this.field_53726.add(DataProvider.writeCodecToPath(this.field_53727, this.registries, Recipe.CODEC, recipe, this.recipePathResolver.resolveJson(key.getValue()))); } }
/* 840 */    public ShapelessRecipeJsonBuilder createShapeless(RecipeCategory category, ItemConvertible output, int count) { return ShapelessRecipeJsonBuilder.create(this.itemLookup, category, output, count); }
/*     */ 
/*     */   
/*     */   public abstract void generate();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\RecipeGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */