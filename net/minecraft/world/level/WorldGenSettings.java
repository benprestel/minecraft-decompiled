/*    */ package net.minecraft.world.level;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
/*    */ import net.minecraft.world.gen.GeneratorOptions;
/*    */ 
/*    */ public final class WorldGenSettings extends Record {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)GeneratorOptions.CODEC.forGetter(WorldGenSettings::generatorOptions), (App)DimensionOptionsRegistryHolder.CODEC.forGetter(WorldGenSettings::dimensionOptionsRegistryHolder)).apply((Applicative)instance, instance.stable(WorldGenSettings::new)));
/*    */   }
/*    */ 
/*    */   
/*    */   private final GeneratorOptions generatorOptions;
/*    */   
/*    */   private final DimensionOptionsRegistryHolder dimensionOptionsRegistryHolder;
/*    */   public static final Codec<WorldGenSettings> CODEC;
/*    */   
/*    */   public static <T> DataResult<T> encode(DynamicOps<T> registryOps, GeneratorOptions generatorOptions, DimensionOptionsRegistryHolder dimensionOptionsRegistryHolder) {
/* 24 */     return CODEC.encodeStart(registryOps, new WorldGenSettings(generatorOptions, dimensionOptionsRegistryHolder));
/*    */   }
/*    */   
/*    */   public static <T> DataResult<T> encode(DynamicOps<T> registryOps, GeneratorOptions generatorOptions, DynamicRegistryManager dynamicRegistryManager) {
/* 28 */     return encode(registryOps, generatorOptions, new DimensionOptionsRegistryHolder(dynamicRegistryManager.getOrThrow(RegistryKeys.DIMENSION)));
/*    */   }
/*    */   
/*    */   public WorldGenSettings(GeneratorOptions generatorOptions, DimensionOptionsRegistryHolder dimensionOptionsRegistryHolder) {
/*    */     this.generatorOptions = generatorOptions;
/*    */     this.dimensionOptionsRegistryHolder = dimensionOptionsRegistryHolder;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/level/WorldGenSettings;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/level/WorldGenSettings;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/level/WorldGenSettings;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/level/WorldGenSettings;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/level/WorldGenSettings;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/level/WorldGenSettings;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public GeneratorOptions generatorOptions() {
/*    */     return this.generatorOptions;
/*    */   }
/*    */   
/*    */   public DimensionOptionsRegistryHolder dimensionOptionsRegistryHolder() {
/*    */     return this.dimensionOptionsRegistryHolder;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\WorldGenSettings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */