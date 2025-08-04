package net.minecraft.world.chunk.light;

import java.util.function.BiConsumer;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public interface LightSourceView extends BlockView {
  void forEachLightSource(BiConsumer<BlockPos, BlockState> paramBiConsumer);
  
  ChunkSkyLight getChunkSkyLight();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\light\LightSourceView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */