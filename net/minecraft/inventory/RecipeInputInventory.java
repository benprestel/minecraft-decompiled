/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.RecipeInputProvider;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface RecipeInputInventory
/*    */   extends Inventory, RecipeInputProvider
/*    */ {
/*    */   int getWidth();
/*    */   
/*    */   int getHeight();
/*    */   
/*    */   List<ItemStack> getHeldStacks();
/*    */   
/*    */   default CraftingRecipeInput createRecipeInput() {
/* 29 */     return createPositionedRecipeInput().input();
/*    */   }
/*    */   
/*    */   default CraftingRecipeInput.Positioned createPositionedRecipeInput() {
/* 33 */     return CraftingRecipeInput.createPositioned(getWidth(), getHeight(), getHeldStacks());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\RecipeInputInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */