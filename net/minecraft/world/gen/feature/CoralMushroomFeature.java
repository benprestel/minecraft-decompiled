/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ public class CoralMushroomFeature extends CoralFeature {
/*    */   public CoralMushroomFeature(Codec<DefaultFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean generateCoral(WorldAccess world, Random random, BlockPos pos, BlockState state) {
/* 17 */     int i = random.nextInt(3) + 3;
/* 18 */     int j = random.nextInt(3) + 3;
/* 19 */     int k = random.nextInt(3) + 3;
/* 20 */     int l = random.nextInt(3) + 1;
/* 21 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*    */     
/* 23 */     for (int m = 0; m <= j; m++) {
/* 24 */       for (int n = 0; n <= i; n++) {
/* 25 */         for (int o = 0; o <= k; o++) {
/* 26 */           mutable.set(m + pos.getX(), n + pos.getY(), o + pos.getZ());
/* 27 */           mutable.move(Direction.DOWN, l);
/* 28 */           if (((m != 0 && m != j) || (n != 0 && n != i)) && ((
/* 29 */             o != 0 && o != k) || (n != 0 && n != i)) && ((
/* 30 */             m != 0 && m != j) || (o != 0 && o != k)) && (
/* 31 */             m == 0 || m == j || n == 0 || n == i || o == 0 || o == k) && 
/* 32 */             random.nextFloat() >= 0.1F && 
/* 33 */             !generateCoralPiece(world, random, (BlockPos)mutable, state));
/*    */         } 
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 39 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\CoralMushroomFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */