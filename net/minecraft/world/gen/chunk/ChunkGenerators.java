/*    */ package net.minecraft.world.gen.chunk;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class ChunkGenerators {
/*    */   public static MapCodec<? extends ChunkGenerator> registerAndGetDefault(Registry<MapCodec<? extends ChunkGenerator>> registry) {
/*  8 */     Registry.register(registry, "noise", NoiseChunkGenerator.CODEC);
/*  9 */     Registry.register(registry, "flat", FlatChunkGenerator.CODEC);
/* 10 */     return (MapCodec<? extends ChunkGenerator>)Registry.register(registry, "debug", DebugChunkGenerator.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\ChunkGenerators.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */