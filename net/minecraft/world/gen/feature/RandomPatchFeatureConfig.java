/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class RandomPatchFeatureConfig extends Record implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.POSITIVE_INT.fieldOf("tries").orElse(Integer.valueOf(128)).forGetter(RandomPatchFeatureConfig::tries), (App)Codecs.NON_NEGATIVE_INT.fieldOf("xz_spread").orElse(Integer.valueOf(7)).forGetter(RandomPatchFeatureConfig::xzSpread), (App)Codecs.NON_NEGATIVE_INT.fieldOf("y_spread").orElse(Integer.valueOf(3)).forGetter(RandomPatchFeatureConfig::ySpread), (App)PlacedFeature.REGISTRY_CODEC.fieldOf("feature").forGetter(RandomPatchFeatureConfig::feature)).apply((Applicative)instance, RandomPatchFeatureConfig::new));
/*    */   }
/*    */   
/*    */   private final int tries;
/*    */   
/*    */   private final int xzSpread;
/*    */   private final int ySpread;
/*    */   private final RegistryEntry<PlacedFeature> feature;
/*    */   public static final Codec<RandomPatchFeatureConfig> CODEC;
/*    */   
/*    */   public RandomPatchFeatureConfig(int i, int j, int k, RegistryEntry<PlacedFeature> registryEntry) {
/*    */     this.tries = i;
/*    */     this.xzSpread = j;
/*    */     this.ySpread = k;
/*    */     this.feature = registryEntry;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/feature/RandomPatchFeatureConfig;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/RandomPatchFeatureConfig;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/feature/RandomPatchFeatureConfig;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/feature/RandomPatchFeatureConfig;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/feature/RandomPatchFeatureConfig;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/feature/RandomPatchFeatureConfig;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int tries() {
/*    */     return this.tries;
/*    */   }
/*    */   
/*    */   public int xzSpread() {
/*    */     return this.xzSpread;
/*    */   }
/*    */   
/*    */   public int ySpread() {
/*    */     return this.ySpread;
/*    */   }
/*    */   
/*    */   public RegistryEntry<PlacedFeature> feature() {
/*    */     return this.feature;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RandomPatchFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */