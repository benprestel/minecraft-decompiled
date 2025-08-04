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
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.Ingredient;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.recipe.SingleStackRecipe;
/*    */ import net.minecraft.recipe.book.RecipeCategory;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class StonecuttingRecipeJsonBuilder
/*    */   implements CraftingRecipeJsonBuilder
/*    */ {
/*    */   private final RecipeCategory category;
/*    */   private final Item output;
/*    */   private final Ingredient input;
/*    */   private final int count;
/*    */   private final Map<String, AdvancementCriterion<?>> criteria;
/*    */   @Nullable
/*    */   private String group;
/*    */   private final SingleStackRecipe.RecipeFactory<?> recipeFactory;
/*    */   
/*    */   public StonecuttingRecipeJsonBuilder(RecipeCategory category, SingleStackRecipe.RecipeFactory<?> recipeFactory, Ingredient input, ItemConvertible output, int count) {
/* 35 */     this.criteria = new LinkedHashMap<>(); this.category = category;
/* 36 */     this.recipeFactory = recipeFactory;
/* 37 */     this.output = output.asItem();
/* 38 */     this.input = input;
/* 39 */     this.count = count;
/*    */   }
/*    */   
/*    */   public static StonecuttingRecipeJsonBuilder createStonecutting(Ingredient input, RecipeCategory category, ItemConvertible output) {
/* 43 */     return new StonecuttingRecipeJsonBuilder(category, net.minecraft.recipe.StonecuttingRecipe::new, input, output, 1);
/*    */   }
/*    */   
/*    */   public static StonecuttingRecipeJsonBuilder createStonecutting(Ingredient input, RecipeCategory category, ItemConvertible output, int count) {
/* 47 */     return new StonecuttingRecipeJsonBuilder(category, net.minecraft.recipe.StonecuttingRecipe::new, input, output, count);
/*    */   }
/*    */   
/*    */   public StonecuttingRecipeJsonBuilder criterion(String string, AdvancementCriterion<?> advancementCriterion) {
/* 51 */     this.criteria.put(string, advancementCriterion);
/* 52 */     return this;
/*    */   }
/*    */   
/*    */   public StonecuttingRecipeJsonBuilder group(@Nullable String string) {
/* 56 */     this.group = string;
/* 57 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Item getOutputItem() {
/* 62 */     return this.output;
/*    */   }
/*    */ 
/*    */   
/*    */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/* 67 */     validate(recipeKey);
/*    */ 
/*    */ 
/*    */     
/* 71 */     Advancement.Builder builder = exporter.getAdvancementBuilder().criterion("has_the_recipe", RecipeUnlockedCriterion.create(recipeKey)).rewards(AdvancementRewards.Builder.recipe(recipeKey)).criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 72 */     Objects.requireNonNull(builder); this.criteria.forEach(builder::criterion);
/*    */     
/* 74 */     SingleStackRecipe singleStackRecipe = this.recipeFactory.create(Objects.<String>requireNonNullElse(this.group, ""), this.input, new ItemStack((ItemConvertible)this.output, this.count));
/* 75 */     exporter.accept(recipeKey, (Recipe<?>)singleStackRecipe, builder.build(recipeKey.getValue().withPrefixedPath("recipes/" + this.category.getName() + "/")));
/*    */   }
/*    */   
/*    */   private void validate(RegistryKey<Recipe<?>> recipeKey) {
/* 79 */     if (this.criteria.isEmpty())
/* 80 */       throw new IllegalStateException("No way of obtaining recipe " + String.valueOf(recipeKey.getValue())); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\StonecuttingRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */