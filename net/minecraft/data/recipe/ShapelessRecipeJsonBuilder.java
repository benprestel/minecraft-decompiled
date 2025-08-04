/*     */ package net.minecraft.data.recipe;
/*     */ 
/*     */ import java.util.ArrayList;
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
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.recipe.ShapelessRecipe;
/*     */ import net.minecraft.recipe.book.RecipeCategory;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ public class ShapelessRecipeJsonBuilder
/*     */   implements CraftingRecipeJsonBuilder
/*     */ {
/*     */   private final RegistryEntryLookup<Item> registryLookup;
/*     */   private final RecipeCategory category;
/*     */   private final ItemStack output;
/*     */   
/*     */   private ShapelessRecipeJsonBuilder(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemStack output) {
/*  35 */     this.inputs = new ArrayList<>(); this.advancementBuilder = new LinkedHashMap<>(); this.registryLookup = registryLookup;
/*  36 */     this.category = category;
/*  37 */     this.output = output;
/*     */   } private final List<Ingredient> inputs; private final Map<String, AdvancementCriterion<?>> advancementBuilder; @Nullable
/*     */   private String group;
/*     */   public static ShapelessRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemStack output) {
/*  41 */     return new ShapelessRecipeJsonBuilder(registryLookup, category, output);
/*     */   }
/*     */   
/*     */   public static ShapelessRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output) {
/*  45 */     return create(registryLookup, category, output, 1);
/*     */   }
/*     */   
/*     */   public static ShapelessRecipeJsonBuilder create(RegistryEntryLookup<Item> registryLookup, RecipeCategory category, ItemConvertible output, int count) {
/*  49 */     return new ShapelessRecipeJsonBuilder(registryLookup, category, output.asItem().getDefaultStack().copyWithCount(count));
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder input(TagKey<Item> tag) {
/*  53 */     return input(Ingredient.ofTag((RegistryEntryList)this.registryLookup.getOrThrow(tag)));
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder input(ItemConvertible item) {
/*  57 */     return input(item, 1);
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder input(ItemConvertible item, int amount) {
/*  61 */     for (int i = 0; i < amount; i++) {
/*  62 */       input(Ingredient.ofItem(item));
/*     */     }
/*     */     
/*  65 */     return this;
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder input(Ingredient ingredient) {
/*  69 */     return input(ingredient, 1);
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder input(Ingredient ingredient, int amount) {
/*  73 */     for (int i = 0; i < amount; i++) {
/*  74 */       this.inputs.add(ingredient);
/*     */     }
/*     */     
/*  77 */     return this;
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) {
/*  81 */     this.advancementBuilder.put(string, advancementCriterion);
/*  82 */     return this;
/*     */   }
/*     */   
/*     */   public ShapelessRecipeJsonBuilder group(@Nullable String string) {
/*  86 */     this.group = string;
/*  87 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Item getOutputItem() {
/*  92 */     return this.output.getItem();
/*     */   }
/*     */ 
/*     */   
/*     */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/*  97 */     validate(recipeKey);
/*     */ 
/*     */ 
/*     */     
/* 101 */     Advancement.Builder builder = exporter.getAdvancementBuilder().criterion("has_the_recipe", RecipeUnlockedCriterion.create(recipeKey)).rewards(AdvancementRewards.Builder.recipe(recipeKey)).criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 102 */     Objects.requireNonNull(builder); this.advancementBuilder.forEach(builder::criterion);
/*     */     
/* 104 */     ShapelessRecipe shapelessRecipe = new ShapelessRecipe(Objects.<String>requireNonNullElse(this.group, ""), CraftingRecipeJsonBuilder.toCraftingCategory(this.category), this.output, this.inputs);
/*     */     
/* 106 */     exporter.accept(recipeKey, (Recipe<?>)shapelessRecipe, builder.build(recipeKey.getValue().withPrefixedPath("recipes/" + this.category.getName() + "/")));
/*     */   }
/*     */   
/*     */   private void validate(RegistryKey<Recipe<?>> recipeKey) {
/* 110 */     if (this.advancementBuilder.isEmpty())
/* 111 */       throw new IllegalStateException("No way of obtaining recipe " + String.valueOf(recipeKey.getValue())); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\ShapelessRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */