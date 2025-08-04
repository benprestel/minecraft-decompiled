/*    */ package net.minecraft.data.recipe;
/*    */ 
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.advancement.Advancement;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.advancement.AdvancementRequirements;
/*    */ import net.minecraft.advancement.AdvancementRewards;
/*    */ import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
/*    */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*    */ import net.minecraft.recipe.Ingredient;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.recipe.SmithingTrimRecipe;
/*    */ import net.minecraft.recipe.book.RecipeCategory;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class SmithingTrimRecipeJsonBuilder
/*    */ {
/*    */   private final RecipeCategory category;
/*    */   private final Ingredient template;
/*    */   private final Ingredient base;
/*    */   private final Ingredient addition;
/*    */   private final RegistryEntry<ArmorTrimPattern> pattern;
/*    */   private final Map<String, AdvancementCriterion<?>> criteria;
/*    */   
/*    */   public SmithingTrimRecipeJsonBuilder(RecipeCategory category, Ingredient template, Ingredient base, Ingredient addition, RegistryEntry<ArmorTrimPattern> pattern) {
/* 29 */     this.criteria = new LinkedHashMap<>(); this.category = category;
/* 30 */     this.template = template;
/* 31 */     this.base = base;
/* 32 */     this.addition = addition;
/* 33 */     this.pattern = pattern;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static SmithingTrimRecipeJsonBuilder create(Ingredient template, Ingredient base, Ingredient addition, RegistryEntry<ArmorTrimPattern> pattern, RecipeCategory category) {
/* 39 */     return new SmithingTrimRecipeJsonBuilder(category, template, base, addition, pattern);
/*    */   }
/*    */   
/*    */   public SmithingTrimRecipeJsonBuilder criterion(String name, AdvancementCriterion<?> criterion) {
/* 43 */     this.criteria.put(name, criterion);
/* 44 */     return this;
/*    */   }
/*    */   
/*    */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/* 48 */     validate(recipeKey);
/*    */ 
/*    */ 
/*    */     
/* 52 */     Advancement.Builder builder = exporter.getAdvancementBuilder().criterion("has_the_recipe", RecipeUnlockedCriterion.create(recipeKey)).rewards(AdvancementRewards.Builder.recipe(recipeKey)).criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 53 */     Objects.requireNonNull(builder); this.criteria.forEach(builder::criterion);
/* 54 */     SmithingTrimRecipe smithingTrimRecipe = new SmithingTrimRecipe(this.template, this.base, this.addition, this.pattern);
/* 55 */     exporter.accept(recipeKey, (Recipe<?>)smithingTrimRecipe, builder.build(recipeKey.getValue().withPrefixedPath("recipes/" + this.category.getName() + "/")));
/*    */   }
/*    */   
/*    */   private void validate(RegistryKey<Recipe<?>> recipeKey) {
/* 59 */     if (this.criteria.isEmpty())
/* 60 */       throw new IllegalStateException("No way of obtaining recipe " + String.valueOf(recipeKey.getValue())); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\SmithingTrimRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */