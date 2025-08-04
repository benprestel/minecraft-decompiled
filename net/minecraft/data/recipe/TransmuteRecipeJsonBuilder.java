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
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.recipe.Ingredient;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.recipe.TransmuteRecipe;
/*    */ import net.minecraft.recipe.TransmuteRecipeResult;
/*    */ import net.minecraft.recipe.book.RecipeCategory;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class TransmuteRecipeJsonBuilder implements CraftingRecipeJsonBuilder {
/*    */   private final RecipeCategory category;
/*    */   private final RegistryEntry<Item> result;
/*    */   private final Ingredient input;
/*    */   private final Ingredient material;
/*    */   private final Map<String, AdvancementCriterion<?>> advancementBuilder;
/*    */   @Nullable
/*    */   private String group;
/*    */   
/*    */   private TransmuteRecipeJsonBuilder(RecipeCategory category, RegistryEntry<Item> result, Ingredient input, Ingredient material) {
/* 31 */     this.advancementBuilder = new LinkedHashMap<>(); this.category = category;
/* 32 */     this.result = result;
/* 33 */     this.input = input;
/* 34 */     this.material = material;
/*    */   }
/*    */   
/*    */   public static TransmuteRecipeJsonBuilder create(RecipeCategory category, Ingredient input, Ingredient material, Item result) {
/* 38 */     return new TransmuteRecipeJsonBuilder(category, (RegistryEntry<Item>)result.getRegistryEntry(), input, material);
/*    */   }
/*    */   
/*    */   public TransmuteRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) {
/* 42 */     this.advancementBuilder.put(string, advancementCriterion);
/* 43 */     return this;
/*    */   }
/*    */   
/*    */   public TransmuteRecipeJsonBuilder group(@Nullable String string) {
/* 47 */     this.group = string;
/* 48 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Item getOutputItem() {
/* 53 */     return (Item)this.result.value();
/*    */   }
/*    */ 
/*    */   
/*    */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/* 58 */     validate(recipeKey);
/*    */ 
/*    */ 
/*    */     
/* 62 */     Advancement.Builder builder = exporter.getAdvancementBuilder().criterion("has_the_recipe", RecipeUnlockedCriterion.create(recipeKey)).rewards(AdvancementRewards.Builder.recipe(recipeKey)).criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 63 */     Objects.requireNonNull(builder); this.advancementBuilder.forEach(builder::criterion);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 69 */     TransmuteRecipe transmuteRecipe = new TransmuteRecipe(Objects.<String>requireNonNullElse(this.group, ""), CraftingRecipeJsonBuilder.toCraftingCategory(this.category), this.input, this.material, new TransmuteRecipeResult((Item)this.result.value()));
/*    */     
/* 71 */     exporter.accept(recipeKey, (Recipe<?>)transmuteRecipe, builder.build(recipeKey.getValue().withPrefixedPath("recipes/" + this.category.getName() + "/")));
/*    */   }
/*    */   
/*    */   private void validate(RegistryKey<Recipe<?>> recipeKey) {
/* 75 */     if (this.advancementBuilder.isEmpty())
/* 76 */       throw new IllegalStateException("No way of obtaining recipe " + String.valueOf(recipeKey.getValue())); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\TransmuteRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */