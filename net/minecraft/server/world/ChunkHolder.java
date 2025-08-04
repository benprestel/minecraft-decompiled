/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.shorts.ShortOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.shorts.ShortSet;
/*     */ import java.util.BitSet;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.IntConsumer;
/*     */ import java.util.function.IntSupplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.chunk.AbstractChunkHolder;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import net.minecraft.world.chunk.light.LightingProvider;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkHolder
/*     */   extends AbstractChunkHolder
/*     */ {
/*     */   public static final OptionalChunk<WorldChunk> UNLOADED_WORLD_CHUNK = OptionalChunk.of("Unloaded level chunk");
/*     */   private static final CompletableFuture<OptionalChunk<WorldChunk>> UNLOADED_WORLD_CHUNK_FUTURE = CompletableFuture.completedFuture(UNLOADED_WORLD_CHUNK);
/*     */   private final HeightLimitView world;
/*     */   private volatile CompletableFuture<OptionalChunk<WorldChunk>> accessibleFuture;
/*     */   private volatile CompletableFuture<OptionalChunk<WorldChunk>> tickingFuture;
/*     */   private volatile CompletableFuture<OptionalChunk<WorldChunk>> entityTickingFuture;
/*     */   private int lastTickLevel;
/*     */   private int level;
/*     */   private int completedLevel;
/*     */   private boolean pendingBlockUpdates;
/*     */   private final ShortSet[] blockUpdatesBySection;
/*     */   private final BitSet blockLightUpdateBits;
/*     */   private final BitSet skyLightUpdateBits;
/*     */   private final LightingProvider lightingProvider;
/*     */   private final LevelUpdateListener levelUpdateListener;
/*     */   private final PlayersWatchingChunkProvider playersWatchingChunkProvider;
/*     */   private boolean accessible;
/*     */   private CompletableFuture<?> levelIncreaseFuture;
/*     */   private CompletableFuture<?> postProcessingFuture;
/*     */   private CompletableFuture<?> savingFuture;
/*     */   
/*     */   public ChunkHolder(ChunkPos pos, int level, HeightLimitView world, LightingProvider lightingProvider, LevelUpdateListener levelUpdateListener, PlayersWatchingChunkProvider playersWatchingChunkProvider) {
/*  72 */     super(pos); this.accessibleFuture = UNLOADED_WORLD_CHUNK_FUTURE; this.tickingFuture = UNLOADED_WORLD_CHUNK_FUTURE; this.entityTickingFuture = UNLOADED_WORLD_CHUNK_FUTURE; this.blockLightUpdateBits = new BitSet(); this.skyLightUpdateBits = new BitSet(); this.levelIncreaseFuture = CompletableFuture.completedFuture(null); this.postProcessingFuture = CompletableFuture.completedFuture(null); this.savingFuture = CompletableFuture.completedFuture(null);
/*  73 */     this.world = world;
/*  74 */     this.lightingProvider = lightingProvider;
/*  75 */     this.levelUpdateListener = levelUpdateListener;
/*  76 */     this.playersWatchingChunkProvider = playersWatchingChunkProvider;
/*  77 */     this.lastTickLevel = ChunkLevels.INACCESSIBLE + 1;
/*  78 */     this.level = this.lastTickLevel;
/*  79 */     this.completedLevel = this.lastTickLevel;
/*  80 */     setLevel(level);
/*  81 */     this.blockUpdatesBySection = new ShortSet[world.countVerticalSections()];
/*     */   }
/*     */   
/*     */   public CompletableFuture<OptionalChunk<WorldChunk>> getTickingFuture() {
/*  85 */     return this.tickingFuture;
/*     */   }
/*     */   
/*     */   public CompletableFuture<OptionalChunk<WorldChunk>> getEntityTickingFuture() {
/*  89 */     return this.entityTickingFuture;
/*     */   }
/*     */   
/*     */   public CompletableFuture<OptionalChunk<WorldChunk>> getAccessibleFuture() {
/*  93 */     return this.accessibleFuture;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public WorldChunk getWorldChunk() {
/*  98 */     return ((OptionalChunk<WorldChunk>)getTickingFuture().getNow(UNLOADED_WORLD_CHUNK)).orElse(null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public WorldChunk getPostProcessedChunk() {
/* 103 */     return !this.postProcessingFuture.isDone() ? null : getWorldChunk();
/*     */   }
/*     */   
/*     */   public CompletableFuture<?> getPostProcessingFuture() {
/* 107 */     return this.postProcessingFuture;
/*     */   }
/*     */   
/*     */   public void combinePostProcessingFuture(CompletableFuture<?> postProcessingFuture) {
/* 111 */     if (this.postProcessingFuture.isDone()) {
/* 112 */       this.postProcessingFuture = postProcessingFuture;
/*     */     } else {
/* 114 */       this.postProcessingFuture = this.postProcessingFuture.thenCombine(postProcessingFuture, (object, object2) -> null);
/*     */     } 
/*     */   }
/*     */   
/*     */   public CompletableFuture<?> getSavingFuture() {
/* 119 */     return this.savingFuture;
/*     */   }
/*     */   
/*     */   public boolean isSavable() {
/* 123 */     return this.savingFuture.isDone();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void combineSavingFuture(CompletableFuture<?> savingFuture) {
/* 128 */     if (this.savingFuture.isDone()) {
/* 129 */       this.savingFuture = savingFuture;
/*     */     } else {
/* 131 */       this.savingFuture = this.savingFuture.thenCombine(savingFuture, (object, thenResult) -> null);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean markForBlockUpdate(BlockPos pos) {
/* 136 */     WorldChunk worldChunk = getWorldChunk();
/* 137 */     if (worldChunk == null) {
/* 138 */       return false;
/*     */     }
/* 140 */     boolean bl = this.pendingBlockUpdates;
/* 141 */     int i = this.world.getSectionIndex(pos.getY());
/* 142 */     if (this.blockUpdatesBySection[i] == null) {
/* 143 */       this.pendingBlockUpdates = true;
/* 144 */       this.blockUpdatesBySection[i] = (ShortSet)new ShortOpenHashSet();
/*     */     } 
/*     */     
/* 147 */     this.blockUpdatesBySection[i].add(ChunkSectionPos.packLocal(pos));
/* 148 */     return !bl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean markForLightUpdate(LightType lightType, int y) {
/* 156 */     Chunk chunk = getOrNull(ChunkStatus.INITIALIZE_LIGHT);
/* 157 */     if (chunk == null) {
/* 158 */       return false;
/*     */     }
/* 160 */     chunk.markNeedsSaving();
/* 161 */     WorldChunk worldChunk = getWorldChunk();
/* 162 */     if (worldChunk == null) {
/* 163 */       return false;
/*     */     }
/* 165 */     int i = this.lightingProvider.getBottomY();
/* 166 */     int j = this.lightingProvider.getTopY();
/* 167 */     if (y < i || y > j)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 177 */       return false; } 
/*     */     BitSet bitSet = (lightType == LightType.SKY) ? this.skyLightUpdateBits : this.blockLightUpdateBits;
/*     */     int k = y - i;
/*     */     if (!bitSet.get(k)) {
/*     */       bitSet.set(k);
/*     */       return true;
/*     */     } 
/* 184 */     return false; } public boolean hasPendingUpdates() { return (this.pendingBlockUpdates || !this.skyLightUpdateBits.isEmpty() || !this.blockLightUpdateBits.isEmpty()); }
/*     */ 
/*     */   
/*     */   public void flushUpdates(WorldChunk chunk) {
/* 188 */     if (!hasPendingUpdates())
/* 189 */       return;  World world = chunk.getWorld();
/* 190 */     if (!this.skyLightUpdateBits.isEmpty() || !this.blockLightUpdateBits.isEmpty()) {
/* 191 */       List<ServerPlayerEntity> list1 = this.playersWatchingChunkProvider.getPlayersWatchingChunk(this.pos, true);
/* 192 */       if (!list1.isEmpty()) {
/*     */         
/* 194 */         LightUpdateS2CPacket lightUpdateS2CPacket = new LightUpdateS2CPacket(chunk.getPos(), this.lightingProvider, this.skyLightUpdateBits, this.blockLightUpdateBits);
/*     */         
/* 196 */         sendPacketToPlayers(list1, (Packet<?>)lightUpdateS2CPacket);
/*     */       } 
/*     */       
/* 199 */       this.skyLightUpdateBits.clear();
/* 200 */       this.blockLightUpdateBits.clear();
/*     */     } 
/*     */     
/* 203 */     if (!this.pendingBlockUpdates)
/* 204 */       return;  List<ServerPlayerEntity> list = this.playersWatchingChunkProvider.getPlayersWatchingChunk(this.pos, false);
/*     */     
/* 206 */     for (int i = 0; i < this.blockUpdatesBySection.length; i++) {
/* 207 */       ShortSet shortSet = this.blockUpdatesBySection[i];
/* 208 */       if (shortSet != null) {
/* 209 */         this.blockUpdatesBySection[i] = null;
/* 210 */         if (!list.isEmpty()) {
/* 211 */           int j = this.world.sectionIndexToCoord(i);
/* 212 */           ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(chunk.getPos(), j);
/* 213 */           if (shortSet.size() == 1) {
/* 214 */             BlockPos blockPos = chunkSectionPos.unpackBlockPos(shortSet.iterator().nextShort());
/* 215 */             BlockState blockState = world.getBlockState(blockPos);
/* 216 */             sendPacketToPlayers(list, (Packet<?>)new BlockUpdateS2CPacket(blockPos, blockState));
/* 217 */             tryUpdateBlockEntityAt(list, world, blockPos, blockState);
/*     */           } else {
/* 219 */             ChunkSection chunkSection = chunk.getSection(i);
/* 220 */             ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket = new ChunkDeltaUpdateS2CPacket(chunkSectionPos, shortSet, chunkSection);
/* 221 */             sendPacketToPlayers(list, (Packet<?>)chunkDeltaUpdateS2CPacket);
/* 222 */             chunkDeltaUpdateS2CPacket.visitUpdates((pos, state) -> tryUpdateBlockEntityAt(list, world, pos, state));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 228 */     this.pendingBlockUpdates = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void tryUpdateBlockEntityAt(List<ServerPlayerEntity> players, World world, BlockPos pos, BlockState state) {
/* 234 */     if (state.hasBlockEntity()) {
/* 235 */       sendBlockEntityUpdatePacket(players, world, pos);
/*     */     }
/*     */   }
/*     */   
/*     */   private void sendBlockEntityUpdatePacket(List<ServerPlayerEntity> players, World world, BlockPos pos) {
/* 240 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 241 */     if (blockEntity != null) {
/* 242 */       Packet<?> packet = blockEntity.toUpdatePacket();
/* 243 */       if (packet != null) {
/* 244 */         sendPacketToPlayers(players, packet);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void sendPacketToPlayers(List<ServerPlayerEntity> players, Packet<?> packet) {
/* 250 */     players.forEach(player -> player.networkHandler.sendPacket(packet));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLevel() {
/* 255 */     return this.level;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCompletedLevel() {
/* 260 */     return this.completedLevel;
/*     */   }
/*     */   
/*     */   private void setCompletedLevel(int level) {
/* 264 */     this.completedLevel = level;
/*     */   }
/*     */   
/*     */   public void setLevel(int level) {
/* 268 */     this.level = level;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void increaseLevel(ServerChunkLoadingManager chunkLoadingManager, CompletableFuture<OptionalChunk<WorldChunk>> chunkFuture, Executor executor, ChunkLevelType target) {
/* 274 */     this.levelIncreaseFuture.cancel(false);
/* 275 */     CompletableFuture<Void> completableFuture = new CompletableFuture<>();
/* 276 */     completableFuture.thenRunAsync(() -> serverChunkLoadingManager.onChunkStatusChange(this.pos, chunkLevelType), executor);
/* 277 */     this.levelIncreaseFuture = completableFuture;
/* 278 */     chunkFuture.thenAccept(optionalChunk -> optionalChunk.ifPresent(()));
/*     */   }
/*     */   
/*     */   private void decreaseLevel(ServerChunkLoadingManager chunkLoadingManager, ChunkLevelType target) {
/* 282 */     this.levelIncreaseFuture.cancel(false);
/* 283 */     chunkLoadingManager.onChunkStatusChange(this.pos, target);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updateFutures(ServerChunkLoadingManager chunkLoadingManager, Executor executor) {
/* 291 */     ChunkLevelType chunkLevelType = ChunkLevels.getType(this.lastTickLevel);
/* 292 */     ChunkLevelType chunkLevelType2 = ChunkLevels.getType(this.level);
/* 293 */     boolean bl = chunkLevelType.isAfter(ChunkLevelType.FULL);
/* 294 */     boolean bl2 = chunkLevelType2.isAfter(ChunkLevelType.FULL);
/* 295 */     this.accessible |= bl2;
/* 296 */     if (!bl && bl2) {
/* 297 */       this.accessibleFuture = chunkLoadingManager.makeChunkAccessible(this);
/* 298 */       increaseLevel(chunkLoadingManager, this.accessibleFuture, executor, ChunkLevelType.FULL);
/* 299 */       combineSavingFuture(this.accessibleFuture);
/*     */     } 
/*     */     
/* 302 */     if (bl && !bl2) {
/* 303 */       this.accessibleFuture.complete(UNLOADED_WORLD_CHUNK);
/* 304 */       this.accessibleFuture = UNLOADED_WORLD_CHUNK_FUTURE;
/*     */     } 
/*     */     
/* 307 */     boolean bl3 = chunkLevelType.isAfter(ChunkLevelType.BLOCK_TICKING);
/* 308 */     boolean bl4 = chunkLevelType2.isAfter(ChunkLevelType.BLOCK_TICKING);
/* 309 */     if (!bl3 && bl4) {
/* 310 */       this.tickingFuture = chunkLoadingManager.makeChunkTickable(this);
/* 311 */       increaseLevel(chunkLoadingManager, this.tickingFuture, executor, ChunkLevelType.BLOCK_TICKING);
/* 312 */       combineSavingFuture(this.tickingFuture);
/*     */     } 
/*     */     
/* 315 */     if (bl3 && !bl4) {
/* 316 */       this.tickingFuture.complete(UNLOADED_WORLD_CHUNK);
/* 317 */       this.tickingFuture = UNLOADED_WORLD_CHUNK_FUTURE;
/*     */     } 
/*     */     
/* 320 */     boolean bl5 = chunkLevelType.isAfter(ChunkLevelType.ENTITY_TICKING);
/* 321 */     boolean bl6 = chunkLevelType2.isAfter(ChunkLevelType.ENTITY_TICKING);
/* 322 */     if (!bl5 && bl6) {
/* 323 */       if (this.entityTickingFuture != UNLOADED_WORLD_CHUNK_FUTURE) {
/* 324 */         throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException());
/*     */       }
/*     */       
/* 327 */       this.entityTickingFuture = chunkLoadingManager.makeChunkEntitiesTickable(this);
/* 328 */       increaseLevel(chunkLoadingManager, this.entityTickingFuture, executor, ChunkLevelType.ENTITY_TICKING);
/* 329 */       combineSavingFuture(this.entityTickingFuture);
/*     */     } 
/*     */     
/* 332 */     if (bl5 && !bl6) {
/* 333 */       this.entityTickingFuture.complete(UNLOADED_WORLD_CHUNK);
/* 334 */       this.entityTickingFuture = UNLOADED_WORLD_CHUNK_FUTURE;
/*     */     } 
/*     */     
/* 337 */     if (!chunkLevelType2.isAfter(chunkLevelType)) {
/* 338 */       decreaseLevel(chunkLoadingManager, chunkLevelType2);
/*     */     }
/*     */     
/* 341 */     this.levelUpdateListener.updateLevel(this.pos, this::getCompletedLevel, this.level, this::setCompletedLevel);
/* 342 */     this.lastTickLevel = this.level;
/*     */   }
/*     */   
/*     */   public boolean isAccessible() {
/* 346 */     return this.accessible;
/*     */   }
/*     */   
/*     */   public void updateAccessibleStatus() {
/* 350 */     this.accessible = ChunkLevels.getType(this.level).isAfter(ChunkLevelType.FULL);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface LevelUpdateListener {
/*     */     void updateLevel(ChunkPos param1ChunkPos, IntSupplier param1IntSupplier, int param1Int, IntConsumer param1IntConsumer);
/*     */   }
/*     */   
/*     */   public static interface PlayersWatchingChunkProvider {
/*     */     List<ServerPlayerEntity> getPlayersWatchingChunk(ChunkPos param1ChunkPos, boolean param1Boolean);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */