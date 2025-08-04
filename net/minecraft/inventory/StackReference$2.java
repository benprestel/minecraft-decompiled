/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Supplier;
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
/*    */ class null
/*    */   implements StackReference
/*    */ {
/*    */   null(Supplier supplier, Consumer consumer) {}
/*    */   
/*    */   public ItemStack get() {
/* 39 */     return this.field_51376.get();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean set(ItemStack stack) {
/* 44 */     this.field_51377.accept(stack);
/* 45 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\StackReference$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */