/*    */ package net.minecraft.screen.sync;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements ItemStackHash
/*    */ {
/*    */   public String toString() {
/* 16 */     return "<empty>";
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean hashEquals(ItemStack stack, ComponentChangesHash.ComponentHasher hasher) {
/* 21 */     return stack.isEmpty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\sync\ItemStackHash$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */