/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class RandomOffsetPlacementModifier extends PlacementModifier {
/*    */   static {
/* 14 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)IntProvider.createValidatingCodec(-16, 16).fieldOf("xz_spread").forGetter(()), (App)IntProvider.createValidatingCodec(-16, 16).fieldOf("y_spread").forGetter(())).apply((Applicative)instance, RandomOffsetPlacementModifier::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<RandomOffsetPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   private final IntProvider spreadXz;
/*    */   private final IntProvider spreadY;
/*    */   
/*    */   public static RandomOffsetPlacementModifier of(IntProvider spreadXz, IntProvider spreadY) {
/* 24 */     return new RandomOffsetPlacementModifier(spreadXz, spreadY);
/*    */   }
/*    */   
/*    */   public static RandomOffsetPlacementModifier vertically(IntProvider spreadY) {
/* 28 */     return new RandomOffsetPlacementModifier((IntProvider)ConstantIntProvider.create(0), spreadY);
/*    */   }
/*    */   
/*    */   public static RandomOffsetPlacementModifier horizontally(IntProvider spreadXz) {
/* 32 */     return new RandomOffsetPlacementModifier(spreadXz, (IntProvider)ConstantIntProvider.create(0));
/*    */   }
/*    */   
/*    */   private RandomOffsetPlacementModifier(IntProvider xzSpread, IntProvider ySpread) {
/* 36 */     this.spreadXz = xzSpread;
/* 37 */     this.spreadY = ySpread;
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 42 */     int i = pos.getX() + this.spreadXz.get(random);
/* 43 */     int j = pos.getY() + this.spreadY.get(random);
/* 44 */     int k = pos.getZ() + this.spreadXz.get(random);
/* 45 */     return Stream.of(new BlockPos(i, j, k));
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 50 */     return PlacementModifierType.RANDOM_OFFSET;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\RandomOffsetPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */