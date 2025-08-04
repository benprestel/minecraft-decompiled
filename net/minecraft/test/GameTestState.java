/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.google.common.base.Stopwatch;
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.objects.Object2LongMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class GameTestState
/*     */ {
/*     */   private final RegistryEntry.Reference<TestInstance> instanceEntry;
/*     */   @Nullable
/*     */   private BlockPos testBlockPos;
/*     */   private final ServerWorld world;
/*     */   private final Collection<TestListener> listeners;
/*     */   private final int tickLimit;
/*     */   private final Collection<TimedTaskRunner> timedTaskRunners;
/*     */   private final Object2LongMap<Runnable> ticksByRunnables;
/*     */   private boolean initialized;
/*     */   private boolean tickedOnce;
/*     */   private int tick;
/*     */   private boolean started;
/*     */   private final TestAttemptConfig testAttemptConfig;
/*     */   private final Stopwatch stopwatch;
/*     */   private boolean completed;
/*     */   private final BlockRotation rotation;
/*     */   @Nullable
/*     */   private TestException exception;
/*     */   @Nullable
/*     */   private TestInstanceBlockEntity blockEntity;
/*     */   
/*     */   public GameTestState(RegistryEntry.Reference<TestInstance> instanceEntry, BlockRotation rotation, ServerWorld world, TestAttemptConfig testAttemptConfig) {
/*  54 */     this.listeners = Lists.newArrayList(); this.timedTaskRunners = Lists.newCopyOnWriteArrayList(); this.ticksByRunnables = (Object2LongMap<Runnable>)new Object2LongOpenHashMap(); this.stopwatch = Stopwatch.createUnstarted(); this.instanceEntry = instanceEntry;
/*  55 */     this.world = world;
/*  56 */     this.testAttemptConfig = testAttemptConfig;
/*  57 */     this.tickLimit = ((TestInstance)instanceEntry.value()).getMaxTicks();
/*  58 */     this.rotation = rotation;
/*     */   }
/*     */   
/*     */   public void setTestBlockPos(@Nullable BlockPos testBlockPos) {
/*  62 */     this.testBlockPos = testBlockPos;
/*     */   }
/*     */   
/*     */   public GameTestState startCountdown(int additionalExpectedStopTime) {
/*  66 */     this.tick = -(((TestInstance)this.instanceEntry.value()).getSetupTicks() + additionalExpectedStopTime + 1);
/*  67 */     return this;
/*     */   }
/*     */   
/*     */   public void initializeImmediately() {
/*  71 */     if (this.initialized)
/*  72 */       return;  TestInstanceBlockEntity testInstanceBlockEntity = getTestInstanceBlockEntity();
/*  73 */     if (!testInstanceBlockEntity.placeStructure()) {
/*  74 */       fail((Text)Text.translatable("test.error.structure.failure", new Object[] { testInstanceBlockEntity.getTestName().getString() }));
/*     */     }
/*     */     
/*  77 */     this.initialized = true;
/*  78 */     testInstanceBlockEntity.placeBarriers();
/*  79 */     BlockBox blockBox = testInstanceBlockEntity.getBlockBox();
/*  80 */     this.world.getBlockTickScheduler().clearNextTicks(blockBox);
/*  81 */     this.world.clearUpdatesInArea(blockBox);
/*  82 */     this.listeners.forEach(listener -> listener.onStarted(this));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick(TestRunContext context) {
/*  87 */     if (isCompleted())
/*  88 */       return;  if (!this.initialized) {
/*  89 */       fail((Text)Text.translatable("test.error.ticking_without_structure"));
/*     */     }
/*     */     
/*  92 */     if (this.blockEntity == null) {
/*  93 */       fail((Text)Text.translatable("test.error.missing_block_entity"));
/*     */     }
/*     */     
/*  96 */     if (this.exception != null) {
/*  97 */       complete();
/*     */     }
/*     */     
/* 100 */     Objects.requireNonNull(this.world); if (!this.tickedOnce && !this.blockEntity.getBlockBox().streamChunkPos().allMatch(this.world::shouldTickTestAt))
/* 101 */       return;  this.tickedOnce = true;
/* 102 */     tickTests();
/* 103 */     if (isCompleted()) {
/* 104 */       if (this.exception != null) {
/* 105 */         this.listeners.forEach(listener -> listener.onFailed(this, testRunContext));
/*     */       } else {
/* 107 */         this.listeners.forEach(listener -> listener.onPassed(this, testRunContext));
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void tickTests() {
/* 115 */     this.tick++;
/* 116 */     if (this.tick < 0)
/* 117 */       return;  if (!this.started) {
/* 118 */       start();
/*     */     }
/*     */     
/* 121 */     ObjectIterator<Object2LongMap.Entry<Runnable>> objectIterator = this.ticksByRunnables.object2LongEntrySet().iterator();
/*     */     
/* 123 */     while (objectIterator.hasNext()) {
/* 124 */       Object2LongMap.Entry<Runnable> entry = (Object2LongMap.Entry<Runnable>)objectIterator.next();
/* 125 */       if (entry.getLongValue() <= this.tick) {
/*     */         try {
/* 127 */           ((Runnable)entry.getKey()).run();
/* 128 */         } catch (TestException testException) {
/* 129 */           fail(testException);
/* 130 */         } catch (Exception exception) {
/* 131 */           fail(new UnknownTestException(exception));
/*     */         } 
/*     */         
/* 134 */         objectIterator.remove();
/*     */       } 
/*     */     } 
/*     */     
/* 138 */     if (this.tick > this.tickLimit) {
/* 139 */       if (this.timedTaskRunners.isEmpty()) {
/* 140 */         fail(new TickLimitExceededException((Text)Text.translatable("test.error.timeout.no_result", new Object[] { Integer.valueOf(((TestInstance)this.instanceEntry.value()).getMaxTicks()) })));
/*     */       } else {
/* 142 */         this.timedTaskRunners.forEach(runner -> runner.runReported(this.tick));
/* 143 */         if (this.exception == null) {
/* 144 */           fail(new TickLimitExceededException((Text)Text.translatable("test.error.timeout.no_sequences_finished", new Object[] { Integer.valueOf(((TestInstance)this.instanceEntry.value()).getMaxTicks()) })));
/*     */         }
/*     */       } 
/*     */     } else {
/* 148 */       this.timedTaskRunners.forEach(runner -> runner.runSilently(this.tick));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void start() {
/* 154 */     if (this.started)
/* 155 */       return;  this.started = true;
/* 156 */     getTestInstanceBlockEntity().setRunning();
/*     */     
/*     */     try {
/* 159 */       ((TestInstance)this.instanceEntry.value()).start(new TestContext(this));
/* 160 */     } catch (TestException testException) {
/* 161 */       fail(testException);
/* 162 */     } catch (Exception exception) {
/* 163 */       fail(new UnknownTestException(exception));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void runAtTick(long tick, Runnable runnable) {
/* 169 */     this.ticksByRunnables.put(runnable, tick);
/*     */   }
/*     */   
/*     */   public Identifier getId() {
/* 173 */     return this.instanceEntry.registryKey().getValue();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public BlockPos getPos() {
/* 178 */     return this.testBlockPos;
/*     */   }
/*     */   
/*     */   public BlockPos getOrigin() {
/* 182 */     return this.blockEntity.getStartPos();
/*     */   }
/*     */   
/*     */   public Box getBoundingBox() {
/* 186 */     TestInstanceBlockEntity testInstanceBlockEntity = getTestInstanceBlockEntity();
/* 187 */     return testInstanceBlockEntity.getBox();
/*     */   }
/*     */   
/*     */   public TestInstanceBlockEntity getTestInstanceBlockEntity() {
/* 191 */     if (this.blockEntity == null) {
/* 192 */       if (this.testBlockPos == null) {
/* 193 */         throw new IllegalStateException("This GameTestInfo has no position");
/*     */       }
/*     */       
/* 196 */       BlockEntity blockEntity = this.world.getBlockEntity(this.testBlockPos); if (blockEntity instanceof TestInstanceBlockEntity) { TestInstanceBlockEntity testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/* 197 */         this.blockEntity = testInstanceBlockEntity; }
/*     */ 
/*     */       
/* 200 */       if (this.blockEntity == null) {
/* 201 */         throw new IllegalStateException("Could not find a test instance block entity at the given coordinate " + String.valueOf(this.testBlockPos));
/*     */       }
/*     */     } 
/*     */     
/* 205 */     return this.blockEntity;
/*     */   }
/*     */   
/*     */   public ServerWorld getWorld() {
/* 209 */     return this.world;
/*     */   }
/*     */   
/*     */   public boolean isPassed() {
/* 213 */     return (this.completed && this.exception == null);
/*     */   }
/*     */   
/*     */   public boolean isFailed() {
/* 217 */     return (this.exception != null);
/*     */   }
/*     */   
/*     */   public boolean isStarted() {
/* 221 */     return this.started;
/*     */   }
/*     */   
/*     */   public boolean isCompleted() {
/* 225 */     return this.completed;
/*     */   }
/*     */   
/*     */   public long getElapsedMilliseconds() {
/* 229 */     return this.stopwatch.elapsed(TimeUnit.MILLISECONDS);
/*     */   }
/*     */   
/*     */   private void complete() {
/* 233 */     if (!this.completed) {
/* 234 */       this.completed = true;
/* 235 */       if (this.stopwatch.isRunning()) {
/* 236 */         this.stopwatch.stop();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void completeIfSuccessful() {
/* 242 */     if (this.exception == null) {
/* 243 */       complete();
/* 244 */       Box box = getBoundingBox();
/* 245 */       List<Entity> list = getWorld().getEntitiesByClass(Entity.class, box.expand(1.0D), entity -> !(entity instanceof net.minecraft.entity.player.PlayerEntity));
/* 246 */       list.forEach(entity -> entity.remove(Entity.RemovalReason.DISCARDED));
/*     */     } 
/*     */   }
/*     */   
/*     */   public void fail(Text message) {
/* 251 */     fail(new GameTestException(message, this.tick));
/*     */   }
/*     */   
/*     */   public void fail(TestException exception) {
/* 255 */     this.exception = exception;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public TestException getThrowable() {
/* 260 */     return this.exception;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 264 */     return getId().toString();
/*     */   }
/*     */   
/*     */   public void addListener(TestListener listener) {
/* 268 */     this.listeners.add(listener);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public GameTestState init() {
/* 273 */     TestInstanceBlockEntity testInstanceBlockEntity = placeTestInstance(Objects.<BlockPos>requireNonNull(this.testBlockPos), this.rotation, this.world);
/* 274 */     if (testInstanceBlockEntity != null) {
/* 275 */       this.blockEntity = testInstanceBlockEntity;
/* 276 */       initializeImmediately();
/* 277 */       return this;
/*     */     } 
/* 279 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private TestInstanceBlockEntity placeTestInstance(BlockPos pos, BlockRotation rotation, ServerWorld world) {
/* 285 */     world.setBlockState(pos, Blocks.TEST_INSTANCE_BLOCK.getDefaultState());
/* 286 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof TestInstanceBlockEntity) { TestInstanceBlockEntity testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity;
/* 287 */       RegistryKey<TestInstance> registryKey = getInstanceEntry().registryKey();
/* 288 */       Vec3i vec3i = TestInstanceBlockEntity.getStructureSize(world, registryKey).orElse(new Vec3i(1, 1, 1));
/* 289 */       testInstanceBlockEntity.setData(new TestInstanceBlockEntity.Data(Optional.of(registryKey), vec3i, rotation, false, TestInstanceBlockEntity.Status.CLEARED, Optional.empty()));
/*     */ 
/*     */       
/* 292 */       return testInstanceBlockEntity; }
/*     */     
/* 294 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   int getTick() {
/* 299 */     return this.tick;
/*     */   }
/*     */   
/*     */   TimedTaskRunner createTimedTaskRunner() {
/* 303 */     TimedTaskRunner timedTaskRunner = new TimedTaskRunner(this);
/* 304 */     this.timedTaskRunners.add(timedTaskRunner);
/* 305 */     return timedTaskRunner;
/*     */   }
/*     */   
/*     */   public boolean isRequired() {
/* 309 */     return ((TestInstance)this.instanceEntry.value()).isRequired();
/*     */   }
/*     */   
/*     */   public boolean isOptional() {
/* 313 */     return !((TestInstance)this.instanceEntry.value()).isRequired();
/*     */   }
/*     */   
/*     */   public Identifier getStructure() {
/* 317 */     return ((TestInstance)this.instanceEntry.value()).getStructure();
/*     */   }
/*     */   
/*     */   public BlockRotation getRotation() {
/* 321 */     return ((TestInstance)this.instanceEntry.value()).getData().rotation().rotate(this.rotation);
/*     */   }
/*     */   
/*     */   public TestInstance getInstance() {
/* 325 */     return (TestInstance)this.instanceEntry.value();
/*     */   }
/*     */   
/*     */   public RegistryEntry.Reference<TestInstance> getInstanceEntry() {
/* 329 */     return this.instanceEntry;
/*     */   }
/*     */   
/*     */   public int getTickLimit() {
/* 333 */     return this.tickLimit;
/*     */   }
/*     */   
/*     */   public boolean isFlaky() {
/* 337 */     return (((TestInstance)this.instanceEntry.value()).getMaxAttempts() > 1);
/*     */   }
/*     */   
/*     */   public int getMaxAttempts() {
/* 341 */     return ((TestInstance)this.instanceEntry.value()).getMaxAttempts();
/*     */   }
/*     */   
/*     */   public int getRequiredSuccesses() {
/* 345 */     return ((TestInstance)this.instanceEntry.value()).getRequiredSuccesses();
/*     */   }
/*     */   
/*     */   public TestAttemptConfig getTestAttemptConfig() {
/* 349 */     return this.testAttemptConfig;
/*     */   }
/*     */   
/*     */   public Stream<TestListener> streamListeners() {
/* 353 */     return this.listeners.stream();
/*     */   }
/*     */   
/*     */   public GameTestState copy() {
/* 357 */     GameTestState gameTestState = new GameTestState(this.instanceEntry, this.rotation, this.world, getTestAttemptConfig());
/* 358 */     if (this.testBlockPos != null) {
/* 359 */       gameTestState.setTestBlockPos(this.testBlockPos);
/*     */     }
/*     */     
/* 362 */     return gameTestState;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\GameTestState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */