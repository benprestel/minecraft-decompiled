/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Degradable<T extends Enum<T>>
/*    */ {
/*    */   public static final int DEGRADING_RANGE = 4;
/*    */   
/*    */   default void tickDegradation(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 16 */     float f = 0.05688889F;
/* 17 */     if (random.nextFloat() < 0.05688889F) {
/* 18 */       tryDegrade(state, world, pos, random).ifPresent(degraded -> serverWorld.setBlockState(blockPos, degraded));
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default Optional<BlockState> tryDegrade(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 25 */     int i = getDegradationLevel().ordinal();
/* 26 */     int j = 0;
/* 27 */     int k = 0;
/*    */     
/* 29 */     for (BlockPos blockPos : BlockPos.iterateOutwards(pos, 4, 4, 4)) {
/* 30 */       int l = blockPos.getManhattanDistance((Vec3i)pos);
/* 31 */       if (l > 4) {
/*    */         break;
/*    */       }
/*    */       
/* 35 */       if (blockPos.equals(pos)) continue;  Block block = world.getBlockState(blockPos).getBlock(); if (block instanceof Degradable) { Degradable<?> degradable = (Degradable)block;
/* 36 */         Enum<?> enum_ = (Enum<?>)degradable.getDegradationLevel();
/* 37 */         if (getDegradationLevel().getClass() != enum_.getClass())
/* 38 */           continue;  int m = enum_.ordinal();
/* 39 */         if (m < i) {
/* 40 */           return Optional.empty();
/*    */         }
/*    */         
/* 43 */         if (m > i) {
/* 44 */           k++; continue;
/*    */         } 
/* 46 */         j++; }
/*    */     
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 52 */     float f = (k + 1) / (k + j + 1);
/* 53 */     float g = f * f * getDegradationChanceMultiplier();
/* 54 */     return (random.nextFloat() < g) ? getDegradationResult(state) : Optional.empty();
/*    */   }
/*    */   
/*    */   Optional<BlockState> getDegradationResult(BlockState paramBlockState);
/*    */   
/*    */   float getDegradationChanceMultiplier();
/*    */   
/*    */   T getDegradationLevel();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Degradable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */