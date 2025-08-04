/*    */ package net.minecraft.data.recipe;
/*    */ 
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.Advancement;
/*    */ import net.minecraft.advancement.AdvancementCriterion;
/*    */ import net.minecraft.advancement.AdvancementRequirements;
/*    */ import net.minecraft.advancement.AdvancementRewards;
/*    */ import net.minecraft.advancement.criterion.RecipeUnlockedCriterion;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.recipe.Ingredient;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.recipe.SmithingTransformRecipe;
/*    */ import net.minecraft.recipe.TransmuteRecipeResult;
/*    */ import net.minecraft.recipe.book.RecipeCategory;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class SmithingTransformRecipeJsonBuilder
/*    */ {
/*    */   private final Ingredient template;
/*    */   private final Ingredient base;
/*    */   private final Ingredient addition;
/*    */   
/*    */   public SmithingTransformRecipeJsonBuilder(Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, Item result) {
/* 30 */     this.criteria = new LinkedHashMap<>(); this.category = category;
/* 31 */     this.template = template;
/* 32 */     this.base = base;
/* 33 */     this.addition = addition;
/* 34 */     this.result = result;
/*    */   }
/*    */   private final RecipeCategory category; private final Item result; private final Map<String, AdvancementCriterion<?>> criteria;
/*    */   public static SmithingTransformRecipeJsonBuilder create(Ingredient template, Ingredient base, Ingredient addition, RecipeCategory category, Item result) {
/* 38 */     return new SmithingTransformRecipeJsonBuilder(template, base, addition, category, result);
/*    */   }
/*    */   
/*    */   public SmithingTransformRecipeJsonBuilder criterion(String name, AdvancementCriterion<?> criterion) {
/* 42 */     this.criteria.put(name, criterion);
/* 43 */     return this;
/*    */   }
/*    */   
/*    */   public void offerTo(RecipeExporter exporter, String recipeId) {
/* 47 */     offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(recipeId)));
/*    */   }
/*    */   
/*    */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/* 51 */     validate(recipeKey);
/*    */ 
/*    */ 
/*    */     
/* 55 */     Advancement.Builder builder = exporter.getAdvancementBuilder().criterion("has_the_recipe", RecipeUnlockedCriterion.create(recipeKey)).rewards(AdvancementRewards.Builder.recipe(recipeKey)).criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 56 */     Objects.requireNonNull(builder); this.criteria.forEach(builder::criterion);
/*    */     
/* 58 */     SmithingTransformRecipe smithingTransformRecipe = new SmithingTransformRecipe(Optional.of(this.template), this.base, Optional.of(this.addition), new TransmuteRecipeResult(this.result));
/*    */     
/* 60 */     exporter.accept(recipeKey, (Recipe<?>)smithingTransformRecipe, builder.build(recipeKey.getValue().withPrefixedPath("recipes/" + this.category.getName() + "/")));
/*    */   }
/*    */   
/*    */   private void validate(RegistryKey<Recipe<?>> recipeKey) {
/* 64 */     if (this.criteria.isEmpty())
/* 65 */       throw new IllegalStateException("No way of obtaining recipe " + String.valueOf(recipeKey.getValue())); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\SmithingTransformRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */