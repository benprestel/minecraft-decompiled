/*    */ package net.minecraft.world.chunk;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class ChunkToNibbleArrayMap<M extends ChunkToNibbleArrayMap<M>> {
/*    */   private static final int field_31705 = 2;
/*    */   private final long[] cachePositions;
/*    */   private final ChunkNibbleArray[] cacheArrays;
/*    */   private boolean cacheEnabled;
/*    */   protected final Long2ObjectOpenHashMap<ChunkNibbleArray> arrays;
/*    */   
/*    */   protected ChunkToNibbleArrayMap(Long2ObjectOpenHashMap<ChunkNibbleArray> arrays) {
/* 14 */     this.cachePositions = new long[2]; this.cacheArrays = new ChunkNibbleArray[2]; this.arrays = arrays;
/* 15 */     clearCache();
/* 16 */     this.cacheEnabled = true;
/*    */   }
/*    */   
/*    */   public abstract M copy();
/*    */   
/*    */   public ChunkNibbleArray replaceWithCopy(long pos) {
/* 22 */     ChunkNibbleArray chunkNibbleArray = ((ChunkNibbleArray)this.arrays.get(pos)).copy();
/* 23 */     this.arrays.put(pos, chunkNibbleArray);
/* 24 */     clearCache();
/* 25 */     return chunkNibbleArray;
/*    */   }
/*    */   
/*    */   public boolean containsKey(long chunkPos) {
/* 29 */     return this.arrays.containsKey(chunkPos);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public ChunkNibbleArray get(long chunkPos) {
/* 34 */     if (this.cacheEnabled) {
/* 35 */       for (int i = 0; i < 2; i++) {
/* 36 */         if (chunkPos == this.cachePositions[i]) {
/* 37 */           return this.cacheArrays[i];
/*    */         }
/*    */       } 
/*    */     }
/*    */     
/* 42 */     ChunkNibbleArray chunkNibbleArray = (ChunkNibbleArray)this.arrays.get(chunkPos);
/* 43 */     if (chunkNibbleArray != null) {
/*    */ 
/*    */       
/* 46 */       if (this.cacheEnabled) {
/* 47 */         for (int j = 1; j > 0; j--) {
/* 48 */           this.cachePositions[j] = this.cachePositions[j - 1];
/* 49 */           this.cacheArrays[j] = this.cacheArrays[j - 1];
/*    */         } 
/*    */         
/* 52 */         this.cachePositions[0] = chunkPos;
/* 53 */         this.cacheArrays[0] = chunkNibbleArray;
/*    */       } 
/*    */       
/* 56 */       return chunkNibbleArray;
/*    */     } 
/*    */     return null;
/*    */   }
/*    */   @Nullable
/*    */   public ChunkNibbleArray removeChunk(long chunkPos) {
/* 62 */     return (ChunkNibbleArray)this.arrays.remove(chunkPos);
/*    */   }
/*    */   
/*    */   public void put(long pos, ChunkNibbleArray data) {
/* 66 */     this.arrays.put(pos, data);
/*    */   }
/*    */   
/*    */   public void clearCache() {
/* 70 */     for (int i = 0; i < 2; i++) {
/* 71 */       this.cachePositions[i] = Long.MAX_VALUE;
/* 72 */       this.cacheArrays[i] = null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public void disableCache() {
/* 77 */     this.cacheEnabled = false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkToNibbleArrayMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */