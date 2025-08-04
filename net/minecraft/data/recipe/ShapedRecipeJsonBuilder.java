/*     */ package net.minecraft.data.recipe;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementCriterion;
/*     */ import net.minecraft.advancement.AdvancementRequirements;
/*     */ import net.minecraft.advancement.AdvancementRewards;
/*     */ import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.Ingredient;
/*     */ import net.minecraft.recipe.RawShapedRecipe;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.recipe.ShapedRecipe;
/*     */ import net.minecraft.recipe.book.RecipeCategory;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShapedRecipeJsonBuilder
/*     */   implements CraftingRecipeJsonBuilder
/*     */ {
/*     */   private final RegistryEntryLookup<Item> registryLookup;
/*     */   private final RecipeCategory category;
/*     */   private final Item output;
/*     */   private final int count;
/*     */   
/*     */   private ShapedRecipeJsonBuilder(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output, int count) {
/*  40 */     this.pattern = Lists.newArrayList(); this.inputs = Maps.newLinkedHashMap(); this.criteria = new LinkedHashMap<>(); this.showNotification = true; this.registryLookup = registryLookup;
/*  41 */     this.category = category;
/*  42 */     this.output = output.asItem();
/*  43 */     this.count = count;
/*     */   } private final List<String> pattern; private final Map<Character, Ingredient> inputs; private final Map<String, AdvancementCriterion<?>> criteria; @Nullable
/*     */   private String group; private boolean showNotification;
/*     */   public static ShapedRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output) {
/*  47 */     return create(registryLookup, category, output, 1);
/*     */   }
/*     */   
/*     */   public static ShapedRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output, int count) {
/*  51 */     return new ShapedRecipeJsonBuilder(registryLookup, category, output, count);
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder input(Character c, TagKey<Item> tag) {
/*  55 */     return input(c, Ingredient.ofTag((RegistryEntryList)this.registryLookup.getOrThrow(tag)));
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder input(Character c, ItemConvertible item) {
/*  59 */     return input(c, Ingredient.ofItem(item));
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder input(Character c, Ingredient ingredient) {
/*  63 */     if (this.inputs.containsKey(c))
/*  64 */       throw new IllegalArgumentException("Symbol '" + c + "' is already defined!"); 
/*  65 */     if (c.charValue() == ' ') {
/*  66 */       throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
/*     */     }
/*  68 */     this.inputs.put(c, ingredient);
/*  69 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public ShapedRecipeJsonBuilder pattern(String patternStr) {
/*  74 */     if (!this.pattern.isEmpty() && patternStr.length() != ((String)this.pattern.get(0)).length()) {
/*  75 */       throw new IllegalArgumentException("Pattern must be the same width on every line!");
/*     */     }
/*  77 */     this.pattern.add(patternStr);
/*  78 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public ShapedRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) {
/*  83 */     this.criteria.put(string, advancementCriterion);
/*  84 */     return this;
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder group(@Nullable String string) {
/*  88 */     this.group = string;
/*  89 */     return this;
/*     */   }
/*     */   
/*     */   public ShapedRecipeJsonBuilder showNotification(boolean showNotification) {
/*  93 */     this.showNotification = showNotification;
/*  94 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Item getOutputItem() {
/*  99 */     return this.output;
/*     */   }
/*     */ 
/*     */   
/*     */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/* 104 */     RawShapedRecipe rawShapedRecipe = validate(recipeKey);
/*     */ 
/*     */ 
/*     */     
/* 108 */     Advancement.Builder builder = exporter.getAdvancementBuilder().criterion("has_the_recipe", RecipeUnlockedCriterion.create(recipeKey)).rewards(AdvancementRewards.Builder.recipe(recipeKey)).criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 109 */     Objects.requireNonNull(builder); this.criteria.forEach(builder::criterion);
/*     */ 
/*     */     
/* 112 */     ShapedRecipe shapedRecipe = new ShapedRecipe(Objects.<String>requireNonNullElse(this.group, ""), CraftingRecipeJsonBuilder.toCraftingCategory(this.category), rawShapedRecipe, new ItemStack((ItemConvertible)this.output, this.count), this.showNotification);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     exporter.accept(recipeKey, (Recipe<?>)shapedRecipe, builder.build(recipeKey.getValue().withPrefixedPath("recipes/" + this.category.getName() + "/")));
/*     */   }
/*     */   
/*     */   private RawShapedRecipe validate(RegistryKey<Recipe<?>> recipeKey) {
/* 121 */     if (this.criteria.isEmpty()) {
/* 122 */       throw new IllegalStateException("No way of obtaining recipe " + String.valueOf(recipeKey.getValue()));
/*     */     }
/* 124 */     return RawShapedRecipe.create(this.inputs, this.pattern);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\ShapedRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */