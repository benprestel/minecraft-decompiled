/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.util.TimeHelper;
/*    */ 
/*    */ public class TickManager
/*    */ {
/*    */   public static final float MIN_TICK_RATE = 1.0F;
/*    */   protected float tickRate = 20.0F;
/*    */   protected long nanosPerTick = TimeHelper.SECOND_IN_NANOS / 20L;
/*    */   protected int stepTicks = 0;
/*    */   protected boolean shouldTick = true;
/*    */   protected boolean frozen = false;
/*    */   
/*    */   public void setTickRate(float tickRate) {
/* 16 */     this.tickRate = Math.max(tickRate, 1.0F);
/* 17 */     this.nanosPerTick = (long)(TimeHelper.SECOND_IN_NANOS / this.tickRate);
/*    */   }
/*    */   
/*    */   public float getTickRate() {
/* 21 */     return this.tickRate;
/*    */   }
/*    */   
/*    */   public float getMillisPerTick() {
/* 25 */     return (float)this.nanosPerTick / (float)TimeHelper.MILLI_IN_NANOS;
/*    */   }
/*    */   
/*    */   public long getNanosPerTick() {
/* 29 */     return this.nanosPerTick;
/*    */   }
/*    */   
/*    */   public boolean shouldTick() {
/* 33 */     return this.shouldTick;
/*    */   }
/*    */   
/*    */   public boolean isStepping() {
/* 37 */     return (this.stepTicks > 0);
/*    */   }
/*    */   
/*    */   public void setStepTicks(int stepTicks) {
/* 41 */     this.stepTicks = stepTicks;
/*    */   }
/*    */   
/*    */   public int getStepTicks() {
/* 45 */     return this.stepTicks;
/*    */   }
/*    */   
/*    */   public void setFrozen(boolean frozen) {
/* 49 */     this.frozen = frozen;
/*    */   }
/*    */   
/*    */   public boolean isFrozen() {
/* 53 */     return this.frozen;
/*    */   }
/*    */   
/*    */   public void step() {
/* 57 */     this.shouldTick = (!this.frozen || this.stepTicks > 0);
/* 58 */     if (this.stepTicks > 0) {
/* 59 */       this.stepTicks--;
/*    */     }
/*    */   }
/*    */   
/*    */   public boolean shouldSkipTick(Entity entity) {
/* 64 */     return (!shouldTick() && !(entity instanceof net.minecraft.entity.player.PlayerEntity) && entity.getPlayerPassengers() <= 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\TickManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */