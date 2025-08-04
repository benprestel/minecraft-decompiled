/*    */ package net.minecraft.inventory;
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
/*    */ class null
/*    */   implements StackReference
/*    */ {
/*    */   null(Inventory inventory, int i, Predicate predicate) {}
/*    */   
/*    */   public ItemStack get() {
/* 60 */     return this.field_27861.getStack(this.field_27862);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean set(ItemStack stack) {
/* 65 */     if (!this.field_27863.test(stack)) {
/* 66 */       return false;
/*    */     }
/* 68 */     this.field_27861.setStack(this.field_27862, stack);
/* 69 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\StackReference$3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */