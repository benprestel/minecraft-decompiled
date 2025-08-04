/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public class SquarePlacementModifier
/*    */   extends PlacementModifier
/*    */ {
/* 12 */   private static final SquarePlacementModifier INSTANCE = new SquarePlacementModifier(); public static final MapCodec<SquarePlacementModifier> MODIFIER_CODEC = MapCodec.unit(() -> INSTANCE);
/*    */   
/*    */   public static SquarePlacementModifier of() {
/* 15 */     return INSTANCE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 20 */     int i = random.nextInt(16) + pos.getX();
/* 21 */     int j = random.nextInt(16) + pos.getZ();
/* 22 */     return Stream.of(new BlockPos(i, pos.getY(), j));
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 27 */     return PlacementModifierType.IN_SQUARE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\SquarePlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */