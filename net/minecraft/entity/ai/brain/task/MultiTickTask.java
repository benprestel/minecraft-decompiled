/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import java.util.Map;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ 
/*     */ public abstract class MultiTickTask<E extends LivingEntity>
/*     */   implements Task<E> {
/*     */   public static final int DEFAULT_RUN_TIME = 60;
/*     */   protected final Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryStates;
/*     */   private Status status;
/*     */   private long endTime;
/*     */   private final int minRunTime;
/*     */   private final int maxRunTime;
/*     */   
/*     */   public MultiTickTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState) {
/*  19 */     this(requiredMemoryState, 60);
/*     */   }
/*     */   
/*     */   public MultiTickTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, int runTime) {
/*  23 */     this(requiredMemoryState, runTime, runTime);
/*     */   }
/*     */   
/*     */   public MultiTickTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, int minRunTime, int maxRunTime) {
/*  27 */     this.status = Status.STOPPED; this.minRunTime = minRunTime;
/*  28 */     this.maxRunTime = maxRunTime;
/*  29 */     this.requiredMemoryStates = requiredMemoryState;
/*     */   }
/*     */ 
/*     */   
/*     */   public Status getStatus() {
/*  34 */     return this.status;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean tryStarting(ServerWorld world, E entity, long time) {
/*  39 */     if (hasRequiredMemoryState(entity) && shouldRun(world, entity)) {
/*  40 */       this.status = Status.RUNNING;
/*  41 */       int i = this.minRunTime + world.getRandom().nextInt(this.maxRunTime + 1 - this.minRunTime);
/*  42 */       this.endTime = time + i;
/*  43 */       run(world, entity, time);
/*  44 */       return true;
/*     */     } 
/*  46 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void run(ServerWorld world, E entity, long time) {}
/*     */ 
/*     */   
/*     */   public final void tick(ServerWorld world, E entity, long time) {
/*  55 */     if (!isTimeLimitExceeded(time) && shouldKeepRunning(world, entity, time)) {
/*  56 */       keepRunning(world, entity, time);
/*     */     } else {
/*  58 */       stop(world, entity, time);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void keepRunning(ServerWorld world, E entity, long time) {}
/*     */ 
/*     */   
/*     */   public final void stop(ServerWorld world, E entity, long time) {
/*  67 */     this.status = Status.STOPPED;
/*  68 */     finishRunning(world, entity, time);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void finishRunning(ServerWorld world, E entity, long time) {}
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) {
/*  75 */     return false;
/*     */   }
/*     */   
/*     */   protected boolean isTimeLimitExceeded(long time) {
/*  79 */     return (time > this.endTime);
/*     */   }
/*     */   
/*     */   protected boolean shouldRun(ServerWorld world, E entity) {
/*  83 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  88 */     return getClass().getSimpleName();
/*     */   }
/*     */   
/*     */   protected boolean hasRequiredMemoryState(E entity) {
/*  92 */     for (Map.Entry<MemoryModuleType<?>, MemoryModuleState> entry : this.requiredMemoryStates.entrySet()) {
/*  93 */       MemoryModuleType<?> memoryModuleType = entry.getKey();
/*  94 */       MemoryModuleState memoryModuleState = entry.getValue();
/*  95 */       if (!entity.getBrain().isMemoryInState(memoryModuleType, memoryModuleState)) {
/*  96 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 100 */     return true; } public enum Status { STOPPED, RUNNING; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\MultiTickTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */