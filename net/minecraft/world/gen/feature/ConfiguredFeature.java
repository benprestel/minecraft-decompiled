/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryElementCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public final class ConfiguredFeature<FC extends FeatureConfig, F extends Feature<FC>> extends Record {
/*    */   private final F feature;
/*    */   private final FC config;
/*    */   public static final Codec<ConfiguredFeature<?, ?>> CODEC;
/* 19 */   public static final Codec<RegistryEntry<ConfiguredFeature<?, ?>>> REGISTRY_CODEC = (Codec<RegistryEntry<ConfiguredFeature<?, ?>>>)RegistryElementCodec.of(RegistryKeys.CONFIGURED_FEATURE, CODEC); public static final Codec<RegistryEntryList<ConfiguredFeature<?, ?>>> LIST_CODEC = RegistryCodecs.entryList(RegistryKeys.CONFIGURED_FEATURE, CODEC); static { CODEC = Registries.FEATURE.getCodec().dispatch(configuredFeature -> configuredFeature.feature, Feature::getCodec); }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean generate(StructureWorldAccess world, ChunkGenerator chunkGenerator, Random random, BlockPos origin) {
/* 24 */     return this.feature.generateIfValid(this.config, world, chunkGenerator, random, origin);
/*    */   }
/*    */   
/*    */   public Stream<ConfiguredFeature<?, ?>> getDecoratedFeatures() {
/* 28 */     return Stream.concat(Stream.of(this), this.config.getDecoratedFeatures());
/*    */   }
/*    */   
/*    */   public String toString() {
/* 32 */     return "Configured: " + String.valueOf(this.feature) + ": " + String.valueOf(this.config);
/*    */   }
/*    */   
/*    */   public ConfiguredFeature(F feature, FC config) {
/*    */     this.feature = feature;
/*    */     this.config = config;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/ConfiguredFeature;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/ConfiguredFeature;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/ConfiguredFeature<TFC;TF;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/ConfiguredFeature;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/ConfiguredFeature;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/ConfiguredFeature<TFC;TF;>;
/*    */   }
/*    */   
/*    */   public F feature() {
/*    */     return this.feature;
/*    */   }
/*    */   
/*    */   public FC config() {
/*    */     return this.config;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\ConfiguredFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */