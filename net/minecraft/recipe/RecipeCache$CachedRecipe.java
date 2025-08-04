/*    */ package net.minecraft.recipe;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*    */ import net.minecraft.util.collection.DefaultedList;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ 
/*    */ final class CachedRecipe
/*    */   extends Record
/*    */ {
/*    */   private final DefaultedList<ItemStack> key;
/*    */   private final int width;
/*    */   private final int height;
/*    */   @Nullable
/*    */   private final RecipeEntry<CraftingRecipe> value;
/*    */   
/*    */   CachedRecipe(DefaultedList<ItemStack> defaultedList, int i, int j, @Nullable RecipeEntry<CraftingRecipe> recipeEntry) {
/*    */     this.key = defaultedList;
/*    */     this.width = i;
/*    */     this.height = j;
/*    */     this.value = recipeEntry;
/*    */   }
/*    */   
/*    */   public boolean matches(CraftingRecipeInput input) {
/* 73 */     if (this.width != input.getWidth() || this.height != input.getHeight())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 82 */       return false; }  for (int i = 0; i < this.key.size(); i++) { if (!ItemStack.areItemsAndComponentsEqual((ItemStack)this.key.get(i), input.getStackInSlot(i))) return false;  }  return true;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/RecipeCache$CachedRecipe;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/RecipeCache$CachedRecipe;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/RecipeCache$CachedRecipe;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/RecipeCache$CachedRecipe;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/RecipeCache$CachedRecipe;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/RecipeCache$CachedRecipe;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public DefaultedList<ItemStack> key() {
/*    */     return this.key;
/*    */   }
/*    */   
/*    */   public int width() {
/*    */     return this.width;
/*    */   }
/*    */   
/*    */   public int height() {
/*    */     return this.height;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public RecipeEntry<CraftingRecipe> value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\RecipeCache$CachedRecipe.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */