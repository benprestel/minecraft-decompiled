package net.minecraft.world.chunk;

import java.util.concurrent.CompletableFuture;
import net.minecraft.util.collection.BoundedRegionArray;

@FunctionalInterface
public interface GenerationTask {
  CompletableFuture<Chunk> doWork(ChunkGenerationContext paramChunkGenerationContext, ChunkGenerationStep paramChunkGenerationStep, BoundedRegionArray<AbstractChunkHolder> paramBoundedRegionArray, Chunk paramChunk);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\GenerationTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */