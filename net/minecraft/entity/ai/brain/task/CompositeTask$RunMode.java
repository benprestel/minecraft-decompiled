/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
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
/*     */ public enum RunMode
/*     */ {
/*     */   RUN_ONE
/*     */   {
/*     */     public <E extends LivingEntity> void run(Stream<Task<? super E>> tasks, ServerWorld world, E entity, long time) {
/* 115 */       tasks.filter(task -> (task.getStatus() == MultiTickTask.Status.STOPPED)).filter(task -> task.tryStarting(serverWorld, livingEntity, l)).findFirst();
/*     */     }
/*     */   },
/*     */   TRY_ALL
/*     */   {
/*     */     public <E extends LivingEntity> void run(Stream<Task<? super E>> tasks, ServerWorld world, E entity, long time) {
/* 121 */       tasks.filter(task -> (task.getStatus() == MultiTickTask.Status.STOPPED)).forEach(task -> task.tryStarting(serverWorld, livingEntity, l));
/*     */     }
/*     */   };
/*     */   
/*     */   public abstract <E extends LivingEntity> void run(Stream<Task<? super E>> paramStream, ServerWorld paramServerWorld, E paramE, long paramLong);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\CompositeTask$RunMode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */