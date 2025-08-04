/*    */ package net.minecraft.world.chunk.light;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ 
/*    */ public interface LightingView {
/*    */   void checkBlock(BlockPos paramBlockPos);
/*    */   
/*    */   boolean hasUpdates();
/*    */   
/*    */   int doLightUpdates();
/*    */   
/*    */   default void setSectionStatus(BlockPos pos, boolean notReady) {
/* 15 */     setSectionStatus(ChunkSectionPos.from(pos), notReady);
/*    */   }
/*    */   
/*    */   void setSectionStatus(ChunkSectionPos paramChunkSectionPos, boolean paramBoolean);
/*    */   
/*    */   void setColumnEnabled(ChunkPos paramChunkPos, boolean paramBoolean);
/*    */   
/*    */   void propagateLight(ChunkPos paramChunkPos);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\LightingView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */