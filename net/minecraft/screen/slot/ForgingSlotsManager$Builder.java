/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ public class Builder
/*    */ {
/*    */   private final List<ForgingSlotsManager.ForgingSlot> inputs = new ArrayList<>();
/*    */   private ForgingSlotsManager.ForgingSlot resultSlot = ForgingSlotsManager.ForgingSlot.DEFAULT;
/*    */   
/*    */   public Builder input(int slotId, int x, int y, Predicate<ItemStack> mayPlace) {
/* 50 */     this.inputs.add(new ForgingSlotsManager.ForgingSlot(slotId, x, y, mayPlace));
/* 51 */     return this;
/*    */   }
/*    */   
/*    */   public Builder output(int slotId, int x, int y) {
/* 55 */     this.resultSlot = new ForgingSlotsManager.ForgingSlot(slotId, x, y, stack -> false);
/* 56 */     return this;
/*    */   }
/*    */   
/*    */   public ForgingSlotsManager build() {
/* 60 */     int i = this.inputs.size();
/*    */     
/* 62 */     for (int j = 0; j < i; j++) {
/* 63 */       ForgingSlotsManager.ForgingSlot forgingSlot = this.inputs.get(j);
/* 64 */       if (forgingSlot.slotId != j) {
/* 65 */         throw new IllegalArgumentException("Expected input slots to have continous indexes");
/*    */       }
/*    */     } 
/*    */     
/* 69 */     if (this.resultSlot.slotId != i) {
/* 70 */       throw new IllegalArgumentException("Expected result slot index to follow last input slot");
/*    */     }
/* 72 */     return new ForgingSlotsManager(this.inputs, this.resultSlot);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\ForgingSlotsManager$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */