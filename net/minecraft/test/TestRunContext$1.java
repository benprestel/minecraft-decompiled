/*     */ package net.minecraft.test;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.LongArraySet;
/*     */ import net.minecraft.util.math.ChunkPos;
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
/*     */ class null
/*     */   implements TestListener
/*     */ {
/*     */   null(TestRunContext testRunContext, TestSet testSet, GameTestBatch gameTestBatch, int i) {}
/*     */   
/*     */   private void onFinished() {
/* 105 */     if (this.field_48482.isDone()) {
/* 106 */       this.field_48484.batchListeners.forEach(listener -> listener.onFinished(gameTestBatch));
/* 107 */       LongArraySet longArraySet = new LongArraySet(this.field_48484.world.getForcedChunks());
/* 108 */       longArraySet.forEach(chunkPos -> this.field_48484.world.setChunkForced(ChunkPos.getPackedX(chunkPos), ChunkPos.getPackedZ(chunkPos), false));
/* 109 */       this.field_48484.runBatch(this.field_48483 + 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onStarted(GameTestState test) {}
/*     */ 
/*     */   
/*     */   public void onPassed(GameTestState test, TestRunContext context) {
/* 119 */     onFinished();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onFailed(GameTestState test, TestRunContext context) {
/* 124 */     if (this.field_48484.stopAfterFailure) {
/* 125 */       this.field_48484.clearEnvironment();
/* 126 */       LongArraySet longArraySet = new LongArraySet(this.field_48484.world.getForcedChunks());
/* 127 */       longArraySet.forEach(chunkPos -> this.field_48484.world.setChunkForced(ChunkPos.getPackedX(chunkPos), ChunkPos.getPackedZ(chunkPos), false));
/* 128 */       TestManager.INSTANCE.clear();
/*     */     } else {
/* 130 */       onFinished();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestRunContext$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */