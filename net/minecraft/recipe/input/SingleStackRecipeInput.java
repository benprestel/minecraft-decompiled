/*    */ package net.minecraft.recipe.input;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public final class SingleStackRecipeInput
/*    */   extends Record implements RecipeInput {
/*    */   public ItemStack getStackInSlot(int slot) {
/*  8 */     if (slot != 0) {
/*  9 */       throw new IllegalArgumentException("No item for index " + slot);
/*    */     }
/* 11 */     return this.item;
/*    */   }
/*    */   
/*    */   private final ItemStack item;
/*    */   
/*    */   public int size() {
/* 17 */     return 1;
/*    */   }
/*    */   
/*    */   public SingleStackRecipeInput(ItemStack itemStack) {
/*    */     this.item = itemStack;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/input/SingleStackRecipeInput;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/input/SingleStackRecipeInput;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/input/SingleStackRecipeInput;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/input/SingleStackRecipeInput;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/input/SingleStackRecipeInput;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/input/SingleStackRecipeInput;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ItemStack item() {
/*    */     return this.item;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\input\SingleStackRecipeInput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */