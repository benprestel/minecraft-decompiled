package net.minecraft.server.world;

import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import net.minecraft.util.math.ChunkPos;

@FunctionalInterface
public interface LevelUpdateListener {
  void updateLevel(ChunkPos paramChunkPos, IntSupplier paramIntSupplier, int paramInt, IntConsumer paramIntConsumer);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkHolder$LevelUpdateListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */