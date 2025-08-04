/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.MushroomBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ public class HugeRedMushroomFeature extends HugeMushroomFeature {
/*    */   public HugeRedMushroomFeature(Codec<HugeMushroomFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void generateCap(WorldAccess world, Random random, BlockPos start, int y, BlockPos.Mutable mutable, HugeMushroomFeatureConfig config) {
/* 17 */     for (int i = y - 3; i <= y; i++) {
/* 18 */       int j = (i < y) ? config.foliageRadius : (config.foliageRadius - 1);
/* 19 */       int k = config.foliageRadius - 2;
/*    */       
/* 21 */       for (int l = -j; l <= j; l++) {
/* 22 */         for (int m = -j; m <= j; m++) {
/* 23 */           boolean bl = (l == -j);
/* 24 */           boolean bl2 = (l == j);
/* 25 */           boolean bl3 = (m == -j);
/* 26 */           boolean bl4 = (m == j);
/* 27 */           boolean bl5 = (bl || bl2);
/* 28 */           boolean bl6 = (bl3 || bl4);
/* 29 */           if (i >= y || bl5 != bl6) {
/* 30 */             mutable.set((Vec3i)start, l, i, m);
/* 31 */             BlockState blockState = config.capProvider.get(random, start);
/* 32 */             if (blockState.contains((Property)MushroomBlock.WEST) && blockState
/* 33 */               .contains((Property)MushroomBlock.EAST) && blockState
/* 34 */               .contains((Property)MushroomBlock.NORTH) && blockState
/* 35 */               .contains((Property)MushroomBlock.SOUTH) && blockState
/* 36 */               .contains((Property)MushroomBlock.UP))
/*    */             {
/*    */ 
/*    */ 
/*    */               
/* 41 */               blockState = (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)blockState.with((Property)MushroomBlock.UP, Boolean.valueOf((i >= y - 1)))).with((Property)MushroomBlock.WEST, Boolean.valueOf((l < -k)))).with((Property)MushroomBlock.EAST, Boolean.valueOf((l > k)))).with((Property)MushroomBlock.NORTH, Boolean.valueOf((m < -k)))).with((Property)MushroomBlock.SOUTH, Boolean.valueOf((m > k)));
/*    */             }
/*    */             
/* 44 */             generateStem(world, mutable, blockState);
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getCapSize(int i, int j, int capSize, int y) {
/* 53 */     int k = 0;
/* 54 */     if (y < j && y >= j - 3) {
/* 55 */       k = capSize;
/* 56 */     } else if (y == j) {
/* 57 */       k = capSize;
/*    */     } 
/*    */     
/* 60 */     return k;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\HugeRedMushroomFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */