/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public class SurfaceThresholdFilterPlacementModifier extends AbstractConditionalPlacementModifier {
/*    */   static {
/* 13 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Heightmap.Type.CODEC.fieldOf("heightmap").forGetter(()), (App)Codec.INT.optionalFieldOf("min_inclusive", Integer.valueOf(-2147483648)).forGetter(()), (App)Codec.INT.optionalFieldOf("max_inclusive", Integer.valueOf(2147483647)).forGetter(())).apply((Applicative)instance, SurfaceThresholdFilterPlacementModifier::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<SurfaceThresholdFilterPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   private final Heightmap.Type heightmap;
/*    */   
/*    */   private final int min;
/*    */   private final int max;
/*    */   
/*    */   private SurfaceThresholdFilterPlacementModifier(Heightmap.Type heightmap, int min, int max) {
/* 25 */     this.heightmap = heightmap;
/* 26 */     this.min = min;
/* 27 */     this.max = max;
/*    */   }
/*    */   
/*    */   public static SurfaceThresholdFilterPlacementModifier of(Heightmap.Type heightmap, int min, int max) {
/* 31 */     return new SurfaceThresholdFilterPlacementModifier(heightmap, min, max);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 36 */     long l = context.getTopY(this.heightmap, pos.getX(), pos.getZ());
/* 37 */     long m = l + this.min;
/* 38 */     long n = l + this.max;
/* 39 */     return (m <= pos.getY() && pos.getY() <= n);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 44 */     return PlacementModifierType.SURFACE_RELATIVE_THRESHOLD_FILTER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\SurfaceThresholdFilterPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */