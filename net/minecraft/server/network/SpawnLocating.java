/*    */ package net.minecraft.server.network;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.chunk.WorldChunk;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SpawnLocating {
/*    */   @Nullable
/*    */   protected static BlockPos findOverworldSpawn(ServerWorld world, int x, int z) {
/* 18 */     boolean bl = world.getDimension().hasCeiling();
/* 19 */     WorldChunk worldChunk = world.getChunk(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z));
/* 20 */     int i = bl ? world.getChunkManager().getChunkGenerator().getSpawnHeight((HeightLimitView)world) : worldChunk.sampleHeightmap(Heightmap.Type.MOTION_BLOCKING, x & 0xF, z & 0xF);
/* 21 */     if (i < world.getBottomY()) {
/* 22 */       return null;
/*    */     }
/* 24 */     int j = worldChunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE, x & 0xF, z & 0xF);
/* 25 */     if (j <= i && j > worldChunk.sampleHeightmap(Heightmap.Type.OCEAN_FLOOR, x & 0xF, z & 0xF)) {
/* 26 */       return null;
/*    */     }
/* 28 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 30 */     for (int k = i + 1; k >= world.getBottomY(); k--) {
/* 31 */       mutable.set(x, k, z);
/* 32 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 33 */       if (!blockState.getFluidState().isEmpty()) {
/*    */         break;
/*    */       }
/*    */       
/* 37 */       if (Block.isFaceFullSquare(blockState.getCollisionShape((BlockView)world, (BlockPos)mutable), Direction.UP)) {
/* 38 */         return mutable.up().toImmutable();
/*    */       }
/*    */     } 
/*    */     
/* 42 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static BlockPos findServerSpawnPoint(ServerWorld world, ChunkPos chunkPos) {
/* 49 */     if (SharedConstants.isOutsideGenerationArea(chunkPos)) {
/* 50 */       return null;
/*    */     }
/* 52 */     for (int i = chunkPos.getStartX(); i <= chunkPos.getEndX(); i++) {
/* 53 */       for (int j = chunkPos.getStartZ(); j <= chunkPos.getEndZ(); j++) {
/* 54 */         BlockPos blockPos = findOverworldSpawn(world, i, j);
/* 55 */         if (blockPos != null) {
/* 56 */           return blockPos;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\SpawnLocating.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */