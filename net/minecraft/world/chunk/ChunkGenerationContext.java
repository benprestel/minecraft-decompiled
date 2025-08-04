package net.minecraft.world.chunk;

import java.util.concurrent.Executor;
import net.minecraft.server.world.ServerLightingProvider;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.world.gen.chunk.ChunkGenerator;

public final class ChunkGenerationContext extends Record {
  private final ServerWorld world;
  
  private final ChunkGenerator generator;
  
  private final StructureTemplateManager structureManager;
  
  private final ServerLightingProvider lightingProvider;
  
  private final Executor mainThreadExecutor;
  
  private final WorldChunk.UnsavedListener unsavedListener;
  
  public ChunkGenerationContext(ServerWorld serverWorld, ChunkGenerator chunkGenerator, StructureTemplateManager structureTemplateManager, ServerLightingProvider serverLightingProvider, Executor executor, WorldChunk.UnsavedListener unsavedListener) {
    this.world = serverWorld;
    this.generator = chunkGenerator;
    this.structureManager = structureTemplateManager;
    this.lightingProvider = serverLightingProvider;
    this.mainThreadExecutor = executor;
    this.unsavedListener = unsavedListener;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/ChunkGenerationContext;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/chunk/ChunkGenerationContext;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/ChunkGenerationContext;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/chunk/ChunkGenerationContext;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/ChunkGenerationContext;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/chunk/ChunkGenerationContext;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public ServerWorld world() {
    return this.world;
  }
  
  public ChunkGenerator generator() {
    return this.generator;
  }
  
  public StructureTemplateManager structureManager() {
    return this.structureManager;
  }
  
  public ServerLightingProvider lightingProvider() {
    return this.lightingProvider;
  }
  
  public Executor mainThreadExecutor() {
    return this.mainThreadExecutor;
  }
  
  public WorldChunk.UnsavedListener unsavedListener() {
    return this.unsavedListener;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkGenerationContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */