/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.brain.task.StayAboveWaterTask;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends StayAboveWaterTask<CreakingEntity>
/*    */ {
/*    */   null(float f) {
/*    */     super(f);
/*    */   }
/*    */   
/*    */   protected boolean shouldRun(ServerWorld serverWorld, CreakingEntity creakingEntity) {
/* 52 */     return (creakingEntity.isUnrooted() && super.shouldRun(serverWorld, creakingEntity));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\CreakingBrain$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */