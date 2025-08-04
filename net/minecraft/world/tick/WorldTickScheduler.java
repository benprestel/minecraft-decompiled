/*     */ package net.minecraft.world.tick;
/*     */ import it.unimi.dsi.fastutil.longs.Long2LongMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.LongSummaryStatistics;
/*     */ import java.util.Objects;
/*     */ import java.util.Queue;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.LongPredicate;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ 
/*     */ public class WorldTickScheduler<T> implements QueryableTickScheduler<T> {
/*     */   private static final Comparator<ChunkTickScheduler<?>> COMPARATOR;
/*     */   private final LongPredicate tickingFutureReadyPredicate;
/*     */   private final Long2ObjectMap<ChunkTickScheduler<T>> chunkTickSchedulers;
/*     */   private final Long2LongMap nextTriggerTickByChunkPos;
/*     */   
/*     */   static {
/*  32 */     COMPARATOR = ((a, b) -> OrderedTick.BASIC_COMPARATOR.compare(a.peekNextTick(), b.peekNextTick()));
/*     */   } private final Queue<ChunkTickScheduler<T>> tickableChunkTickSchedulers; private final Queue<OrderedTick<T>> tickableTicks; private final List<OrderedTick<T>> tickedTicks; private final Set<OrderedTick<?>> copiedTickableTicksList; private final BiConsumer<ChunkTickScheduler<T>, OrderedTick<T>> queuedTickConsumer;
/*     */   public WorldTickScheduler(LongPredicate tickingFutureReadyPredicate) {
/*  35 */     this.chunkTickSchedulers = (Long2ObjectMap<ChunkTickScheduler<T>>)new Long2ObjectOpenHashMap(); this.nextTriggerTickByChunkPos = (Long2LongMap)Util.make(new Long2LongOpenHashMap(), map -> map.defaultReturnValue(Long.MAX_VALUE)); this.tickableChunkTickSchedulers = (Queue)new PriorityQueue<>(COMPARATOR); this.tickableTicks = new ArrayDeque<>(); this.tickedTicks = new ArrayList<>(); this.copiedTickableTicksList = (Set<OrderedTick<?>>)new ObjectOpenCustomHashSet(OrderedTick.HASH_STRATEGY); this.queuedTickConsumer = ((chunkTickScheduler, tick) -> {
/*     */         if (tick.equals(chunkTickScheduler.peekNextTick())) {
/*     */           schedule(tick);
/*     */         }
/*     */       });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     this.tickingFutureReadyPredicate = tickingFutureReadyPredicate;
/*     */   }
/*     */   
/*     */   public void addChunkTickScheduler(ChunkPos pos, ChunkTickScheduler<T> scheduler) {
/*  51 */     long l = pos.toLong();
/*  52 */     this.chunkTickSchedulers.put(l, scheduler);
/*  53 */     OrderedTick<T> orderedTick = scheduler.peekNextTick();
/*  54 */     if (orderedTick != null) {
/*  55 */       this.nextTriggerTickByChunkPos.put(l, orderedTick.triggerTick());
/*     */     }
/*     */     
/*  58 */     scheduler.setTickConsumer(this.queuedTickConsumer);
/*     */   }
/*     */   
/*     */   public void removeChunkTickScheduler(ChunkPos pos) {
/*  62 */     long l = pos.toLong();
/*  63 */     ChunkTickScheduler<T> chunkTickScheduler = (ChunkTickScheduler<T>)this.chunkTickSchedulers.remove(l);
/*  64 */     this.nextTriggerTickByChunkPos.remove(l);
/*  65 */     if (chunkTickScheduler != null) {
/*  66 */       chunkTickScheduler.setTickConsumer(null);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void scheduleTick(OrderedTick<T> orderedTick) {
/*  72 */     long l = ChunkPos.toLong(orderedTick.pos());
/*  73 */     ChunkTickScheduler<T> chunkTickScheduler = (ChunkTickScheduler<T>)this.chunkTickSchedulers.get(l);
/*  74 */     if (chunkTickScheduler == null) {
/*  75 */       Util.logErrorOrPause("Trying to schedule tick in not loaded position " + String.valueOf(orderedTick.pos())); return;
/*     */     } 
/*  77 */     chunkTickScheduler.scheduleTick(orderedTick);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick(long time, int maxTicks, BiConsumer<BlockPos, T> ticker) {
/*  82 */     Profiler profiler = Profilers.get();
/*  83 */     profiler.push("collect");
/*  84 */     collectTickableTicks(time, maxTicks, profiler);
/*  85 */     profiler.swap("run");
/*  86 */     profiler.visit("ticksToRun", this.tickableTicks.size());
/*  87 */     tick(ticker);
/*  88 */     profiler.swap("cleanup");
/*  89 */     clear();
/*  90 */     profiler.pop();
/*     */   }
/*     */   
/*     */   private void collectTickableTicks(long time, int maxTicks, Profiler profiler) {
/*  94 */     collectTickableChunkTickSchedulers(time);
/*  95 */     profiler.visit("containersToTick", this.tickableChunkTickSchedulers.size());
/*  96 */     addTickableTicks(time, maxTicks);
/*  97 */     delayAllTicks();
/*     */   }
/*     */   
/*     */   private void collectTickableChunkTickSchedulers(long time) {
/* 101 */     ObjectIterator<Long2LongMap.Entry> objectIterator = Long2LongMaps.fastIterator(this.nextTriggerTickByChunkPos);
/*     */     
/* 103 */     while (objectIterator.hasNext()) {
/* 104 */       Long2LongMap.Entry entry = (Long2LongMap.Entry)objectIterator.next();
/* 105 */       long l = entry.getLongKey();
/* 106 */       long m = entry.getLongValue();
/* 107 */       if (m <= time) {
/* 108 */         ChunkTickScheduler<T> chunkTickScheduler = (ChunkTickScheduler<T>)this.chunkTickSchedulers.get(l);
/* 109 */         if (chunkTickScheduler == null) {
/* 110 */           objectIterator.remove(); continue;
/*     */         } 
/* 112 */         OrderedTick<T> orderedTick = chunkTickScheduler.peekNextTick();
/* 113 */         if (orderedTick == null) {
/* 114 */           objectIterator.remove(); continue;
/* 115 */         }  if (orderedTick.triggerTick() > time) {
/* 116 */           entry.setValue(orderedTick.triggerTick()); continue;
/* 117 */         }  if (this.tickingFutureReadyPredicate.test(l)) {
/* 118 */           objectIterator.remove();
/* 119 */           this.tickableChunkTickSchedulers.add(chunkTickScheduler);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addTickableTicks(long time, int maxTicks) {
/*     */     ChunkTickScheduler<T> chunkTickScheduler;
/* 128 */     while (isTickableTicksCountUnder(maxTicks) && (chunkTickScheduler = this.tickableChunkTickSchedulers.poll()) != null) {
/* 129 */       OrderedTick<T> orderedTick = chunkTickScheduler.pollNextTick();
/* 130 */       addTickableTick(orderedTick);
/* 131 */       addTickableTicks(this.tickableChunkTickSchedulers, chunkTickScheduler, time, maxTicks);
/* 132 */       OrderedTick<T> orderedTick2 = chunkTickScheduler.peekNextTick();
/* 133 */       if (orderedTick2 != null) {
/* 134 */         if (orderedTick2.triggerTick() <= time && isTickableTicksCountUnder(maxTicks)) {
/* 135 */           this.tickableChunkTickSchedulers.add(chunkTickScheduler); continue;
/*     */         } 
/* 137 */         schedule(orderedTick2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void delayAllTicks() {
/* 144 */     for (ChunkTickScheduler<T> chunkTickScheduler : this.tickableChunkTickSchedulers) {
/* 145 */       schedule(chunkTickScheduler.peekNextTick());
/*     */     }
/*     */   }
/*     */   
/*     */   private void schedule(OrderedTick<T> tick) {
/* 150 */     this.nextTriggerTickByChunkPos.put(ChunkPos.toLong(tick.pos()), tick.triggerTick());
/*     */   }
/*     */   
/*     */   private void addTickableTicks(Queue<ChunkTickScheduler<T>> tickableChunkTickSchedulers, ChunkTickScheduler<T> chunkTickScheduler, long tick, int maxTicks) {
/* 154 */     if (!isTickableTicksCountUnder(maxTicks))
/* 155 */       return;  ChunkTickScheduler<T> chunkTickScheduler2 = tickableChunkTickSchedulers.peek();
/* 156 */     OrderedTick<T> orderedTick = (chunkTickScheduler2 != null) ? chunkTickScheduler2.peekNextTick() : null;
/*     */     
/* 158 */     while (isTickableTicksCountUnder(maxTicks)) {
/* 159 */       OrderedTick<T> orderedTick2 = chunkTickScheduler.peekNextTick();
/* 160 */       if (orderedTick2 == null || orderedTick2.triggerTick() > tick || (orderedTick != null && OrderedTick.BASIC_COMPARATOR.compare(orderedTick2, orderedTick) > 0)) {
/*     */         break;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 166 */       chunkTickScheduler.pollNextTick();
/* 167 */       addTickableTick(orderedTick2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addTickableTick(OrderedTick<T> tick) {
/* 173 */     this.tickableTicks.add(tick);
/*     */   }
/*     */   
/*     */   private boolean isTickableTicksCountUnder(int maxTicks) {
/* 177 */     return (this.tickableTicks.size() < maxTicks);
/*     */   }
/*     */   
/*     */   private void tick(BiConsumer<BlockPos, T> ticker) {
/* 181 */     while (!this.tickableTicks.isEmpty()) {
/* 182 */       OrderedTick<T> orderedTick = this.tickableTicks.poll();
/* 183 */       if (!this.copiedTickableTicksList.isEmpty()) {
/* 184 */         this.copiedTickableTicksList.remove(orderedTick);
/*     */       }
/*     */       
/* 187 */       this.tickedTicks.add(orderedTick);
/* 188 */       ticker.accept(orderedTick.pos(), orderedTick.type());
/*     */     } 
/*     */   }
/*     */   
/*     */   private void clear() {
/* 193 */     this.tickableTicks.clear();
/* 194 */     this.tickableChunkTickSchedulers.clear();
/* 195 */     this.tickedTicks.clear();
/* 196 */     this.copiedTickableTicksList.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isQueued(BlockPos pos, T type) {
/* 201 */     ChunkTickScheduler<T> chunkTickScheduler = (ChunkTickScheduler<T>)this.chunkTickSchedulers.get(ChunkPos.toLong(pos));
/* 202 */     return (chunkTickScheduler != null && chunkTickScheduler.isQueued(pos, type));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTicking(BlockPos pos, T type) {
/* 207 */     copyTickableTicksList();
/* 208 */     return this.copiedTickableTicksList.contains(OrderedTick.create(type, pos));
/*     */   }
/*     */   
/*     */   private void copyTickableTicksList() {
/* 212 */     if (this.copiedTickableTicksList.isEmpty() && !this.tickableTicks.isEmpty()) {
/* 213 */       this.copiedTickableTicksList.addAll(this.tickableTicks);
/*     */     }
/*     */   }
/*     */   
/*     */   private void visitChunks(BlockBox box, ChunkVisitor<T> visitor) {
/* 218 */     int i = ChunkSectionPos.getSectionCoord(box.getMinX());
/* 219 */     int j = ChunkSectionPos.getSectionCoord(box.getMinZ());
/* 220 */     int k = ChunkSectionPos.getSectionCoord(box.getMaxX());
/* 221 */     int l = ChunkSectionPos.getSectionCoord(box.getMaxZ());
/*     */     
/* 223 */     for (int m = i; m <= k; m++) {
/* 224 */       for (int n = j; n <= l; n++) {
/* 225 */         long o = ChunkPos.toLong(m, n);
/* 226 */         ChunkTickScheduler<T> chunkTickScheduler = (ChunkTickScheduler<T>)this.chunkTickSchedulers.get(o);
/* 227 */         if (chunkTickScheduler != null) {
/* 228 */           visitor.accept(o, chunkTickScheduler);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clearNextTicks(BlockBox box) {
/* 235 */     Predicate<OrderedTick<T>> predicate = tick -> blockBox.contains((Vec3i)tick.pos());
/* 236 */     visitChunks(box, (chunkPos, chunkTickScheduler) -> {
/*     */           OrderedTick<T> orderedTick = chunkTickScheduler.peekNextTick();
/*     */           chunkTickScheduler.removeTicksIf(predicate);
/*     */           OrderedTick<T> orderedTick2 = chunkTickScheduler.peekNextTick();
/*     */           if (orderedTick2 != orderedTick) {
/*     */             if (orderedTick2 != null) {
/*     */               schedule(orderedTick2);
/*     */             } else {
/*     */               this.nextTriggerTickByChunkPos.remove(chunkPos);
/*     */             } 
/*     */           }
/*     */         });
/* 248 */     this.tickedTicks.removeIf(predicate);
/* 249 */     this.tickableTicks.removeIf(predicate);
/*     */   }
/*     */   
/*     */   public void scheduleTicks(BlockBox box, Vec3i offset) {
/* 253 */     scheduleTicks(this, box, offset);
/*     */   }
/*     */   
/*     */   public void scheduleTicks(WorldTickScheduler<T> scheduler, BlockBox box, Vec3i offset) {
/* 257 */     List<OrderedTick<T>> list = new ArrayList<>();
/* 258 */     Predicate<OrderedTick<T>> predicate = tick -> blockBox.contains((Vec3i)tick.pos());
/* 259 */     Objects.requireNonNull(list); scheduler.tickedTicks.stream().filter(predicate).forEach(list::add);
/* 260 */     Objects.requireNonNull(list); scheduler.tickableTicks.stream().filter(predicate).forEach(list::add);
/* 261 */     scheduler.visitChunks(box, (chunkPos, chunkTickScheduler) -> { Objects.requireNonNull(list); chunkTickScheduler.getQueueAsStream().filter(predicate).forEach(list::add);
/* 262 */         }); LongSummaryStatistics longSummaryStatistics = list.stream().mapToLong(OrderedTick::subTickOrder).summaryStatistics();
/* 263 */     long l = longSummaryStatistics.getMin();
/* 264 */     long m = longSummaryStatistics.getMax();
/*     */     
/* 266 */     list.forEach(tick -> scheduleTick(new OrderedTick<>(tick.type(), tick.pos().add(vec3i), tick.triggerTick(), tick.priority(), tick.subTickOrder() - l + m + 1L)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTickCount() {
/* 272 */     return this.chunkTickSchedulers.values().stream().mapToInt(TickScheduler::getTickCount).sum();
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface ChunkVisitor<T> {
/*     */     void accept(long param1Long, ChunkTickScheduler<T> param1ChunkTickScheduler);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\WorldTickScheduler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */