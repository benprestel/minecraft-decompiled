/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class MultiTickScheduler<T> implements QueryableTickScheduler<T> {
/*    */   private final Function<BlockPos, BasicTickScheduler<T>> mapper;
/*    */   
/*    */   public MultiTickScheduler(Function<BlockPos, BasicTickScheduler<T>> mapper) {
/* 10 */     this.mapper = mapper;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isQueued(BlockPos pos, T type) {
/* 15 */     return ((BasicTickScheduler<T>)this.mapper.apply(pos)).isQueued(pos, type);
/*    */   }
/*    */ 
/*    */   
/*    */   public void scheduleTick(OrderedTick<T> orderedTick) {
/* 20 */     ((BasicTickScheduler<T>)this.mapper.apply(orderedTick.pos())).scheduleTick(orderedTick);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isTicking(BlockPos pos, T type) {
/* 25 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTickCount() {
/* 30 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\MultiTickScheduler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */