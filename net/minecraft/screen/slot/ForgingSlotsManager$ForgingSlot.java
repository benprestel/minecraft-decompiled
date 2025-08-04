/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.item.ItemStack;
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
/*    */ public final class ForgingSlot
/*    */   extends Record
/*    */ {
/*    */   final int slotId;
/*    */   private final int x;
/*    */   private final int y;
/*    */   private final Predicate<ItemStack> mayPlace;
/* 78 */   static final ForgingSlot DEFAULT = new ForgingSlot(0, 0, 0, stack -> true);
/*    */   
/*    */   public ForgingSlot(int i, int j, int k, Predicate<ItemStack> predicate) {
/*    */     this.slotId = i;
/*    */     this.x = j;
/*    */     this.y = k;
/*    */     this.mayPlace = predicate;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int slotId() {
/*    */     return this.slotId;
/*    */   }
/*    */   
/*    */   public int x() {
/*    */     return this.x;
/*    */   }
/*    */   
/*    */   public int y() {
/*    */     return this.y;
/*    */   }
/*    */   
/*    */   public Predicate<ItemStack> mayPlace() {
/*    */     return this.mayPlace;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\ForgingSlotsManager$ForgingSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */