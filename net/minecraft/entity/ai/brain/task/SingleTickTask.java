/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public abstract class SingleTickTask<E extends LivingEntity>
/*    */   implements Task<E>, TaskRunnable<E> {
/*    */   private MultiTickTask.Status status = MultiTickTask.Status.STOPPED;
/*    */   
/*    */   public final MultiTickTask.Status getStatus() {
/* 11 */     return this.status;
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean tryStarting(ServerWorld world, E entity, long time) {
/* 16 */     if (trigger(world, entity, time)) {
/* 17 */       this.status = MultiTickTask.Status.RUNNING;
/* 18 */       return true;
/*    */     } 
/* 20 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void tick(ServerWorld world, E entity, long time) {
/* 26 */     stop(world, entity, time);
/*    */   }
/*    */ 
/*    */   
/*    */   public final void stop(ServerWorld world, E entity, long time) {
/* 31 */     this.status = MultiTickTask.Status.STOPPED;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 36 */     return getClass().getSimpleName();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\SingleTickTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */