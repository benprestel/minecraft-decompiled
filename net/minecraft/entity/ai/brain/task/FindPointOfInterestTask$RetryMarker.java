/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import net.minecraft.util.math.random.Random;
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
/*     */ class RetryMarker
/*     */ {
/*     */   private static final int MIN_DELAY = 40;
/*     */   private static final int MAX_EXTRA_DELAY = 80;
/*     */   private static final int ATTEMPT_DURATION = 400;
/*     */   private final Random random;
/*     */   private long previousAttemptAt;
/*     */   private long nextScheduledAttemptAt;
/*     */   private int currentDelay;
/*     */   
/*     */   RetryMarker(Random random, long time) {
/* 148 */     this.random = random;
/* 149 */     setAttemptTime(time);
/*     */   }
/*     */   
/*     */   public void setAttemptTime(long time) {
/* 153 */     this.previousAttemptAt = time;
/* 154 */     int i = this.currentDelay + this.random.nextInt(40) + 40;
/* 155 */     this.currentDelay = Math.min(i, 400);
/* 156 */     this.nextScheduledAttemptAt = time + this.currentDelay;
/*     */   }
/*     */   
/*     */   public boolean isAttempting(long time) {
/* 160 */     return (time - this.previousAttemptAt < 400L);
/*     */   }
/*     */   
/*     */   public boolean shouldRetry(long time) {
/* 164 */     return (time >= this.nextScheduledAttemptAt);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 169 */     return "RetryMarker{, previousAttemptAt=" + this.previousAttemptAt + ", nextScheduledAttemptAt=" + this.nextScheduledAttemptAt + ", currentDelay=" + this.currentDelay + "}";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\FindPointOfInterestTask$RetryMarker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */