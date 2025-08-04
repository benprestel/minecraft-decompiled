/*    */ package net.minecraft.recipe.input;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public interface RecipeInput {
/*    */   ItemStack getStackInSlot(int paramInt);
/*    */   
/*    */   int size();
/*    */   
/*    */   default boolean isEmpty() {
/* 11 */     for (int i = 0; i < size(); i++) {
/* 12 */       if (!getStackInSlot(i).isEmpty()) {
/* 13 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 17 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\input\RecipeInput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */