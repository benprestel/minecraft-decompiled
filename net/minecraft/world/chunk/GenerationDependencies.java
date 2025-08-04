/*    */ package net.minecraft.world.chunk;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.Locale;
/*    */ 
/*    */ public final class GenerationDependencies {
/*    */   private final ImmutableList<ChunkStatus> dependencies;
/*    */   private final int[] additionalLevelsByStatus;
/*    */   
/*    */   public GenerationDependencies(ImmutableList<ChunkStatus> dependencies) {
/* 12 */     this.dependencies = dependencies;
/* 13 */     int i = dependencies.isEmpty() ? 0 : (((ChunkStatus)dependencies.getFirst()).getIndex() + 1);
/* 14 */     this.additionalLevelsByStatus = new int[i];
/*    */     
/* 16 */     for (int j = 0; j < dependencies.size(); j++) {
/* 17 */       ChunkStatus chunkStatus = (ChunkStatus)dependencies.get(j);
/* 18 */       int k = chunkStatus.getIndex();
/*    */       
/* 20 */       for (int l = 0; l <= k; l++) {
/* 21 */         this.additionalLevelsByStatus[l] = j;
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   public ImmutableList<ChunkStatus> getDependencies() {
/* 28 */     return this.dependencies;
/*    */   }
/*    */   
/*    */   public int size() {
/* 32 */     return this.dependencies.size();
/*    */   }
/*    */   
/*    */   public int getAdditionalLevel(ChunkStatus status) {
/* 36 */     int i = status.getIndex();
/* 37 */     if (i >= this.additionalLevelsByStatus.length) {
/* 38 */       throw new IllegalArgumentException(String.format(Locale.ROOT, "Requesting a ChunkStatus(%s) outside of dependency range(%s)", new Object[] { status, this.dependencies }));
/*    */     }
/* 40 */     return this.additionalLevelsByStatus[i];
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxLevel() {
/* 45 */     return Math.max(0, this.dependencies.size() - 1);
/*    */   }
/*    */   
/*    */   public ChunkStatus get(int index) {
/* 49 */     return (ChunkStatus)this.dependencies.get(index);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 53 */     return this.dependencies.toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\GenerationDependencies.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */