/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.recipe.Ingredient;
/*    */ import net.minecraft.recipe.Recipe;
/*    */ 
/*    */ public final class GroupEntry<T extends Recipe<?>>
/*    */   extends Record
/*    */ {
/*    */   final Ingredient input;
/*    */   private final CuttingRecipeDisplay<T> recipe;
/*    */   
/*    */   public GroupEntry(Ingredient ingredient, CuttingRecipeDisplay<T> cuttingRecipeDisplay) {
/*    */     this.input = ingredient;
/*    */     this.recipe = cuttingRecipeDisplay;
/*    */   }
/*    */   
/*    */   public static <T extends Recipe<?>> PacketCodec<RegistryByteBuf, GroupEntry<T>> codec() {
/* 21 */     return PacketCodec.tuple(Ingredient.PACKET_CODEC, GroupEntry::input, 
/*    */ 
/*    */         
/* 24 */         CuttingRecipeDisplay.codec(), GroupEntry::recipe, GroupEntry::new);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$GroupEntry<TT;>;
/*    */   }
/*    */   
/*    */   public Ingredient input() {
/*    */     return this.input;
/*    */   }
/*    */   
/*    */   public CuttingRecipeDisplay<T> recipe() {
/*    */     return this.recipe;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\CuttingRecipeDisplay$GroupEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */