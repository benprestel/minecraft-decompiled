/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ import net.minecraft.util.math.random.Random;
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
/*    */ public final class Interval
/*    */ {
/*    */   private final UniformIntProvider interval;
/*    */   private int remainingTicks;
/*    */   
/*    */   public Interval(UniformIntProvider interval) {
/* 48 */     if (interval.getMin() <= 1) {
/* 49 */       throw new IllegalArgumentException();
/*    */     }
/* 51 */     this.interval = interval;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRun(Random random) {
/* 56 */     if (this.remainingTicks == 0) {
/* 57 */       this.remainingTicks = this.interval.get(random) - 1;
/* 58 */       return false;
/*    */     } 
/* 60 */     return (--this.remainingTicks == 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\LookAtMobWithIntervalTask$Interval.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */