/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ 
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public abstract class AbstractConditionalPlacementModifier
/*    */   extends PlacementModifier {
/*    */   public final Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 11 */     return shouldPlace(context, random, pos) ? Stream.of(pos) : Stream.of(new BlockPos[0]);
/*    */   }
/*    */   
/*    */   protected abstract boolean shouldPlace(FeaturePlacementContext paramFeaturePlacementContext, Random paramRandom, BlockPos paramBlockPos);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\AbstractConditionalPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */