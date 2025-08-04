/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ public class AnimationState {
/*    */   private static final int STOPPED = -2147483648;
/*    */   private int startTick = Integer.MIN_VALUE;
/*    */   
/*    */   public void start(int tick) {
/* 10 */     this.startTick = tick;
/*    */   }
/*    */   
/*    */   public void startIfNotRunning(int tick) {
/* 14 */     if (!isRunning()) {
/* 15 */       start(tick);
/*    */     }
/*    */   }
/*    */   
/*    */   public void setRunning(boolean running, int tick) {
/* 20 */     if (running) {
/* 21 */       startIfNotRunning(tick);
/*    */     } else {
/* 23 */       stop();
/*    */     } 
/*    */   }
/*    */   
/*    */   public void stop() {
/* 28 */     this.startTick = Integer.MIN_VALUE;
/*    */   }
/*    */   
/*    */   public void run(Consumer<AnimationState> consumer) {
/* 32 */     if (isRunning()) {
/* 33 */       consumer.accept(this);
/*    */     }
/*    */   }
/*    */   
/*    */   public void skip(int ticks, float speedMultiplier) {
/* 38 */     if (!isRunning())
/* 39 */       return;  this.startTick -= (int)(ticks * speedMultiplier);
/*    */   }
/*    */ 
/*    */   
/*    */   public long getTimeInMilliseconds(float age) {
/* 44 */     float f = age - this.startTick;
/* 45 */     return (long)(f * 50.0F);
/*    */   }
/*    */   
/*    */   public boolean isRunning() {
/* 49 */     return (this.startTick != Integer.MIN_VALUE);
/*    */   }
/*    */   
/*    */   public void copyFrom(AnimationState state) {
/* 53 */     this.startTick = state.startTick;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\AnimationState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */