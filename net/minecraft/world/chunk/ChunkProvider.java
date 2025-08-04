package net.minecraft.world.chunk;

import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.light.LightSourceView;
import org.jetbrains.annotations.Nullable;

public interface ChunkProvider {
  @Nullable
  LightSourceView getChunk(int paramInt1, int paramInt2);
  
  default void onLightUpdate(LightType type, ChunkSectionPos pos) {}
  
  BlockView getWorld();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */