/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.recipe.book.RecipeBookCategories;
/*    */ import net.minecraft.recipe.book.RecipeBookCategory;
/*    */ import net.minecraft.recipe.input.RecipeInput;
/*    */ import net.minecraft.recipe.input.SmithingRecipeInput;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public interface SmithingRecipe extends Recipe<SmithingRecipeInput> {
/*    */   default RecipeType<SmithingRecipe> getType() {
/* 12 */     return RecipeType.SMITHING;
/*    */   }
/*    */ 
/*    */   
/*    */   RecipeSerializer<? extends SmithingRecipe> getSerializer();
/*    */   
/*    */   default boolean matches(SmithingRecipeInput smithingRecipeInput, World world) {
/* 19 */     return (Ingredient.matches(template(), smithingRecipeInput.template()) && 
/* 20 */       base().test(smithingRecipeInput.base()) && 
/* 21 */       Ingredient.matches(addition(), smithingRecipeInput.addition()));
/*    */   }
/*    */ 
/*    */   
/*    */   Optional<Ingredient> template();
/*    */   
/*    */   Ingredient base();
/*    */   
/*    */   Optional<Ingredient> addition();
/*    */   
/*    */   default RecipeBookCategory getRecipeBookCategory() {
/* 32 */     return RecipeBookCategories.SMITHING;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\SmithingRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */