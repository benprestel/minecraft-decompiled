/*    */ package net.minecraft.data.recipe;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class ComplexRecipeJsonBuilder {
/*    */   private final Function<CraftingRecipeCategory, Recipe<?>> recipeFactory;
/*    */   
/*    */   public ComplexRecipeJsonBuilder(Function<CraftingRecipeCategory, Recipe<?>> recipeFactory) {
/* 14 */     this.recipeFactory = recipeFactory;
/*    */   }
/*    */   
/*    */   public static ComplexRecipeJsonBuilder create(Function<CraftingRecipeCategory, Recipe<?>> recipeFactory) {
/* 18 */     return new ComplexRecipeJsonBuilder(recipeFactory);
/*    */   }
/*    */   
/*    */   public void offerTo(RecipeExporter exporter, String id) {
/* 22 */     offerTo(exporter, RegistryKey.of(RegistryKeys.RECIPE, Identifier.of(id)));
/*    */   }
/*    */   
/*    */   public void offerTo(RecipeExporter exporter, RegistryKey<Recipe<?>> recipeKey) {
/* 26 */     exporter.accept(recipeKey, this.recipeFactory.apply(CraftingRecipeCategory.MISC), null);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\recipe\ComplexRecipeJsonBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */