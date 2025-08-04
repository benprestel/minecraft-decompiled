/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public class NoiseBasedCountPlacementModifier extends AbstractCountPlacementModifier {
/*    */   static {
/* 12 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("noise_to_count_ratio").forGetter(()), (App)Codec.DOUBLE.fieldOf("noise_factor").forGetter(()), (App)Codec.DOUBLE.fieldOf("noise_offset").orElse(Double.valueOf(0.0D)).forGetter(())).apply((Applicative)instance, NoiseBasedCountPlacementModifier::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<NoiseBasedCountPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   private final int noiseToCountRatio;
/*    */   
/*    */   private final double noiseFactor;
/*    */   private final double noiseOffset;
/*    */   
/*    */   private NoiseBasedCountPlacementModifier(int noiseToCountRatio, double noiseFactor, double noiseOffset) {
/* 24 */     this.noiseToCountRatio = noiseToCountRatio;
/* 25 */     this.noiseFactor = noiseFactor;
/* 26 */     this.noiseOffset = noiseOffset;
/*    */   }
/*    */   
/*    */   public static NoiseBasedCountPlacementModifier of(int noiseToCountRatio, double noiseFactor, double noiseOffset) {
/* 30 */     return new NoiseBasedCountPlacementModifier(noiseToCountRatio, noiseFactor, noiseOffset);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getCount(Random random, BlockPos pos) {
/* 35 */     double d = Biome.FOLIAGE_NOISE.sample(pos.getX() / this.noiseFactor, pos.getZ() / this.noiseFactor, false);
/* 36 */     return (int)Math.ceil((d + this.noiseOffset) * this.noiseToCountRatio);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 41 */     return PlacementModifierType.NOISE_BASED_COUNT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\NoiseBasedCountPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */