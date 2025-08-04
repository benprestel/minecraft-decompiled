/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public class ForgingSlotsManager {
/*    */   private final List<ForgingSlot> inputSlots;
/*    */   private final ForgingSlot resultSlot;
/*    */   
/*    */   ForgingSlotsManager(List<ForgingSlot> inputSlots, ForgingSlot resultSlot) {
/* 13 */     if (inputSlots.isEmpty() || resultSlot.equals(ForgingSlot.DEFAULT))
/*    */     {
/*    */ 
/*    */       
/* 17 */       throw new IllegalArgumentException("Need to define both inputSlots and resultSlot"); } 
/*    */     this.inputSlots = inputSlots;
/*    */     this.resultSlot = resultSlot;
/*    */   }
/*    */   public static Builder builder() {
/* 22 */     return new Builder();
/*    */   }
/*    */   
/*    */   public ForgingSlot getInputSlot(int index) {
/* 26 */     return this.inputSlots.get(index);
/*    */   }
/*    */   
/*    */   public ForgingSlot getResultSlot() {
/* 30 */     return this.resultSlot;
/*    */   }
/*    */   
/*    */   public List<ForgingSlot> getInputSlots() {
/* 34 */     return this.inputSlots;
/*    */   }
/*    */   
/*    */   public int getInputSlotCount() {
/* 38 */     return this.inputSlots.size();
/*    */   }
/*    */   
/*    */   public int getResultSlotIndex() {
/* 42 */     return getInputSlotCount();
/*    */   }
/*    */   
/*    */   public static class Builder {
/*    */     private final List<ForgingSlotsManager.ForgingSlot> inputs = new ArrayList<>();
/*    */     private ForgingSlotsManager.ForgingSlot resultSlot = ForgingSlotsManager.ForgingSlot.DEFAULT;
/*    */     
/*    */     public Builder input(int slotId, int x, int y, Predicate<ItemStack> mayPlace) {
/* 50 */       this.inputs.add(new ForgingSlotsManager.ForgingSlot(slotId, x, y, mayPlace));
/* 51 */       return this;
/*    */     }
/*    */     
/*    */     public Builder output(int slotId, int x, int y) {
/* 55 */       this.resultSlot = new ForgingSlotsManager.ForgingSlot(slotId, x, y, stack -> false);
/* 56 */       return this;
/*    */     }
/*    */     
/*    */     public ForgingSlotsManager build() {
/* 60 */       int i = this.inputs.size();
/*    */       
/* 62 */       for (int j = 0; j < i; j++) {
/* 63 */         ForgingSlotsManager.ForgingSlot forgingSlot = this.inputs.get(j);
/* 64 */         if (forgingSlot.slotId != j) {
/* 65 */           throw new IllegalArgumentException("Expected input slots to have continous indexes");
/*    */         }
/*    */       } 
/*    */       
/* 69 */       if (this.resultSlot.slotId != i) {
/* 70 */         throw new IllegalArgumentException("Expected result slot index to follow last input slot");
/*    */       }
/* 72 */       return new ForgingSlotsManager(this.inputs, this.resultSlot);
/*    */     } }
/*    */   
/*    */   public static final class ForgingSlot extends Record {
/*    */     final int slotId;
/*    */     private final int x;
/* 78 */     static final ForgingSlot DEFAULT = new ForgingSlot(0, 0, 0, stack -> true);
/*    */     private final int y;
/*    */     private final Predicate<ItemStack> mayPlace;
/*    */     
/*    */     public ForgingSlot(int i, int j, int k, Predicate<ItemStack> predicate) {
/*    */       this.slotId = i;
/*    */       this.x = j;
/*    */       this.y = k;
/*    */       this.mayPlace = predicate;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/screen/slot/ForgingSlotsManager$ForgingSlot;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public int slotId() {
/*    */       return this.slotId;
/*    */     }
/*    */     
/*    */     public int x() {
/*    */       return this.x;
/*    */     }
/*    */     
/*    */     public int y() {
/*    */       return this.y;
/*    */     }
/*    */     
/*    */     public Predicate<ItemStack> mayPlace() {
/*    */       return this.mayPlace;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\ForgingSlotsManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */