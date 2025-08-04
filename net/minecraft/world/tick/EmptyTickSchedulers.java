/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ 
/*    */ public class EmptyTickSchedulers
/*    */ {
/*    */   private static final BasicTickScheduler<Object> EMPTY_BASIC_TICK_SCHEDULER = new BasicTickScheduler()
/*    */     {
/*    */       public void scheduleTick(OrderedTick<Object> orderedTick) {}
/*    */       
/*    */       public boolean isQueued(BlockPos pos, Object type) {
/* 13 */         return false;
/*    */       }
/*    */ 
/*    */       
/*    */       public int getTickCount() {
/* 18 */         return 0;
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   private static final QueryableTickScheduler<Object> EMPTY_QUERYABLE_TICK_SCHEDULER = new QueryableTickScheduler()
/*    */     {
/*    */       public void scheduleTick(OrderedTick<Object> orderedTick) {}
/*    */       
/*    */       public boolean isQueued(BlockPos pos, Object type) {
/* 28 */         return false;
/*    */       }
/*    */ 
/*    */       
/*    */       public boolean isTicking(BlockPos pos, Object type) {
/* 33 */         return false;
/*    */       }
/*    */ 
/*    */       
/*    */       public int getTickCount() {
/* 38 */         return 0;
/*    */       }
/*    */     };
/*    */   
/*    */   public static <T> BasicTickScheduler<T> getReadOnlyTickScheduler() {
/* 43 */     return (BasicTickScheduler)EMPTY_BASIC_TICK_SCHEDULER;
/*    */   }
/*    */   
/*    */   public static <T> QueryableTickScheduler<T> getClientTickScheduler() {
/* 47 */     return (QueryableTickScheduler)EMPTY_QUERYABLE_TICK_SCHEDULER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\EmptyTickSchedulers.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */