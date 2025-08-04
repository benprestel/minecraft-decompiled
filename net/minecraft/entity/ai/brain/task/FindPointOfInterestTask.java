/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestType;
/*     */ import org.apache.commons.lang3.mutable.MutableLong;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FindPointOfInterestTask
/*     */ {
/*     */   public static final int POI_SORTING_RADIUS = 48;
/*     */   
/*     */   public static Task<PathAwareEntity> create(Predicate<RegistryEntry<PointOfInterestType>> poiPredicate, MemoryModuleType<GlobalPos> poiPosModule, boolean onlyRunIfChild, Optional<Byte> entityStatus, BiPredicate<ServerWorld, BlockPos> worldPosBiPredicate) {
/*  38 */     return create(poiPredicate, poiPosModule, poiPosModule, onlyRunIfChild, entityStatus, worldPosBiPredicate);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Task<PathAwareEntity> create(Predicate<RegistryEntry<PointOfInterestType>> poiPredicate, MemoryModuleType<GlobalPos> poiPosModule, boolean onlyRunIfChild, Optional<Byte> entityStatus) {
/*  44 */     return create(poiPredicate, poiPosModule, poiPosModule, onlyRunIfChild, entityStatus, (world, pos) -> true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Task<PathAwareEntity> create(Predicate<RegistryEntry<PointOfInterestType>> poiPredicate, MemoryModuleType<GlobalPos> poiPosModule, MemoryModuleType<GlobalPos> potentialPoiPosModule, boolean onlyRunIfChild, Optional<Byte> entityStatus, BiPredicate<ServerWorld, BlockPos> worldPosBiPredicate) {
/*  55 */     int i = 5;
/*  56 */     int j = 20;
/*  57 */     MutableLong mutableLong = new MutableLong(0L);
/*  58 */     Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
/*     */     
/*  60 */     SingleTickTask<PathAwareEntity> singleTickTask = TaskTriggerer.task(taskContext -> taskContext.group(taskContext.queryMemoryAbsent(context)).apply(taskContext, ()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     if (potentialPoiPosModule == poiPosModule)
/* 117 */       return singleTickTask; 
/* 118 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(memoryModuleType)).apply(context, ()));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Path findPathToPoi(MobEntity entity, Set<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> pois) {
/* 123 */     if (pois.isEmpty()) {
/* 124 */       return null;
/*     */     }
/* 126 */     Set<BlockPos> set = new HashSet<>();
/* 127 */     int i = 1;
/*     */     
/* 129 */     for (Pair<RegistryEntry<PointOfInterestType>, BlockPos> pair : pois) {
/* 130 */       i = Math.max(i, ((PointOfInterestType)((RegistryEntry)pair.getFirst()).value()).searchDistance());
/* 131 */       set.add((BlockPos)pair.getSecond());
/*     */     } 
/*     */     
/* 134 */     return entity.getNavigation().findPathTo(set, i);
/*     */   }
/*     */   
/*     */   private static class RetryMarker
/*     */   {
/*     */     private static final int MIN_DELAY = 40;
/*     */     private static final int MAX_EXTRA_DELAY = 80;
/*     */     private static final int ATTEMPT_DURATION = 400;
/*     */     private final Random random;
/*     */     private long previousAttemptAt;
/*     */     private long nextScheduledAttemptAt;
/*     */     private int currentDelay;
/*     */     
/*     */     RetryMarker(Random random, long time) {
/* 148 */       this.random = random;
/* 149 */       setAttemptTime(time);
/*     */     }
/*     */     
/*     */     public void setAttemptTime(long time) {
/* 153 */       this.previousAttemptAt = time;
/* 154 */       int i = this.currentDelay + this.random.nextInt(40) + 40;
/* 155 */       this.currentDelay = Math.min(i, 400);
/* 156 */       this.nextScheduledAttemptAt = time + this.currentDelay;
/*     */     }
/*     */     
/*     */     public boolean isAttempting(long time) {
/* 160 */       return (time - this.previousAttemptAt < 400L);
/*     */     }
/*     */     
/*     */     public boolean shouldRetry(long time) {
/* 164 */       return (time >= this.nextScheduledAttemptAt);
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 169 */       return "RetryMarker{, previousAttemptAt=" + this.previousAttemptAt + ", nextScheduledAttemptAt=" + this.nextScheduledAttemptAt + ", currentDelay=" + this.currentDelay + "}";
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FindPointOfInterestTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */