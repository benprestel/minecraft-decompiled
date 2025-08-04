/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class WaitTask implements Task<LivingEntity> {
/*    */   private final int minRunTime;
/*    */   private final int maxRunTime;
/*    */   private MultiTickTask.Status status;
/*    */   private long waitUntil;
/*    */   
/*    */   public WaitTask(int minRunTime, int maxRunTime) {
/* 13 */     this.status = MultiTickTask.Status.STOPPED; this.minRunTime = minRunTime;
/* 14 */     this.maxRunTime = maxRunTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public MultiTickTask.Status getStatus() {
/* 19 */     return this.status;
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean tryStarting(ServerWorld world, LivingEntity entity, long time) {
/* 24 */     this.status = MultiTickTask.Status.RUNNING;
/* 25 */     int i = this.minRunTime + world.getRandom().nextInt(this.maxRunTime + 1 - this.minRunTime);
/* 26 */     this.waitUntil = time + i;
/* 27 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public final void tick(ServerWorld world, LivingEntity entity, long time) {
/* 32 */     if (time > this.waitUntil) {
/* 33 */       stop(world, entity, time);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public final void stop(ServerWorld world, LivingEntity entity, long time) {
/* 39 */     this.status = MultiTickTask.Status.STOPPED;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 44 */     return getClass().getSimpleName();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\WaitTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */