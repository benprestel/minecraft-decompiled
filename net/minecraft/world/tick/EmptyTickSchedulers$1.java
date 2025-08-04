/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements BasicTickScheduler<Object>
/*    */ {
/*    */   public void scheduleTick(OrderedTick<Object> orderedTick) {}
/*    */   
/*    */   public boolean isQueued(BlockPos pos, Object type) {
/* 13 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTickCount() {
/* 18 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\EmptyTickSchedulers$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */