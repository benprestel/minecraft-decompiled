/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public class SurfaceWaterDepthFilterPlacementModifier extends AbstractConditionalPlacementModifier {
/*    */   static {
/* 13 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("max_water_depth").forGetter(())).apply((Applicative)instance, SurfaceWaterDepthFilterPlacementModifier::new));
/*    */   }
/*    */   public static final MapCodec<SurfaceWaterDepthFilterPlacementModifier> MODIFIER_CODEC;
/*    */   private final int maxWaterDepth;
/*    */   
/*    */   private SurfaceWaterDepthFilterPlacementModifier(int maxWaterDepth) {
/* 19 */     this.maxWaterDepth = maxWaterDepth;
/*    */   }
/*    */   
/*    */   public static SurfaceWaterDepthFilterPlacementModifier of(int maxWaterDepth) {
/* 23 */     return new SurfaceWaterDepthFilterPlacementModifier(maxWaterDepth);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 28 */     int i = context.getTopY(Heightmap.Type.OCEAN_FLOOR, pos.getX(), pos.getZ());
/* 29 */     int j = context.getTopY(Heightmap.Type.WORLD_SURFACE, pos.getX(), pos.getZ());
/* 30 */     return (j - i <= this.maxWaterDepth);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 35 */     return PlacementModifierType.SURFACE_WATER_DEPTH_FILTER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\SurfaceWaterDepthFilterPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */