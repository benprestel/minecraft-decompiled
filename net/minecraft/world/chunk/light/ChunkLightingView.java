/*    */ package net.minecraft.world.chunk.light;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface ChunkLightingView
/*    */   extends LightingView {
/*    */   @Nullable
/*    */   ChunkNibbleArray getLightSection(ChunkSectionPos paramChunkSectionPos);
/*    */   
/*    */   int getLightLevel(BlockPos paramBlockPos);
/*    */   
/*    */   public enum Empty implements ChunkLightingView {
/*    */     INSTANCE;
/*    */     
/*    */     @Nullable
/*    */     public ChunkNibbleArray getLightSection(ChunkSectionPos pos) {
/* 21 */       return null;
/*    */     }
/*    */ 
/*    */     
/*    */     public int getLightLevel(BlockPos pos) {
/* 26 */       return 0;
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public void checkBlock(BlockPos pos) {}
/*    */ 
/*    */     
/*    */     public boolean hasUpdates() {
/* 35 */       return false;
/*    */     }
/*    */ 
/*    */     
/*    */     public int doLightUpdates() {
/* 40 */       return 0;
/*    */     }
/*    */     
/*    */     public void setSectionStatus(ChunkSectionPos pos, boolean notReady) {}
/*    */     
/*    */     public void setColumnEnabled(ChunkPos pos, boolean retainData) {}
/*    */     
/*    */     public void propagateLight(ChunkPos chunkPos) {}
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\ChunkLightingView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */