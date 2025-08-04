/*     */ package net.minecraft.util.profiling.jfr;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.net.SocketAddress;
/*     */ import java.nio.file.Path;
/*     */ import net.minecraft.network.NetworkPhase;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.function.Finishable;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.storage.ChunkCompressionFormat;
/*     */ import net.minecraft.world.storage.StorageKey;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public interface FlightProfiler {
/*     */   public static final FlightProfiler INSTANCE = Runtime.class.getModule().getLayer().findModule("jdk.jfr").isPresent() ? JfrProfiler.getInstance() : new NoopProfiler();
/*     */   
/*     */   boolean start(InstanceType paramInstanceType);
/*     */   
/*     */   Path stop();
/*     */   
/*     */   boolean isProfiling();
/*     */   
/*     */   boolean isAvailable();
/*     */   
/*     */   void onTick(float paramFloat);
/*     */   
/*     */   void onPacketReceived(NetworkPhase paramNetworkPhase, PacketType<?> paramPacketType, SocketAddress paramSocketAddress, int paramInt);
/*     */   
/*     */   void onPacketSent(NetworkPhase paramNetworkPhase, PacketType<?> paramPacketType, SocketAddress paramSocketAddress, int paramInt);
/*     */   
/*     */   void onChunkRegionRead(StorageKey paramStorageKey, ChunkPos paramChunkPos, ChunkCompressionFormat paramChunkCompressionFormat, int paramInt);
/*     */   
/*     */   void onChunkRegionWrite(StorageKey paramStorageKey, ChunkPos paramChunkPos, ChunkCompressionFormat paramChunkCompressionFormat, int paramInt);
/*     */   
/*     */   @Nullable
/*     */   Finishable startWorldLoadProfiling();
/*     */   
/*     */   @Nullable
/*     */   Finishable startChunkGenerationProfiling(ChunkPos paramChunkPos, RegistryKey<World> paramRegistryKey, String paramString);
/*     */   
/*     */   @Nullable
/*     */   Finishable startStructureGenerationProfiling(ChunkPos paramChunkPos, RegistryKey<World> paramRegistryKey, RegistryEntry<Structure> paramRegistryEntry);
/*     */   
/*     */   public static class NoopProfiler
/*     */     implements FlightProfiler {
/*     */     private static final Logger LOGGER = LogUtils.getLogger();
/*     */     static final Finishable NOOP = success -> {
/*     */       
/*     */       };
/*     */     
/*     */     public boolean start(InstanceType instanceType) {
/*  57 */       LOGGER.warn("Attempted to start Flight Recorder, but it's not supported on this JVM");
/*  58 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public Path stop() {
/*  63 */       throw new IllegalStateException("Attempted to stop Flight Recorder, but it's not supported on this JVM");
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isProfiling() {
/*  68 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isAvailable() {
/*  73 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void onPacketReceived(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) {}
/*     */ 
/*     */ 
/*     */     
/*     */     public void onPacketSent(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) {}
/*     */ 
/*     */ 
/*     */     
/*     */     public void onChunkRegionRead(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) {}
/*     */ 
/*     */ 
/*     */     
/*     */     public void onChunkRegionWrite(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) {}
/*     */ 
/*     */ 
/*     */     
/*     */     public void onTick(float tickTime) {}
/*     */ 
/*     */     
/*     */     public Finishable startWorldLoadProfiling() {
/*  98 */       return NOOP;
/*     */     }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public Finishable startChunkGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, String targetStatus) {
/* 104 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     public Finishable startStructureGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, RegistryEntry<Structure> structure) {
/* 109 */       return NOOP;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\FlightProfiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */