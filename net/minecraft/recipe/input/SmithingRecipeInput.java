/*    */ package net.minecraft.recipe.input;
/*    */ 
/*    */ public final class SmithingRecipeInput extends Record implements RecipeInput {
/*    */   private final ItemStack template;
/*    */   private final ItemStack base;
/*    */   
/*    */   public ItemStack getStackInSlot(int slot) {
/*  8 */     switch (slot) { case 0: 
/*    */       case 1:
/*    */       
/*    */       case 2:
/* 12 */        }  throw new IllegalArgumentException("Recipe does not contain slot " + slot);
/*    */   }
/*    */   
/*    */   private final ItemStack addition;
/*    */   
/*    */   public int size() {
/* 18 */     return 3; } public SmithingRecipeInput(ItemStack itemStack, ItemStack itemStack2, ItemStack itemStack3) {
/*    */     this.template = itemStack;
/*    */     this.base = itemStack2;
/*    */     this.addition = itemStack3;
/*    */   } public boolean isEmpty() {
/* 23 */     return (this.template.isEmpty() && this.base.isEmpty() && this.addition.isEmpty());
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/input/SmithingRecipeInput;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/input/SmithingRecipeInput;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/input/SmithingRecipeInput;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/input/SmithingRecipeInput;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/input/SmithingRecipeInput;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/input/SmithingRecipeInput;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ItemStack template() {
/*    */     return this.template;
/*    */   }
/*    */   
/*    */   public ItemStack base() {
/*    */     return this.base;
/*    */   }
/*    */   
/*    */   public ItemStack addition() {
/*    */     return this.addition;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\input\SmithingRecipeInput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */