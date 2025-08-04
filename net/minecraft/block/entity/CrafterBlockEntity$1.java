/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.screen.PropertyDelegate;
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
/*    */ class null
/*    */   implements PropertyDelegate
/*    */ {
/*    */   private final int[] disabledSlots = new int[9];
/*    */   private int triggered = 0;
/*    */   
/*    */   null(CrafterBlockEntity crafterBlockEntity) {}
/*    */   
/*    */   public int get(int index) {
/* 44 */     return (index == 9) ? this.triggered : this.disabledSlots[index];
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(int index, int value) {
/* 49 */     if (index == 9) {
/* 50 */       this.triggered = value;
/*    */     } else {
/* 52 */       this.disabledSlots[index] = value;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 58 */     return 10;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\CrafterBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */