/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public class HeightmapPlacementModifier extends PlacementModifier {
/*    */   static {
/* 13 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Heightmap.Type.CODEC.fieldOf("heightmap").forGetter(())).apply((Applicative)instance, HeightmapPlacementModifier::new));
/*    */   }
/*    */   public static final MapCodec<HeightmapPlacementModifier> MODIFIER_CODEC;
/*    */   private final Heightmap.Type heightmap;
/*    */   
/*    */   private HeightmapPlacementModifier(Heightmap.Type heightmap) {
/* 19 */     this.heightmap = heightmap;
/*    */   }
/*    */   
/*    */   public static HeightmapPlacementModifier of(Heightmap.Type heightmap) {
/* 23 */     return new HeightmapPlacementModifier(heightmap);
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 28 */     int i = pos.getX();
/* 29 */     int j = pos.getZ();
/* 30 */     int k = context.getTopY(this.heightmap, i, j);
/* 31 */     return (k > context.getBottomY()) ? Stream.of(new BlockPos(i, k, j)) : Stream.of(new BlockPos[0]);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 36 */     return PlacementModifierType.HEIGHTMAP;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\HeightmapPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */