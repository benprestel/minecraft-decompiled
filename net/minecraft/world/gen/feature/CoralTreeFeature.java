/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ public class CoralTreeFeature extends CoralFeature {
/*    */   public CoralTreeFeature(Codec<DefaultFeatureConfig> codec) {
/* 13 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean generateCoral(WorldAccess world, Random random, BlockPos pos, BlockState state) {
/* 18 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 19 */     int i = random.nextInt(3) + 1;
/*    */     
/* 21 */     for (int j = 0; j < i; j++) {
/* 22 */       if (!generateCoralPiece(world, random, (BlockPos)mutable, state)) {
/* 23 */         return true;
/*    */       }
/*    */       
/* 26 */       mutable.move(Direction.UP);
/*    */     } 
/*    */     
/* 29 */     BlockPos blockPos = mutable.toImmutable();
/* 30 */     int k = random.nextInt(3) + 2;
/* 31 */     List<Direction> list = Direction.Type.HORIZONTAL.getShuffled(random);
/*    */     
/* 33 */     List<Direction> list2 = list.subList(0, k); for (Direction direction : list2) {
/* 34 */       mutable.set((Vec3i)blockPos);
/* 35 */       mutable.move(direction);
/* 36 */       int l = random.nextInt(5) + 2;
/* 37 */       int m = 0;
/*    */       
/* 39 */       for (int n = 0; n < l && generateCoralPiece(world, random, (BlockPos)mutable, state); n++) {
/* 40 */         m++;
/* 41 */         mutable.move(Direction.UP);
/* 42 */         if (n == 0 || (m >= 2 && random.nextFloat() < 0.25F)) {
/* 43 */           mutable.move(direction);
/* 44 */           m = 0;
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 49 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\CoralTreeFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */