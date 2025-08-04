/*     */ package net.minecraft.world.tick;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.PriorityQueue;
/*     */ import java.util.Queue;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ChunkTickScheduler<T> implements SerializableTickScheduler<T>, BasicTickScheduler<T> {
/*     */   private final Queue<OrderedTick<T>> tickQueue;
/*     */   @Nullable
/*     */   private List<Tick<T>> ticks;
/*     */   private final Set<OrderedTick<?>> queuedTicks;
/*     */   @Nullable
/*     */   private BiConsumer<ChunkTickScheduler<T>, OrderedTick<T>> tickConsumer;
/*     */   
/*     */   public ChunkTickScheduler() {
/*  25 */     this.tickQueue = (Queue)new PriorityQueue<>(OrderedTick.TRIGGER_TICK_COMPARATOR); this.queuedTicks = (Set<OrderedTick<?>>)new ObjectOpenCustomHashSet(OrderedTick.HASH_STRATEGY);
/*     */   }
/*     */   public ChunkTickScheduler(List<Tick<T>> ticks) {
/*  28 */     this.tickQueue = (Queue)new PriorityQueue<>(OrderedTick.TRIGGER_TICK_COMPARATOR); this.queuedTicks = (Set<OrderedTick<?>>)new ObjectOpenCustomHashSet(OrderedTick.HASH_STRATEGY); this.ticks = ticks;
/*     */     
/*  30 */     for (Tick<T> tick : ticks) {
/*  31 */       this.queuedTicks.add(OrderedTick.create(tick.type(), tick.pos()));
/*     */     }
/*     */   }
/*     */   
/*     */   public void setTickConsumer(@Nullable BiConsumer<ChunkTickScheduler<T>, OrderedTick<T>> tickConsumer) {
/*  36 */     this.tickConsumer = tickConsumer;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public OrderedTick<T> peekNextTick() {
/*  41 */     return this.tickQueue.peek();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public OrderedTick<T> pollNextTick() {
/*  46 */     OrderedTick<T> orderedTick = this.tickQueue.poll();
/*  47 */     if (orderedTick != null) {
/*  48 */       this.queuedTicks.remove(orderedTick);
/*     */     }
/*     */     
/*  51 */     return orderedTick;
/*     */   }
/*     */ 
/*     */   
/*     */   public void scheduleTick(OrderedTick<T> orderedTick) {
/*  56 */     if (this.queuedTicks.add(orderedTick)) {
/*  57 */       queueTick(orderedTick);
/*     */     }
/*     */   }
/*     */   
/*     */   private void queueTick(OrderedTick<T> orderedTick) {
/*  62 */     this.tickQueue.add(orderedTick);
/*  63 */     if (this.tickConsumer != null) {
/*  64 */       this.tickConsumer.accept(this, orderedTick);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isQueued(BlockPos pos, T type) {
/*  70 */     return this.queuedTicks.contains(OrderedTick.create(type, pos));
/*     */   }
/*     */   
/*     */   public void removeTicksIf(Predicate<OrderedTick<T>> predicate) {
/*  74 */     for (Iterator<OrderedTick<T>> iterator = this.tickQueue.iterator(); iterator.hasNext(); ) {
/*     */ 
/*     */       
/*  77 */       OrderedTick<T> orderedTick = iterator.next();
/*  78 */       if (predicate.test(orderedTick)) {
/*  79 */         iterator.remove();
/*  80 */         this.queuedTicks.remove(orderedTick);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public Stream<OrderedTick<T>> getQueueAsStream() {
/*  86 */     return this.tickQueue.stream();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTickCount() {
/*  91 */     return this.tickQueue.size() + ((this.ticks != null) ? this.ticks.size() : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Tick<T>> collectTicks(long time) {
/*  96 */     List<Tick<T>> list = new ArrayList<>(this.tickQueue.size());
/*  97 */     if (this.ticks != null) {
/*  98 */       list.addAll(this.ticks);
/*     */     }
/*     */     
/* 101 */     for (OrderedTick<T> orderedTick : this.tickQueue) {
/* 102 */       list.add(orderedTick.toTick(time));
/*     */     }
/*     */     
/* 105 */     return list;
/*     */   }
/*     */   
/*     */   public void disable(long time) {
/* 109 */     if (this.ticks != null) {
/* 110 */       int i = -this.ticks.size();
/*     */       
/* 112 */       for (Tick<T> tick : this.ticks) {
/* 113 */         queueTick(tick.createOrderedTick(time, i++));
/*     */       }
/*     */     } 
/*     */     
/* 117 */     this.ticks = null;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\ChunkTickScheduler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */