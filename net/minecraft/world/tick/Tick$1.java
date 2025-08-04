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
/*    */ class null
/*    */   implements Hash.Strategy<Tick<?>>
/*    */ {
/*    */   public int hashCode(Tick<?> tick) {
/* 16 */     return 31 * tick.pos().hashCode() + tick.type().hashCode();
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Tick<?> tick, @Nullable Tick<?> tick2) {
/* 20 */     if (tick == tick2) {
/* 21 */       return true;
/*    */     }
/* 23 */     return (tick == null || tick2 == null) ? false : ((tick.type() == tick2.type() && tick.pos().equals(tick2.pos())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\Tick$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */