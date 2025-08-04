/*    */ package net.minecraft.world.chunk;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.LongSet;
/*    */ import java.io.IOException;
/*    */ import java.util.function.BooleanSupplier;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.chunk.light.LightSourceView;
/*    */ import net.minecraft.world.chunk.light.LightingProvider;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class ChunkManager implements ChunkProvider, AutoCloseable {
/*    */   @Nullable
/*    */   public WorldChunk getWorldChunk(int chunkX, int chunkZ, boolean create) {
/* 14 */     return (WorldChunk)getChunk(chunkX, chunkZ, ChunkStatus.FULL, create);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public WorldChunk getWorldChunk(int chunkX, int chunkZ) {
/* 19 */     return getWorldChunk(chunkX, chunkZ, false);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public LightSourceView getChunk(int chunkX, int chunkZ) {
/* 25 */     return getChunk(chunkX, chunkZ, ChunkStatus.EMPTY, false);
/*    */   }
/*    */   
/*    */   public boolean isChunkLoaded(int x, int z) {
/* 29 */     return (getChunk(x, z, ChunkStatus.FULL, false) != null);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public abstract Chunk getChunk(int paramInt1, int paramInt2, ChunkStatus paramChunkStatus, boolean paramBoolean);
/*    */ 
/*    */   
/*    */   public abstract void tick(BooleanSupplier paramBooleanSupplier, boolean paramBoolean);
/*    */ 
/*    */   
/*    */   public void onSectionStatusChanged(int x, int sectionY, int z, boolean previouslyEmpty) {}
/*    */   
/*    */   public abstract String getDebugString();
/*    */   
/*    */   public abstract int getLoadedChunkCount();
/*    */   
/*    */   public void close() throws IOException {}
/*    */   
/*    */   public abstract LightingProvider getLightingProvider();
/*    */   
/*    */   public void setMobSpawnOptions(boolean spawnMonsters) {}
/*    */   
/*    */   public boolean setChunkForced(ChunkPos pos, boolean forced) {
/* 53 */     return false;
/*    */   }
/*    */   
/*    */   public LongSet getForcedChunks() {
/* 57 */     return LongSet.of();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */