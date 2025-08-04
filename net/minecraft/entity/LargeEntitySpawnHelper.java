/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LargeEntitySpawnHelper
/*    */ {
/*    */   public static <T extends MobEntity> Optional<T> trySpawnAt(EntityType<T> entityType, SpawnReason reason, ServerWorld world, BlockPos pos, int tries, int horizontalRange, int verticalRange, Requirements requirements, boolean requireEmptySpace) {
/* 29 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*    */     
/* 31 */     for (int i = 0; i < tries; i++) {
/* 32 */       int j = MathHelper.nextBetween(world.random, -horizontalRange, horizontalRange);
/* 33 */       int k = MathHelper.nextBetween(world.random, -horizontalRange, horizontalRange);
/* 34 */       mutable.set((Vec3i)pos, j, verticalRange, k);
/* 35 */       if (world.getWorldBorder().contains((BlockPos)mutable) && findSpawnPos(world, verticalRange, mutable, requirements))
/*    */       {
/* 37 */         if (!requireEmptySpace || world.isSpaceEmpty(entityType.getSpawnBox(mutable.getX() + 0.5D, mutable.getY(), mutable.getZ() + 0.5D))) {
/* 38 */           MobEntity mobEntity = (MobEntity)entityType.create(world, null, (BlockPos)mutable, reason, false, false);
/* 39 */           if (mobEntity != null) {
/* 40 */             if (mobEntity.canSpawn((WorldAccess)world, reason) && mobEntity.canSpawn((WorldView)world)) {
/* 41 */               world.spawnEntityAndPassengers((Entity)mobEntity);
/* 42 */               mobEntity.playAmbientSound();
/* 43 */               return Optional.of((T)mobEntity);
/*    */             } 
/*    */             
/* 46 */             mobEntity.discard();
/*    */           } 
/*    */         } 
/*    */       }
/*    */     } 
/* 51 */     return Optional.empty();
/*    */   }
/*    */   
/*    */   private static boolean findSpawnPos(ServerWorld world, int verticalRange, BlockPos.Mutable pos, Requirements requirements) {
/* 55 */     BlockPos.Mutable mutable = (new BlockPos.Mutable()).set((Vec3i)pos);
/* 56 */     BlockState blockState = world.getBlockState((BlockPos)mutable);
/*    */     
/* 58 */     for (int i = verticalRange; i >= -verticalRange; i--) {
/* 59 */       pos.move(Direction.DOWN);
/* 60 */       mutable.set((Vec3i)pos, Direction.UP);
/* 61 */       BlockState blockState2 = world.getBlockState((BlockPos)pos);
/* 62 */       if (requirements.canSpawnOn(world, (BlockPos)pos, blockState2, (BlockPos)mutable, blockState)) {
/* 63 */         pos.move(Direction.UP);
/* 64 */         return true;
/*    */       } 
/*    */       
/* 67 */       blockState = blockState2;
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 94 */     return false; } public static interface Requirements { static { IRON_GOLEM = ((world, pos, state, abovePos, aboveState) -> (state.isOf(Blocks.COBWEB) || state.isOf(Blocks.CACTUS) || state.isOf(Blocks.GLASS_PANE) || state.getBlock() instanceof net.minecraft.block.StainedGlassPaneBlock || state.getBlock() instanceof net.minecraft.block.StainedGlassBlock || state.getBlock() instanceof net.minecraft.block.LeavesBlock || state.isOf(Blocks.CONDUIT) || state.isOf(Blocks.ICE) || state.isOf(Blocks.TNT) || state.isOf(Blocks.GLOWSTONE) || state.isOf(Blocks.BEACON) || state.isOf(Blocks.SEA_LANTERN) || state.isOf(Blocks.FROSTED_ICE) || state.isOf(Blocks.TINTED_GLASS) || state.isOf(Blocks.GLASS)) ? false : (((aboveState.isAir() || aboveState.isLiquid()) && (state.isSolid() || state.isOf(Blocks.POWDER_SNOW))))); WARDEN = ((world, pos, state, abovePos, aboveState) -> (aboveState.getCollisionShape((BlockView)world, abovePos).isEmpty() && Block.isFaceFullSquare(state.getCollisionShape((BlockView)world, pos), Direction.UP))); CREAKING = ((world, pos, state, abovePos, aboveState) -> (aboveState.getCollisionShape((BlockView)world, abovePos).isEmpty() && !state.isIn(BlockTags.LEAVES) && Block.isFaceFullSquare(state.getCollisionShape((BlockView)world, pos), Direction.UP))); }
/*    */ 
/*    */     
/*    */     @Deprecated
/*    */     public static final Requirements IRON_GOLEM;
/*    */     public static final Requirements WARDEN;
/*    */     public static final Requirements CREAKING;
/*    */     
/*    */     boolean canSpawnOn(ServerWorld param1ServerWorld, BlockPos param1BlockPos1, BlockState param1BlockState1, BlockPos param1BlockPos2, BlockState param1BlockState2); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\LargeEntitySpawnHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */