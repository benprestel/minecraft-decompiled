/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public interface Fertilizable {
/*    */   boolean isFertilizable(WorldView paramWorldView, BlockPos paramBlockPos, BlockState paramBlockState);
/*    */   
/*    */   boolean canGrow(World paramWorld, Random paramRandom, BlockPos paramBlockPos, BlockState paramBlockState);
/*    */   
/*    */   void grow(ServerWorld paramServerWorld, Random paramRandom, BlockPos paramBlockPos, BlockState paramBlockState);
/*    */   
/*    */   static boolean canSpread(WorldView world, BlockPos pos, BlockState state) {
/* 20 */     return findPosToSpreadTo(Direction.Type.HORIZONTAL.stream().toList(), world, pos, state).isPresent();
/*    */   }
/*    */   
/*    */   static Optional<BlockPos> findPosToSpreadTo(World world, BlockPos pos, BlockState state) {
/* 24 */     return findPosToSpreadTo(Direction.Type.HORIZONTAL.getShuffled(world.random), (WorldView)world, pos, state);
/*    */   }
/*    */   
/*    */   private static Optional<BlockPos> findPosToSpreadTo(List<Direction> directions, WorldView world, BlockPos pos, BlockState state) {
/* 28 */     for (Direction direction : directions) {
/* 29 */       BlockPos blockPos = pos.offset(direction);
/* 30 */       if (world.isAir(blockPos) && state.canPlaceAt(world, blockPos)) {
/* 31 */         return Optional.of(blockPos);
/*    */       }
/*    */     } 
/*    */     
/* 35 */     return Optional.empty();
/*    */   }
/*    */   
/*    */   default BlockPos getFertilizeParticlePos(BlockPos pos) {
/* 39 */     switch (getFertilizableType().ordinal()) { default: throw new MatchException(null, null);case 0: case 1: break; }  return 
/*    */       
/* 41 */       pos;
/*    */   }
/*    */ 
/*    */   
/*    */   default FertilizableType getFertilizableType() {
/* 46 */     return FertilizableType.GROWER; } public enum FertilizableType { NEIGHBOR_SPREADER, GROWER; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Fertilizable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */