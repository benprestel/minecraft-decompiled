/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.collection.WeightedList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CompositeTask<E extends LivingEntity>
/*     */   implements Task<E>
/*     */ {
/*     */   private final Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState;
/*     */   private final Set<MemoryModuleType<?>> memoriesToForgetWhenStopped;
/*     */   private final Order order;
/*     */   private final RunMode runMode;
/*     */   private final WeightedList<Task<? super E>> tasks;
/*     */   private MultiTickTask.Status status;
/*     */   
/*     */   public CompositeTask(Map<MemoryModuleType<?>, MemoryModuleState> requiredMemoryState, Set<MemoryModuleType<?>> memoriesToForgetWhenStopped, Order order, RunMode runMode, List<Pair<? extends Task<? super E>, Integer>> tasks) {
/*  32 */     this.tasks = new WeightedList(); this.status = MultiTickTask.Status.STOPPED; this.requiredMemoryState = requiredMemoryState;
/*  33 */     this.memoriesToForgetWhenStopped = memoriesToForgetWhenStopped;
/*  34 */     this.order = order;
/*  35 */     this.runMode = runMode;
/*  36 */     tasks.forEach(task -> this.tasks.add(task.getFirst(), ((Integer)task.getSecond()).intValue()));
/*     */   }
/*     */ 
/*     */   
/*     */   public MultiTickTask.Status getStatus() {
/*  41 */     return this.status;
/*     */   }
/*     */   
/*     */   private boolean shouldStart(E entity) {
/*  45 */     for (Map.Entry<MemoryModuleType<?>, MemoryModuleState> entry : this.requiredMemoryState.entrySet()) {
/*  46 */       MemoryModuleType<?> memoryModuleType = entry.getKey();
/*  47 */       MemoryModuleState memoryModuleState = entry.getValue();
/*  48 */       if (!entity.getBrain().isMemoryInState(memoryModuleType, memoryModuleState)) {
/*  49 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  53 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean tryStarting(ServerWorld world, E entity, long time) {
/*  58 */     if (shouldStart(entity)) {
/*  59 */       this.status = MultiTickTask.Status.RUNNING;
/*  60 */       this.order.apply(this.tasks);
/*  61 */       this.runMode.run(this.tasks.stream(), world, entity, time);
/*  62 */       return true;
/*     */     } 
/*  64 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void tick(ServerWorld world, E entity, long time) {
/*  70 */     this.tasks.stream().filter(task -> (task.getStatus() == MultiTickTask.Status.RUNNING)).forEach(task -> task.tick(serverWorld, livingEntity, l));
/*  71 */     if (this.tasks.stream().noneMatch(task -> (task.getStatus() == MultiTickTask.Status.RUNNING))) {
/*  72 */       stop(world, entity, time);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final void stop(ServerWorld world, E entity, long time) {
/*  78 */     this.status = MultiTickTask.Status.STOPPED;
/*  79 */     this.tasks.stream().filter(task -> (task.getStatus() == MultiTickTask.Status.RUNNING)).forEach(task -> task.stop(serverWorld, livingEntity, l));
/*  80 */     Objects.requireNonNull(entity.getBrain()); this.memoriesToForgetWhenStopped.forEach(entity.getBrain()::forget);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  85 */     return getClass().getSimpleName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/*  92 */     Set<? extends Task<? super E>> set = (Set<? extends Task<? super E>>)this.tasks.stream().filter(task -> (task.getStatus() == MultiTickTask.Status.RUNNING)).collect(Collectors.toSet());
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
/* 122 */     return "(" + getClass().getSimpleName() + "): " + String.valueOf(set);
/*     */   }
/*     */   
/*     */   public enum Order {
/*     */     ORDERED((String)(list -> {
/*     */       
/*     */       })),
/*     */     SHUFFLED((String)WeightedList::shuffle);
/*     */     private final Consumer<WeightedList<?>> listModifier;
/*     */     
/*     */     Order(Consumer<WeightedList<?>> listModifier) {
/*     */       this.listModifier = listModifier;
/*     */     }
/*     */     
/*     */     public void apply(WeightedList<?> list) {
/*     */       this.listModifier.accept(list);
/*     */     }
/*     */   }
/*     */   
/*     */   public enum RunMode {
/*     */     RUN_ONE {
/*     */       public <E extends LivingEntity> void run(Stream<Task<? super E>> tasks, ServerWorld world, E entity, long time) {
/*     */         tasks.filter(task -> (task.getStatus() == MultiTickTask.Status.STOPPED)).filter(task -> task.tryStarting(serverWorld, livingEntity, l)).findFirst();
/*     */       }
/*     */     },
/*     */     TRY_ALL {
/*     */       public <E extends LivingEntity> void run(Stream<Task<? super E>> tasks, ServerWorld world, E entity, long time) {
/*     */         tasks.filter(task -> (task.getStatus() == MultiTickTask.Status.STOPPED)).forEach(task -> task.tryStarting(serverWorld, livingEntity, l));
/*     */       }
/*     */     };
/*     */     
/*     */     public abstract <E extends LivingEntity> void run(Stream<Task<? super E>> param1Stream, ServerWorld param1ServerWorld, E param1E, long param1Long);
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public <E extends LivingEntity> void run(Stream<Task<? super E>> tasks, ServerWorld world, E entity, long time) {
/*     */       tasks.filter(task -> (task.getStatus() == MultiTickTask.Status.STOPPED)).filter(task -> task.tryStarting(serverWorld, livingEntity, l)).findFirst();
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public <E extends LivingEntity> void run(Stream<Task<? super E>> tasks, ServerWorld world, E entity, long time) {
/*     */       tasks.filter(task -> (task.getStatus() == MultiTickTask.Status.STOPPED)).forEach(task -> task.tryStarting(serverWorld, livingEntity, l));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\CompositeTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */