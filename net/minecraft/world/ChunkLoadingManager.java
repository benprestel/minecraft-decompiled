package net.minecraft.world;

import java.util.concurrent.CompletableFuture;
import net.minecraft.util.collection.BoundedRegionArray;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.AbstractChunkHolder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkGenerationStep;
import net.minecraft.world.chunk.ChunkLoader;
import net.minecraft.world.chunk.ChunkStatus;

public interface ChunkLoadingManager {
  AbstractChunkHolder acquire(long paramLong);
  
  void release(AbstractChunkHolder paramAbstractChunkHolder);
  
  CompletableFuture<Chunk> generate(AbstractChunkHolder paramAbstractChunkHolder, ChunkGenerationStep paramChunkGenerationStep, BoundedRegionArray<AbstractChunkHolder> paramBoundedRegionArray);
  
  ChunkLoader createLoader(ChunkStatus paramChunkStatus, ChunkPos paramChunkPos);
  
  void updateChunks();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\ChunkLoadingManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */