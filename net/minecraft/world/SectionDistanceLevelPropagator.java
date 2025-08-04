/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.chunk.light.LevelPropagator;
/*    */ 
/*    */ public abstract class SectionDistanceLevelPropagator extends LevelPropagator {
/*    */   protected SectionDistanceLevelPropagator(int i, int j, int k) {
/*  8 */     super(i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void propagateLevel(long id, int level, boolean decrease) {
/* 13 */     if (decrease && level >= this.levelCount - 2)
/* 14 */       return;  for (int i = -1; i <= 1; i++) {
/* 15 */       for (int j = -1; j <= 1; j++) {
/* 16 */         for (int k = -1; k <= 1; k++) {
/* 17 */           long l = ChunkSectionPos.offset(id, i, j, k);
/* 18 */           if (l != id) {
/* 19 */             propagateLevel(id, l, level, decrease);
/*    */           }
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected int recalculateLevel(long id, long excludedId, int maxLevel) {
/* 29 */     int i = maxLevel;
/*    */     
/* 31 */     for (int j = -1; j <= 1; j++) {
/* 32 */       for (int k = -1; k <= 1; k++) {
/* 33 */         for (int l = -1; l <= 1; l++) {
/* 34 */           long m = ChunkSectionPos.offset(id, j, k, l);
/* 35 */           if (m == id) {
/* 36 */             m = Long.MAX_VALUE;
/*    */           }
/*    */           
/* 39 */           if (m != excludedId) {
/* 40 */             int n = getPropagatedLevel(m, id, getLevel(m));
/* 41 */             if (i > n) {
/* 42 */               i = n;
/*    */             }
/*    */             
/* 45 */             if (i == 0) {
/* 46 */               return i;
/*    */             }
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 53 */     return i;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getPropagatedLevel(long sourceId, long targetId, int level) {
/* 58 */     return isMarker(sourceId) ? getInitialLevel(targetId) : (level + 1);
/*    */   }
/*    */   
/*    */   protected abstract int getInitialLevel(long paramLong);
/*    */   
/*    */   public void update(long id, int level, boolean decrease) {
/* 64 */     updateLevel(Long.MAX_VALUE, id, level, decrease);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\SectionDistanceLevelPropagator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */