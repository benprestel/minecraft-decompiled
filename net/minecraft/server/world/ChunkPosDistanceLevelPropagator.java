/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.chunk.light.LevelPropagator;
/*    */ 
/*    */ public abstract class ChunkPosDistanceLevelPropagator extends LevelPropagator {
/*    */   protected ChunkPosDistanceLevelPropagator(int i, int j, int k) {
/*  8 */     super(i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isMarker(long id) {
/* 13 */     return (id == ChunkPos.MARKER);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void propagateLevel(long id, int level, boolean decrease) {
/* 18 */     if (decrease && level >= this.levelCount - 2)
/* 19 */       return;  ChunkPos chunkPos = new ChunkPos(id);
/* 20 */     int i = chunkPos.x;
/* 21 */     int j = chunkPos.z;
/*    */     
/* 23 */     for (int k = -1; k <= 1; k++) {
/* 24 */       for (int l = -1; l <= 1; l++) {
/* 25 */         long m = ChunkPos.toLong(i + k, j + l);
/* 26 */         if (m != id) {
/* 27 */           propagateLevel(id, m, level, decrease);
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected int recalculateLevel(long id, long excludedId, int maxLevel) {
/* 36 */     int i = maxLevel;
/* 37 */     ChunkPos chunkPos = new ChunkPos(id);
/* 38 */     int j = chunkPos.x;
/* 39 */     int k = chunkPos.z;
/*    */     
/* 41 */     for (int l = -1; l <= 1; l++) {
/* 42 */       for (int m = -1; m <= 1; m++) {
/* 43 */         long n = ChunkPos.toLong(j + l, k + m);
/* 44 */         if (n == id) {
/* 45 */           n = ChunkPos.MARKER;
/*    */         }
/*    */         
/* 48 */         if (n != excludedId) {
/* 49 */           int o = getPropagatedLevel(n, id, getLevel(n));
/* 50 */           if (i > o) {
/* 51 */             i = o;
/*    */           }
/*    */           
/* 54 */           if (i == 0) {
/* 55 */             return i;
/*    */           }
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 61 */     return i;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getPropagatedLevel(long sourceId, long targetId, int level) {
/* 66 */     return (sourceId == ChunkPos.MARKER) ? getInitialLevel(targetId) : (level + 1);
/*    */   }
/*    */   
/*    */   protected abstract int getInitialLevel(long paramLong);
/*    */   
/*    */   public void updateLevel(long chunkPos, int distance, boolean decrease) {
/* 72 */     updateLevel(ChunkPos.MARKER, chunkPos, distance, decrease);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkPosDistanceLevelPropagator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */