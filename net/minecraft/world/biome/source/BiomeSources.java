/*    */ package net.minecraft.world.biome.source;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class BiomeSources {
/*    */   public static MapCodec<? extends BiomeSource> registerAndGetDefault(Registry<MapCodec<? extends BiomeSource>> registry) {
/*  8 */     Registry.register(registry, "fixed", FixedBiomeSource.CODEC);
/*  9 */     Registry.register(registry, "multi_noise", MultiNoiseBiomeSource.CODEC);
/* 10 */     Registry.register(registry, "checkerboard", CheckerboardBiomeSource.CODEC);
/* 11 */     return (MapCodec<? extends BiomeSource>)Registry.register(registry, "the_end", TheEndBiomeSource.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\BiomeSources.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */