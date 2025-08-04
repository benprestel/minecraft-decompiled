package net.minecraft.structure;

import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.FeatureConfig;

@FunctionalInterface
public interface StructurePiecesGenerator<C extends FeatureConfig> {
  void generatePieces(StructurePiecesCollector paramStructurePiecesCollector, Context<C> paramContext);
  
  public static final class Context<C extends FeatureConfig> extends Record {
    private final C config;
    
    private final ChunkGenerator chunkGenerator;
    
    private final StructureTemplateManager structureTemplateManager;
    
    private final ChunkPos chunkPos;
    
    private final HeightLimitView world;
    
    private final ChunkRandom random;
    
    private final long seed;
    
    public Context(C featureConfig, ChunkGenerator chunkGenerator, StructureTemplateManager structureTemplateManager, ChunkPos chunkPos, HeightLimitView heightLimitView, ChunkRandom chunkRandom, long l) {
      this.config = featureConfig;
      this.chunkGenerator = chunkGenerator;
      this.structureTemplateManager = structureTemplateManager;
      this.chunkPos = chunkPos;
      this.world = heightLimitView;
      this.random = chunkRandom;
      this.seed = l;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructurePiecesGenerator$Context;)Ljava/lang/String;
      //   6: areturn
      // Line number table:
      //   Java source line number -> byte code offset
      //   #0	-> 0
      // Local variable table:
      //   start	length	slot	name	descriptor
      //   0	7	0	this	Lnet/minecraft/structure/StructurePiecesGenerator$Context;
      // Local variable type table:
      //   start	length	slot	name	signature
      //   0	7	0	this	Lnet/minecraft/structure/StructurePiecesGenerator$Context<TC;>;
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructurePiecesGenerator$Context;)I
      //   6: ireturn
      // Line number table:
      //   Java source line number -> byte code offset
      //   #0	-> 0
      // Local variable table:
      //   start	length	slot	name	descriptor
      //   0	7	0	this	Lnet/minecraft/structure/StructurePiecesGenerator$Context;
      // Local variable type table:
      //   start	length	slot	name	signature
      //   0	7	0	this	Lnet/minecraft/structure/StructurePiecesGenerator$Context<TC;>;
    }
    
    public final boolean equals(Object object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructurePiecesGenerator$Context;Ljava/lang/Object;)Z
      //   7: ireturn
      // Line number table:
      //   Java source line number -> byte code offset
      //   #0	-> 0
      // Local variable table:
      //   start	length	slot	name	descriptor
      //   0	8	0	this	Lnet/minecraft/structure/StructurePiecesGenerator$Context;
      //   0	8	1	object	Ljava/lang/Object;
      // Local variable type table:
      //   start	length	slot	name	signature
      //   0	8	0	this	Lnet/minecraft/structure/StructurePiecesGenerator$Context<TC;>;
    }
    
    public C config() {
      return this.config;
    }
    
    public ChunkGenerator chunkGenerator() {
      return this.chunkGenerator;
    }
    
    public StructureTemplateManager structureTemplateManager() {
      return this.structureTemplateManager;
    }
    
    public ChunkPos chunkPos() {
      return this.chunkPos;
    }
    
    public HeightLimitView world() {
      return this.world;
    }
    
    public ChunkRandom random() {
      return this.random;
    }
    
    public long seed() {
      return this.seed;
    }
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructurePiecesGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */