/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.LongArraySet;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TestRunContext
/*     */ {
/*     */   public static final int DEFAULT_TESTS_PER_ROW = 8;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   final ServerWorld world;
/*     */   private final TestManager manager;
/*     */   private final List<GameTestState> states;
/*     */   private ImmutableList<GameTestBatch> batches;
/*     */   final List<BatchListener> batchListeners;
/*     */   private final List<GameTestState> toBeRetried;
/*     */   private final Batcher batcher;
/*     */   private boolean stopped;
/*     */   @Nullable
/*     */   private RegistryEntry<TestEnvironmentDefinition> environment;
/*     */   private final TestStructureSpawner reuseSpawner;
/*     */   private final TestStructureSpawner initialSpawner;
/*     */   final boolean stopAfterFailure;
/*     */   
/*     */   protected TestRunContext(Batcher batcher, Collection<GameTestBatch> batches, ServerWorld world, TestManager manager, TestStructureSpawner reuseSpawner, TestStructureSpawner initialSpawner, boolean stopAfterFailure) {
/*  46 */     this.batchListeners = Lists.newArrayList(); this.toBeRetried = Lists.newArrayList(); this.stopped = true; this.world = world;
/*  47 */     this.manager = manager;
/*  48 */     this.batcher = batcher;
/*  49 */     this.reuseSpawner = reuseSpawner;
/*  50 */     this.initialSpawner = initialSpawner;
/*  51 */     this.batches = ImmutableList.copyOf(batches);
/*  52 */     this.stopAfterFailure = stopAfterFailure;
/*  53 */     this.states = (List<GameTestState>)this.batches.stream().flatMap(batch -> batch.states().stream()).collect(Util.toArrayList());
/*  54 */     manager.setRunContext(this);
/*  55 */     this.states.forEach(state -> state.addListener(new StructureTestListener()));
/*     */   }
/*     */   
/*     */   public List<GameTestState> getStates() {
/*  59 */     return this.states;
/*     */   }
/*     */   
/*     */   public void start() {
/*  63 */     this.stopped = false;
/*  64 */     runBatch(0);
/*     */   }
/*     */   
/*     */   public void clear() {
/*  68 */     this.stopped = true;
/*  69 */     if (this.environment != null) {
/*  70 */       clearEnvironment();
/*     */     }
/*     */   }
/*     */   
/*     */   public void retry(GameTestState state) {
/*  75 */     GameTestState gameTestState = state.copy();
/*  76 */     state.streamListeners().forEach(listener -> listener.onRetry(gameTestState, gameTestState2, this));
/*  77 */     this.states.add(gameTestState);
/*  78 */     this.toBeRetried.add(gameTestState);
/*  79 */     if (this.stopped) {
/*  80 */       onFinish();
/*     */     }
/*     */   }
/*     */   
/*     */   void runBatch(int batchIndex) {
/*  85 */     if (batchIndex >= this.batches.size()) {
/*  86 */       clearEnvironment();
/*  87 */       onFinish(); return;
/*     */     } 
/*  89 */     GameTestBatch gameTestBatch = (GameTestBatch)this.batches.get(batchIndex);
/*  90 */     this.reuseSpawner.onBatch(this.world);
/*  91 */     this.initialSpawner.onBatch(this.world);
/*  92 */     Collection<GameTestState> collection = prepareStructures(gameTestBatch.states());
/*  93 */     LOGGER.info("Running test environment '{}' batch {} ({} tests)...", new Object[] { gameTestBatch.environment().getIdAsString(), Integer.valueOf(gameTestBatch.index()), Integer.valueOf(collection.size()) });
/*  94 */     if (this.environment != gameTestBatch.environment()) {
/*  95 */       clearEnvironment();
/*  96 */       this.environment = gameTestBatch.environment();
/*  97 */       ((TestEnvironmentDefinition)this.environment.value()).setup(this.world);
/*     */     } 
/*     */     
/* 100 */     this.batchListeners.forEach(listener -> listener.onStarted(gameTestBatch));
/* 101 */     TestSet testSet = new TestSet();
/* 102 */     Objects.requireNonNull(testSet); collection.forEach(testSet::add);
/* 103 */     testSet.addListener(new TestListener(this, testSet, gameTestBatch, batchIndex) {
/*     */           private void onFinished() {
/* 105 */             if (this.field_48482.isDone()) {
/* 106 */               this.field_48484.batchListeners.forEach(listener -> listener.onFinished(gameTestBatch));
/* 107 */               LongArraySet longArraySet = new LongArraySet(this.field_48484.world.getForcedChunks());
/* 108 */               longArraySet.forEach(chunkPos -> this.field_48484.world.setChunkForced(ChunkPos.getPackedX(chunkPos), ChunkPos.getPackedZ(chunkPos), false));
/* 109 */               this.field_48484.runBatch(this.field_48483 + 1);
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void onStarted(GameTestState test) {}
/*     */ 
/*     */           
/*     */           public void onPassed(GameTestState test, TestRunContext context) {
/* 119 */             onFinished();
/*     */           }
/*     */ 
/*     */           
/*     */           public void onFailed(GameTestState test, TestRunContext context) {
/* 124 */             if (this.field_48484.stopAfterFailure) {
/* 125 */               this.field_48484.clearEnvironment();
/* 126 */               LongArraySet longArraySet = new LongArraySet(this.field_48484.world.getForcedChunks());
/* 127 */               longArraySet.forEach(chunkPos -> this.field_48484.world.setChunkForced(ChunkPos.getPackedX(chunkPos), ChunkPos.getPackedZ(chunkPos), false));
/* 128 */               TestManager.INSTANCE.clear();
/*     */             } else {
/* 130 */               onFinished();
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) {}
/*     */         });
/* 138 */     Objects.requireNonNull(this.manager); collection.forEach(this.manager::start);
/*     */   }
/*     */ 
/*     */   
/*     */   void clearEnvironment() {
/* 143 */     if (this.environment != null) {
/* 144 */       ((TestEnvironmentDefinition)this.environment.value()).teardown(this.world);
/* 145 */       this.environment = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void onFinish() {
/* 150 */     if (!this.toBeRetried.isEmpty()) {
/* 151 */       LOGGER.info("Starting re-run of tests: {}", this.toBeRetried.stream().map(state -> state.getId().toString()).collect(Collectors.joining(", ")));
/* 152 */       this.batches = ImmutableList.copyOf(this.batcher.batch(this.toBeRetried));
/* 153 */       this.toBeRetried.clear();
/* 154 */       this.stopped = false;
/* 155 */       runBatch(0);
/*     */     } else {
/* 157 */       this.batches = ImmutableList.of();
/* 158 */       this.stopped = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addBatchListener(BatchListener batchListener) {
/* 163 */     this.batchListeners.add(batchListener);
/*     */   }
/*     */   
/*     */   private Collection<GameTestState> prepareStructures(Collection<GameTestState> oldStates) {
/* 167 */     return oldStates.stream().map(this::prepareStructure).flatMap(Optional::stream).toList();
/*     */   }
/*     */   
/*     */   private Optional<GameTestState> prepareStructure(GameTestState oldState) {
/* 171 */     return (oldState.getPos() == null) ? this.initialSpawner.spawnStructure(oldState) : this.reuseSpawner.spawnStructure(oldState);
/*     */   }
/*     */   
/*     */   public static void clearDebugMarkers(ServerWorld world) {
/* 175 */     DebugInfoSender.clearGameTestMarkers(world);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private final ServerWorld world;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 192 */     private final TestManager manager = TestManager.INSTANCE; private TestRunContext.Batcher batcher = Batches.defaultBatcher(); private TestRunContext.TestStructureSpawner reuseSpawner = TestRunContext.TestStructureSpawner.REUSE; private TestRunContext.TestStructureSpawner initialSpawner = TestRunContext.TestStructureSpawner.NOOP; private final Collection<GameTestBatch> batches; private Builder(Collection<GameTestBatch> batches, ServerWorld world) { this.batches = batches;
/* 193 */       this.world = world; }
/*     */     
/*     */     private boolean stopAfterFailure = false;
/*     */     public static Builder of(Collection<GameTestBatch> batches, ServerWorld world) {
/* 197 */       return new Builder(batches, world);
/*     */     }
/*     */     
/*     */     public static Builder ofStates(Collection<GameTestState> states, ServerWorld world) {
/* 201 */       return of(Batches.defaultBatcher().batch(states), world);
/*     */     }
/*     */     
/*     */     public Builder stopAfterFailure(boolean stopAfterFailure) {
/* 205 */       this.stopAfterFailure = stopAfterFailure;
/* 206 */       return this;
/*     */     }
/*     */     
/*     */     public Builder initialSpawner(TestRunContext.TestStructureSpawner initialSpawner) {
/* 210 */       this.initialSpawner = initialSpawner;
/* 211 */       return this;
/*     */     }
/*     */     
/*     */     public Builder reuseSpawner(TestStructurePlacer reuseSpawner) {
/* 215 */       this.reuseSpawner = reuseSpawner;
/* 216 */       return this;
/*     */     }
/*     */     
/*     */     public Builder batcher(TestRunContext.Batcher batcher) {
/* 220 */       this.batcher = batcher;
/* 221 */       return this;
/*     */     }
/*     */     
/*     */     public TestRunContext build() {
/* 225 */       return new TestRunContext(this.batcher, this.batches, this.world, this.manager, this.reuseSpawner, this.initialSpawner, this.stopAfterFailure);
/*     */     } }
/*     */   public static interface TestStructureSpawner { public static final TestStructureSpawner REUSE;
/*     */     
/*     */     static {
/* 230 */       REUSE = (oldState -> Optional.<GameTestState>ofNullable(oldState.init()).map(()));
/*     */     }
/*     */     
/*     */     public static final TestStructureSpawner NOOP = oldState -> Optional.empty();
/*     */     
/*     */     default void onBatch(ServerWorld world) {}
/*     */     
/*     */     Optional<GameTestState> spawnStructure(GameTestState param1GameTestState); }
/*     */ 
/*     */   
/*     */   public static interface Batcher {
/*     */     Collection<GameTestBatch> batch(Collection<GameTestState> param1Collection);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestRunContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */