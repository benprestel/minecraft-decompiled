/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.MushroomBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ public class HugeBrownMushroomFeature extends HugeMushroomFeature {
/*    */   public HugeBrownMushroomFeature(Codec<HugeMushroomFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void generateCap(WorldAccess world, Random random, BlockPos start, int y, BlockPos.Mutable mutable, HugeMushroomFeatureConfig config) {
/* 17 */     int i = config.foliageRadius;
/*    */     
/* 19 */     for (int j = -i; j <= i; j++) {
/* 20 */       for (int k = -i; k <= i; k++) {
/* 21 */         boolean bl = (j == -i);
/* 22 */         boolean bl2 = (j == i);
/* 23 */         boolean bl3 = (k == -i);
/* 24 */         boolean bl4 = (k == i);
/* 25 */         boolean bl5 = (bl || bl2);
/* 26 */         boolean bl6 = (bl3 || bl4);
/* 27 */         if (!bl5 || !bl6) {
/* 28 */           mutable.set((Vec3i)start, j, y, k);
/* 29 */           boolean bl7 = (bl || (bl6 && j == 1 - i));
/* 30 */           boolean bl8 = (bl2 || (bl6 && j == i - 1));
/* 31 */           boolean bl9 = (bl3 || (bl5 && k == 1 - i));
/* 32 */           boolean bl10 = (bl4 || (bl5 && k == i - 1));
/* 33 */           BlockState blockState = config.capProvider.get(random, start);
/* 34 */           if (blockState.contains((Property)MushroomBlock.WEST) && blockState
/* 35 */             .contains((Property)MushroomBlock.EAST) && blockState
/* 36 */             .contains((Property)MushroomBlock.NORTH) && blockState
/* 37 */             .contains((Property)MushroomBlock.SOUTH)) {
/* 38 */             blockState = (BlockState)((BlockState)((BlockState)((BlockState)blockState.with((Property)MushroomBlock.WEST, Boolean.valueOf(bl7))).with((Property)MushroomBlock.EAST, Boolean.valueOf(bl8))).with((Property)MushroomBlock.NORTH, Boolean.valueOf(bl9))).with((Property)MushroomBlock.SOUTH, Boolean.valueOf(bl10));
/*    */           }
/*    */           
/* 41 */           generateStem(world, mutable, blockState);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getCapSize(int i, int j, int capSize, int y) {
/* 49 */     return (y <= 3) ? 0 : capSize;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\HugeBrownMushroomFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */