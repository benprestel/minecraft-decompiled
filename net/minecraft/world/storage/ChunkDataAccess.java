package net.minecraft.world.storage;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import net.minecraft.util.math.ChunkPos;

public interface ChunkDataAccess<T> extends AutoCloseable {
  CompletableFuture<ChunkDataList<T>> readChunkData(ChunkPos paramChunkPos);
  
  void writeChunkData(ChunkDataList<T> paramChunkDataList);
  
  void awaitAll(boolean paramBoolean);
  
  default void close() throws IOException {}
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\ChunkDataAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */