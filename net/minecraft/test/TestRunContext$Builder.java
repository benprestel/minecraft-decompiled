/*     */ package net.minecraft.test;
/*     */ 
/*     */ import java.util.Collection;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private final ServerWorld world;
/*     */   private final TestManager manager;
/*     */   private TestRunContext.Batcher batcher;
/*     */   private TestRunContext.TestStructureSpawner reuseSpawner;
/*     */   private TestRunContext.TestStructureSpawner initialSpawner;
/*     */   private final Collection<GameTestBatch> batches;
/*     */   private boolean stopAfterFailure;
/*     */   
/*     */   private Builder(Collection<GameTestBatch> batches, ServerWorld world) {
/* 192 */     this.manager = TestManager.INSTANCE; this.batcher = Batches.defaultBatcher(); this.reuseSpawner = TestRunContext.TestStructureSpawner.REUSE; this.initialSpawner = TestRunContext.TestStructureSpawner.NOOP; this.stopAfterFailure = false; this.batches = batches;
/* 193 */     this.world = world;
/*     */   }
/*     */   
/*     */   public static Builder of(Collection<GameTestBatch> batches, ServerWorld world) {
/* 197 */     return new Builder(batches, world);
/*     */   }
/*     */   
/*     */   public static Builder ofStates(Collection<GameTestState> states, ServerWorld world) {
/* 201 */     return of(Batches.defaultBatcher().batch(states), world);
/*     */   }
/*     */   
/*     */   public Builder stopAfterFailure(boolean stopAfterFailure) {
/* 205 */     this.stopAfterFailure = stopAfterFailure;
/* 206 */     return this;
/*     */   }
/*     */   
/*     */   public Builder initialSpawner(TestRunContext.TestStructureSpawner initialSpawner) {
/* 210 */     this.initialSpawner = initialSpawner;
/* 211 */     return this;
/*     */   }
/*     */   
/*     */   public Builder reuseSpawner(TestStructurePlacer reuseSpawner) {
/* 215 */     this.reuseSpawner = reuseSpawner;
/* 216 */     return this;
/*     */   }
/*     */   
/*     */   public Builder batcher(TestRunContext.Batcher batcher) {
/* 220 */     this.batcher = batcher;
/* 221 */     return this;
/*     */   }
/*     */   
/*     */   public TestRunContext build() {
/* 225 */     return new TestRunContext(this.batcher, this.batches, this.world, this.manager, this.reuseSpawner, this.initialSpawner, this.stopAfterFailure);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestRunContext$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */