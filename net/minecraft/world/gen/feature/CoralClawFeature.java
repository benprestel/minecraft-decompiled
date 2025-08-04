/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ public class CoralClawFeature extends CoralFeature {
/*    */   public CoralClawFeature(Codec<DefaultFeatureConfig> codec) {
/* 15 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean generateCoral(WorldAccess world, Random random, BlockPos pos, BlockState state) {
/* 20 */     if (!generateCoralPiece(world, random, pos, state)) {
/* 21 */       return false;
/*    */     }
/* 23 */     Direction direction = Direction.Type.HORIZONTAL.random(random);
/* 24 */     int i = random.nextInt(2) + 2;
/* 25 */     List<Direction> list = Util.copyShuffled(Stream.of(new Direction[] { direction, direction.rotateYClockwise(), direction.rotateYCounterclockwise() }, ), random);
/*    */     
/* 27 */     List<Direction> list2 = list.subList(0, i); for (Direction direction2 : list2) {
/* 28 */       int k; Direction direction3; BlockPos.Mutable mutable = pos.mutableCopy();
/* 29 */       int j = random.nextInt(2) + 1;
/* 30 */       mutable.move(direction2);
/*    */ 
/*    */       
/* 33 */       if (direction2 == direction) {
/* 34 */         direction3 = direction;
/* 35 */         k = random.nextInt(3) + 2;
/*    */       } else {
/* 37 */         mutable.move(Direction.UP);
/* 38 */         Direction[] directions = { direction2, Direction.UP };
/* 39 */         direction3 = (Direction)Util.getRandom((Object[])directions, random);
/* 40 */         k = random.nextInt(3) + 3;
/*    */       } 
/*    */       int l;
/* 43 */       for (l = 0; l < j && generateCoralPiece(world, random, (BlockPos)mutable, state); l++) {
/* 44 */         mutable.move(direction3);
/*    */       }
/*    */       
/* 47 */       mutable.move(direction3.getOpposite());
/* 48 */       mutable.move(Direction.UP);
/*    */       
/* 50 */       for (l = 0; l < k; l++) {
/* 51 */         mutable.move(direction);
/* 52 */         if (!generateCoralPiece(world, random, (BlockPos)mutable, state)) {
/*    */           break;
/*    */         }
/*    */         
/* 56 */         if (random.nextFloat() < 0.25F) {
/* 57 */           mutable.move(Direction.UP);
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 62 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\CoralClawFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */