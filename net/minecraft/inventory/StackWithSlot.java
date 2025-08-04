/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public final class StackWithSlot extends Record {
/*    */   private final int slot;
/*    */   
/* 10 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.UNSIGNED_BYTE.fieldOf("Slot").orElse(Integer.valueOf(0)).forGetter(StackWithSlot::slot), (App)ItemStack.MAP_CODEC.forGetter(StackWithSlot::stack)).apply((Applicative)instance, StackWithSlot::new)); } private final ItemStack stack; public static final Codec<StackWithSlot> CODEC; public ItemStack stack() {
/*    */     return this.stack;
/*    */   } public int slot() {
/*    */     return this.slot;
/*    */   } public boolean isValidSlot(int slots) {
/* 15 */     return (this.slot >= 0 && this.slot < slots);
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/inventory/StackWithSlot;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/inventory/StackWithSlot;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/inventory/StackWithSlot;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/inventory/StackWithSlot;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/inventory/StackWithSlot;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/inventory/StackWithSlot;
/*    */   }
/*    */   
/*    */   public StackWithSlot(int i, ItemStack itemStack) {
/*    */     this.slot = i;
/*    */     this.stack = itemStack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\StackWithSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */