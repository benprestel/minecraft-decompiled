/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class NoiseThresholdCountPlacementModifier extends AbstractCountPlacementModifier {
/*    */   static {
/* 12 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.DOUBLE.fieldOf("noise_level").forGetter(()), (App)Codec.INT.fieldOf("below_noise").forGetter(()), (App)Codec.INT.fieldOf("above_noise").forGetter(())).apply((Applicative)instance, NoiseThresholdCountPlacementModifier::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<NoiseThresholdCountPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   private final double noiseLevel;
/*    */   
/*    */   private final int belowNoise;
/*    */   private final int aboveNoise;
/*    */   
/*    */   private NoiseThresholdCountPlacementModifier(double noiseLevel, int belowNoise, int aboveNoise) {
/* 24 */     this.noiseLevel = noiseLevel;
/* 25 */     this.belowNoise = belowNoise;
/* 26 */     this.aboveNoise = aboveNoise;
/*    */   }
/*    */   
/*    */   public static NoiseThresholdCountPlacementModifier of(double noiseLevel, int belowNoise, int aboveNoise) {
/* 30 */     return new NoiseThresholdCountPlacementModifier(noiseLevel, belowNoise, aboveNoise);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getCount(Random random, BlockPos pos) {
/* 35 */     double d = Biome.FOLIAGE_NOISE.sample(pos.getX() / 200.0D, pos.getZ() / 200.0D, false);
/* 36 */     return (d < this.noiseLevel) ? this.belowNoise : this.aboveNoise;
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 41 */     return PlacementModifierType.NOISE_THRESHOLD_COUNT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\NoiseThresholdCountPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */