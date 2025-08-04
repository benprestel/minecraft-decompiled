/*    */ package net.minecraft.world.dimension;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public final class DimensionOptions extends Record {
/*    */   private final RegistryEntry<DimensionType> dimensionTypeEntry;
/*    */   private final ChunkGenerator chunkGenerator;
/*    */   
/* 13 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)DimensionType.REGISTRY_CODEC.fieldOf("type").forGetter(DimensionOptions::dimensionTypeEntry), (App)ChunkGenerator.CODEC.fieldOf("generator").forGetter(DimensionOptions::chunkGenerator)).apply((Applicative)instance, instance.stable(DimensionOptions::new))); }
/*    */   public static final Codec<DimensionOptions> CODEC;
/*    */   public DimensionOptions(RegistryEntry<DimensionType> dimensionTypeEntry, ChunkGenerator chunkGenerator) { this.dimensionTypeEntry = dimensionTypeEntry;
/*    */     this.chunkGenerator = chunkGenerator; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/dimension/DimensionOptions;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptions; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/dimension/DimensionOptions;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/* 17 */     //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptions; } public static final RegistryKey<DimensionOptions> OVERWORLD = RegistryKey.of(RegistryKeys.DIMENSION, Identifier.ofVanilla("overworld")), NETHER = RegistryKey.of(RegistryKeys.DIMENSION, Identifier.ofVanilla("the_nether")), END = RegistryKey.of(RegistryKeys.DIMENSION, Identifier.ofVanilla("the_end"));
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/dimension/DimensionOptions;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/dimension/DimensionOptions;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<DimensionType> dimensionTypeEntry() {
/*    */     return this.dimensionTypeEntry;
/*    */   }
/*    */   
/*    */   public ChunkGenerator chunkGenerator() {
/*    */     return this.chunkGenerator;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\DimensionOptions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */