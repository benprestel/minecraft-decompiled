/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class SimpleTickScheduler<T> implements SerializableTickScheduler<T>, BasicTickScheduler<T> {
/*    */   private final List<Tick<T>> scheduledTicks = Lists.newArrayList();
/*    */   private final Set<Tick<?>> scheduledTicksSet = (Set<Tick<?>>)new ObjectOpenCustomHashSet(Tick.HASH_STRATEGY);
/*    */   
/*    */   public void scheduleTick(OrderedTick<T> orderedTick) {
/* 15 */     Tick<T> tick = new Tick<>(orderedTick.type(), orderedTick.pos(), 0, orderedTick.priority());
/* 16 */     scheduleTick(tick);
/*    */   }
/*    */   
/*    */   private void scheduleTick(Tick<T> tick) {
/* 20 */     if (this.scheduledTicksSet.add(tick)) {
/* 21 */       this.scheduledTicks.add(tick);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isQueued(BlockPos pos, T type) {
/* 27 */     return this.scheduledTicksSet.contains(Tick.create(type, pos));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTickCount() {
/* 32 */     return this.scheduledTicks.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tick<T>> collectTicks(long time) {
/* 37 */     return this.scheduledTicks;
/*    */   }
/*    */   
/*    */   public List<Tick<T>> getTicks() {
/* 41 */     return List.copyOf(this.scheduledTicks);
/*    */   }
/*    */   
/*    */   public static <T> SimpleTickScheduler<T> tick(List<Tick<T>> ticks) {
/* 45 */     SimpleTickScheduler<T> simpleTickScheduler = new SimpleTickScheduler<>();
/* 46 */     Objects.requireNonNull(simpleTickScheduler); ticks.forEach(simpleTickScheduler::scheduleTick);
/* 47 */     return simpleTickScheduler;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\SimpleTickScheduler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */