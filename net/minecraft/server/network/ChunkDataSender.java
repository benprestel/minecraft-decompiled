/*     */ package net.minecraft.server.network;
/*     */ import com.google.common.collect.Comparators;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkSentS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.StartChunkSendS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
/*     */ import net.minecraft.server.world.ServerChunkLoadingManager;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChunkDataSender {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final float field_45000 = 0.01F;
/*     */   public static final float field_45001 = 64.0F;
/*     */   private static final float field_45003 = 9.0F;
/*     */   private static final int field_45004 = 10;
/*     */   private final LongSet chunks;
/*     */   private final boolean local;
/*     */   private float desiredBatchSize;
/*     */   private float pending;
/*     */   private int unacknowledgedBatches;
/*     */   private int maxUnacknowledgedBatches;
/*     */   
/*     */   public ChunkDataSender(boolean local) {
/*  35 */     this.chunks = (LongSet)new LongOpenHashSet(); this.desiredBatchSize = 9.0F; this.maxUnacknowledgedBatches = 1; this.local = local;
/*     */   }
/*     */   
/*     */   public void add(WorldChunk chunk) {
/*  39 */     this.chunks.add(chunk.getPos().toLong());
/*     */   }
/*     */   
/*     */   public void unload(ServerPlayerEntity player, ChunkPos pos) {
/*  43 */     if (!this.chunks.remove(pos.toLong()) && player.isAlive()) {
/*  44 */       player.networkHandler.sendPacket((Packet<?>)new UnloadChunkS2CPacket(pos));
/*     */     }
/*     */   }
/*     */   
/*     */   public void sendChunkBatches(ServerPlayerEntity player) {
/*  49 */     if (this.unacknowledgedBatches >= this.maxUnacknowledgedBatches)
/*  50 */       return;  float f = Math.max(1.0F, this.desiredBatchSize);
/*  51 */     this.pending = Math.min(this.pending + this.desiredBatchSize, f);
/*  52 */     if (this.pending < 1.0F)
/*  53 */       return;  if (this.chunks.isEmpty())
/*  54 */       return;  ServerWorld serverWorld = player.getWorld();
/*  55 */     ServerChunkLoadingManager serverChunkLoadingManager = (serverWorld.getChunkManager()).chunkLoadingManager;
/*  56 */     List<WorldChunk> list = makeBatch(serverChunkLoadingManager, player.getChunkPos());
/*  57 */     if (list.isEmpty())
/*  58 */       return;  ServerPlayNetworkHandler serverPlayNetworkHandler = player.networkHandler;
/*  59 */     this.unacknowledgedBatches++;
/*  60 */     serverPlayNetworkHandler.sendPacket((Packet<?>)StartChunkSendS2CPacket.INSTANCE);
/*     */     
/*  62 */     for (WorldChunk worldChunk : list) {
/*  63 */       sendChunkData(serverPlayNetworkHandler, serverWorld, worldChunk);
/*     */     }
/*     */     
/*  66 */     serverPlayNetworkHandler.sendPacket((Packet<?>)new ChunkSentS2CPacket(list.size()));
/*  67 */     this.pending -= list.size();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void sendChunkData(ServerPlayNetworkHandler handler, ServerWorld world, WorldChunk chunk) {
/*  75 */     handler.sendPacket((Packet<?>)new ChunkDataS2CPacket(chunk, world.getLightingProvider(), null, null));
/*  76 */     ChunkPos chunkPos = chunk.getPos();
/*  77 */     DebugInfoSender.sendChunkWatchingChange(world, chunkPos);
/*     */   }
/*     */   private List<WorldChunk> makeBatch(ServerChunkLoadingManager chunkLoadingManager, ChunkPos playerPos) {
/*     */     List<WorldChunk> list;
/*  81 */     int i = MathHelper.floor(this.pending);
/*     */     
/*  83 */     if (this.local || this.chunks.size() <= i) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  93 */       Objects.requireNonNull(chunkLoadingManager);
/*     */ 
/*     */       
/*  96 */       list = this.chunks.longStream().<WorldChunk>mapToObj(chunkLoadingManager::getPostProcessedChunk).filter(Objects::nonNull).sorted(Comparator.comparingInt(chunk -> chunkPos.getSquaredDistance(chunk.getPos()))).toList();
/*     */     } else {
/*     */       Objects.requireNonNull(playerPos); Objects.requireNonNull(chunkLoadingManager); list = ((List)this.chunks.stream().collect(Comparators.least(i, Comparator.comparingInt(playerPos::getSquaredDistance)))).stream().mapToLong(Long::longValue).<WorldChunk>mapToObj(chunkLoadingManager::getPostProcessedChunk).filter(Objects::nonNull).toList();
/*  99 */     }  for (WorldChunk worldChunk : list) {
/* 100 */       this.chunks.remove(worldChunk.getPos().toLong());
/*     */     }
/*     */     
/* 103 */     return list;
/*     */   }
/*     */   
/*     */   public void onAcknowledgeChunks(float desiredBatchSize) {
/* 107 */     this.unacknowledgedBatches--;
/* 108 */     this.desiredBatchSize = Double.isNaN(desiredBatchSize) ? 0.01F : MathHelper.clamp(desiredBatchSize, 0.01F, 64.0F);
/* 109 */     if (this.unacknowledgedBatches == 0) {
/* 110 */       this.pending = 1.0F;
/*     */     }
/*     */     
/* 113 */     this.maxUnacknowledgedBatches = 10;
/*     */   }
/*     */   
/*     */   public boolean isInNextBatch(long chunkPos) {
/* 117 */     return this.chunks.contains(chunkPos);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ChunkDataSender.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */