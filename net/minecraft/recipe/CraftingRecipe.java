/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.book.CraftingRecipeCategory;
/*    */ import net.minecraft.recipe.book.RecipeBookCategories;
/*    */ import net.minecraft.recipe.book.RecipeBookCategory;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.util.collection.DefaultedList;
/*    */ 
/*    */ public interface CraftingRecipe
/*    */   extends Recipe<CraftingRecipeInput> {
/*    */   default RecipeType<CraftingRecipe> getType() {
/* 14 */     return RecipeType.CRAFTING;
/*    */   }
/*    */ 
/*    */   
/*    */   RecipeSerializer<? extends CraftingRecipe> getSerializer();
/*    */   
/*    */   CraftingRecipeCategory getCategory();
/*    */   
/*    */   default DefaultedList<ItemStack> getRecipeRemainders(CraftingRecipeInput input) {
/* 23 */     return collectRecipeRemainders(input);
/*    */   }
/*    */   
/*    */   static DefaultedList<ItemStack> collectRecipeRemainders(CraftingRecipeInput input) {
/* 27 */     DefaultedList<ItemStack> defaultedList = DefaultedList.ofSize(input.size(), ItemStack.EMPTY);
/*    */     
/* 29 */     for (int i = 0; i < defaultedList.size(); i++) {
/* 30 */       Item item = input.getStackInSlot(i).getItem();
/* 31 */       defaultedList.set(i, item.getRecipeRemainder());
/*    */     } 
/*    */     
/* 34 */     return defaultedList;
/*    */   }
/*    */ 
/*    */   
/*    */   default RecipeBookCategory getRecipeBookCategory() {
/* 39 */     switch (null.field_54634[getCategory().ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: break; }  return 
/*    */ 
/*    */ 
/*    */       
/* 43 */       RecipeBookCategories.CRAFTING_MISC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\CraftingRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */