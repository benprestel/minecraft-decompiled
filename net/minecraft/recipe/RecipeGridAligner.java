/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public interface RecipeGridAligner {
/*    */   static <T> void alignRecipeToGrid(int width, int height, Recipe<?> recipe, Iterable<T> slots, Filler<T> filter) {
/*  8 */     if (recipe instanceof ShapedRecipe) { ShapedRecipe shapedRecipe = (ShapedRecipe)recipe;
/*  9 */       alignRecipeToGrid(width, height, shapedRecipe.getWidth(), shapedRecipe.getHeight(), slots, filter); }
/*    */     else
/* 11 */     { alignRecipeToGrid(width, height, width, height, slots, filter); }
/*    */   
/*    */   }
/*    */   
/*    */   static <T> void alignRecipeToGrid(int width, int height, int recipeWidth, int recipeHeight, Iterable<T> slots, Filler<T> filter) {
/* 16 */     Iterator<T> iterator = slots.iterator();
/* 17 */     int i = 0;
/*    */     
/* 19 */     for (int j = 0; j < height; j++) {
/* 20 */       boolean bl = (recipeHeight < height / 2.0F);
/* 21 */       int k = MathHelper.floor(height / 2.0F - recipeHeight / 2.0F);
/* 22 */       if (bl && k > j) {
/* 23 */         i += width;
/* 24 */         j++;
/*    */       } 
/*    */       
/* 27 */       for (int l = 0; l < width; l++) {
/* 28 */         if (!iterator.hasNext()) {
/*    */           return;
/*    */         }
/*    */         
/* 32 */         bl = (recipeWidth < width / 2.0F);
/* 33 */         k = MathHelper.floor(width / 2.0F - recipeWidth / 2.0F);
/* 34 */         int m = recipeWidth;
/* 35 */         boolean bl2 = (l < recipeWidth);
/* 36 */         if (bl) {
/* 37 */           m = k + recipeWidth;
/* 38 */           bl2 = (k <= l && l < k + recipeWidth);
/*    */         } 
/*    */         
/* 41 */         if (bl2) {
/* 42 */           filter.addItemToSlot(iterator.next(), i, l, j);
/* 43 */         } else if (m == l) {
/* 44 */           i += width - l;
/*    */           
/*    */           break;
/*    */         } 
/* 48 */         i++;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Filler<T> {
/*    */     void addItemToSlot(T param1T, int param1Int1, int param1Int2, int param1Int3);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeGridAligner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */