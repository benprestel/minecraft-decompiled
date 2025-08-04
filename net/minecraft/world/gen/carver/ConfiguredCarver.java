/*    */ package net.minecraft.world.gen.carver;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryElementCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.chunk.Chunk;
/*    */ import net.minecraft.world.gen.chunk.AquiferSampler;
/*    */ 
/*    */ public final class ConfiguredCarver<WC extends CarverConfig> extends Record {
/*    */   private final Carver<WC> carver;
/* 20 */   public static final Codec<RegistryEntry<ConfiguredCarver<?>>> REGISTRY_CODEC = (Codec<RegistryEntry<ConfiguredCarver<?>>>)RegistryElementCodec.of(RegistryKeys.CONFIGURED_CARVER, CODEC); private final WC config; public static final Codec<ConfiguredCarver<?>> CODEC; public static final Codec<RegistryEntryList<ConfiguredCarver<?>>> LIST_CODEC = RegistryCodecs.entryList(RegistryKeys.CONFIGURED_CARVER, CODEC); static { CODEC = Registries.CARVER.getCodec().dispatch(configuredCarver -> configuredCarver.carver, Carver::getCodec); }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldCarve(Random random) {
/* 25 */     return this.carver.shouldCarve(this.config, random);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean carve(CarverContext context, Chunk chunk, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Random random, AquiferSampler aquiferSampler, ChunkPos pos, CarvingMask mask) {
/* 37 */     if (SharedConstants.isOutsideGenerationArea(chunk.getPos()))
/* 38 */       return false; 
/* 39 */     return this.carver.carve(context, this.config, chunk, posToBiome, random, aquiferSampler, pos, mask);
/*    */   }
/*    */   
/*    */   public ConfiguredCarver(Carver<WC> carver, WC config) {
/*    */     this.carver = carver;
/*    */     this.config = config;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/carver/ConfiguredCarver;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/carver/ConfiguredCarver;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/carver/ConfiguredCarver<TWC;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/carver/ConfiguredCarver;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/carver/ConfiguredCarver;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/carver/ConfiguredCarver<TWC;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/carver/ConfiguredCarver;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/carver/ConfiguredCarver;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/carver/ConfiguredCarver<TWC;>;
/*    */   }
/*    */   
/*    */   public Carver<WC> carver() {
/*    */     return this.carver;
/*    */   }
/*    */   
/*    */   public WC config() {
/*    */     return this.config;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\ConfiguredCarver.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */