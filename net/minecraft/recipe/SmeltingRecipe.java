/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.recipe.book.CookingRecipeCategory;
/*    */ import net.minecraft.recipe.book.RecipeBookCategories;
/*    */ import net.minecraft.recipe.book.RecipeBookCategory;
/*    */ 
/*    */ public class SmeltingRecipe extends AbstractCookingRecipe {
/*    */   public SmeltingRecipe(String string, CookingRecipeCategory cookingRecipeCategory, Ingredient ingredient, ItemStack itemStack, float f, int i) {
/* 12 */     super(string, cookingRecipeCategory, ingredient, itemStack, f, i);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item getCookerItem() {
/* 17 */     return Items.FURNACE;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeSerializer<SmeltingRecipe> getSerializer() {
/* 22 */     return RecipeSerializer.SMELTING;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeType<SmeltingRecipe> getType() {
/* 27 */     return RecipeType.SMELTING;
/*    */   }
/*    */ 
/*    */   
/*    */   public RecipeBookCategory getRecipeBookCategory() {
/* 32 */     switch (null.field_54657[getCategory().ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return 
/*    */ 
/*    */       
/* 35 */       RecipeBookCategories.FURNACE_MISC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\SmeltingRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */