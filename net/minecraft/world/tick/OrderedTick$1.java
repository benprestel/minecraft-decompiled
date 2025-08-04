/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.Hash;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */   implements Hash.Strategy<OrderedTick<?>>
/*    */ {
/*    */   public int hashCode(OrderedTick<?> orderedTick) {
/* 24 */     return 31 * orderedTick.pos().hashCode() + orderedTick.type().hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable OrderedTick<?> orderedTick, @Nullable OrderedTick<?> orderedTick2) {
/* 28 */     if (orderedTick == orderedTick2) {
/* 29 */       return true;
/*    */     }
/* 31 */     return (orderedTick == null || orderedTick2 == null) ? false : ((orderedTick.type() == orderedTick2.type() && orderedTick.pos().equals(orderedTick2.pos())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\OrderedTick$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */