package net.minecraft.structure;

import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;

@FunctionalInterface
public interface PostPlacementProcessor {
  public static final PostPlacementProcessor EMPTY = (world, structureAccessor, chunkGenerator, random, chunkBox, pos, children) -> {
    
    };
  
  void afterPlace(StructureWorldAccess paramStructureWorldAccess, StructureAccessor paramStructureAccessor, ChunkGenerator paramChunkGenerator, Random paramRandom, BlockBox paramBlockBox, ChunkPos paramChunkPos, StructurePiecesList paramStructurePiecesList);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\PostPlacementProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */