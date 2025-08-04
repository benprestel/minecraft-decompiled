/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.recipe.Recipe;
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
/*    */ public final class Grouping<T extends Recipe<?>>
/*    */   extends Record
/*    */ {
/*    */   private final List<CuttingRecipeDisplay.GroupEntry<T>> entries;
/*    */   
/*    */   public static <T extends Recipe<?>> Grouping<T> empty() {
/* 33 */     return new Grouping<>(List.of());
/*    */   }
/*    */   
/*    */   public static <T extends Recipe<?>> PacketCodec<RegistryByteBuf, Grouping<T>> codec() {
/* 37 */     return PacketCodec.tuple(
/* 38 */         CuttingRecipeDisplay.GroupEntry.<T>codec().collect(PacketCodecs.toList()), Grouping::entries, Grouping::new);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean contains(ItemStack stack) {
/* 43 */     return this.entries.stream().anyMatch(entry -> entry.input.test(itemStack));
/*    */   }
/*    */   
/*    */   public Grouping<T> filter(ItemStack stack) {
/* 47 */     return new Grouping(this.entries.stream().filter(entry -> entry.input.test(itemStack)).toList());
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 51 */     return this.entries.isEmpty();
/*    */   }
/*    */   
/*    */   public int size() {
/* 55 */     return this.entries.size();
/*    */   }
/*    */   
/*    */   public Grouping(List<CuttingRecipeDisplay.GroupEntry<T>> list) {
/*    */     this.entries = list;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/recipe/display/CuttingRecipeDisplay$Grouping<TT;>;
/*    */   }
/*    */   
/*    */   public List<CuttingRecipeDisplay.GroupEntry<T>> entries() {
/*    */     return this.entries;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\CuttingRecipeDisplay$Grouping.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */