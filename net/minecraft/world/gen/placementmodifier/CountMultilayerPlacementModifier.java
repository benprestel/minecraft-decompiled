/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ @Deprecated
/*    */ public class CountMultilayerPlacementModifier extends PlacementModifier {
/*    */   public static final MapCodec<CountMultilayerPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   static {
/* 19 */     MODIFIER_CODEC = IntProvider.createValidatingCodec(0, 256).fieldOf("count").xmap(CountMultilayerPlacementModifier::new, placementModifier -> placementModifier.count);
/*    */   }
/*    */   private final IntProvider count;
/*    */   private CountMultilayerPlacementModifier(IntProvider count) {
/* 23 */     this.count = count;
/*    */   }
/*    */   
/*    */   public static CountMultilayerPlacementModifier of(IntProvider count) {
/* 27 */     return new CountMultilayerPlacementModifier(count);
/*    */   }
/*    */   
/*    */   public static CountMultilayerPlacementModifier of(int count) {
/* 31 */     return of((IntProvider)ConstantIntProvider.create(count));
/*    */   }
/*    */   
/*    */   public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/*    */     boolean bl;
/* 36 */     Stream.Builder<BlockPos> builder = Stream.builder();
/* 37 */     int i = 0;
/*    */ 
/*    */     
/*    */     do {
/* 41 */       bl = false;
/*    */       
/* 43 */       for (int j = 0; j < this.count.get(random); j++) {
/* 44 */         int k = random.nextInt(16) + pos.getX();
/* 45 */         int l = random.nextInt(16) + pos.getZ();
/* 46 */         int m = context.getTopY(Heightmap.Type.MOTION_BLOCKING, k, l);
/* 47 */         int n = findPos(context, k, m, l, i);
/* 48 */         if (n != Integer.MAX_VALUE) {
/* 49 */           builder.add(new BlockPos(k, n, l));
/* 50 */           bl = true;
/*    */         } 
/*    */       } 
/*    */       
/* 54 */       i++;
/* 55 */     } while (bl);
/*    */     
/* 57 */     return builder.build();
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 62 */     return PlacementModifierType.COUNT_ON_EVERY_LAYER;
/*    */   }
/*    */   
/*    */   private static int findPos(FeaturePlacementContext context, int x, int y, int z, int targetY) {
/* 66 */     BlockPos.Mutable mutable = new BlockPos.Mutable(x, y, z);
/* 67 */     int i = 0;
/* 68 */     BlockState blockState = context.getBlockState((BlockPos)mutable);
/*    */     
/* 70 */     for (int j = y; j >= context.getBottomY() + 1; j--) {
/* 71 */       mutable.setY(j - 1);
/* 72 */       BlockState blockState2 = context.getBlockState((BlockPos)mutable);
/* 73 */       if (!blocksSpawn(blockState2) && blocksSpawn(blockState) && !blockState2.isOf(Blocks.BEDROCK)) {
/* 74 */         if (i == targetY) {
/* 75 */           return mutable.getY() + 1;
/*    */         }
/*    */         
/* 78 */         i++;
/*    */       } 
/*    */       
/* 81 */       blockState = blockState2;
/*    */     } 
/*    */     
/* 84 */     return Integer.MAX_VALUE;
/*    */   }
/*    */   
/*    */   private static boolean blocksSpawn(BlockState state) {
/* 88 */     return (state.isAir() || state.isOf(Blocks.WATER) || state.isOf(Blocks.LAVA));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\CountMultilayerPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */