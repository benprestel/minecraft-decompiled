/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ enum null
/*     */ {
/*     */   private final ThreadLocal<List<ObjectSet<BlockPos>>> distanceToPositions;
/*     */   
/*     */   null(boolean bl, Block... blocks) {
/* 344 */     this.distanceToPositions = ThreadLocal.withInitial(() -> Lists.newArrayListWithCapacity(7));
/*     */   }
/*     */   
/*     */   public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/* 348 */     BlockState blockState = oldState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, currentPos, direction, otherPos, world.getBlockState(otherPos), world.getRandom());
/* 349 */     if (oldState != blockState) {
/* 350 */       int i = ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue();
/* 351 */       List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/* 352 */       if (list.isEmpty()) {
/* 353 */         for (int j = 0; j < 7; j++) {
/* 354 */           list.add(new ObjectOpenHashSet());
/*     */         }
/*     */       }
/*     */       
/* 358 */       ((ObjectSet)list.get(i)).add(currentPos.toImmutable());
/*     */     } 
/*     */     
/* 361 */     return oldState;
/*     */   }
/*     */ 
/*     */   
/*     */   public void postUpdate(WorldAccess world) {
/* 366 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 367 */     List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/*     */     
/* 369 */     for (int i = 2; i < list.size(); i++) {
/* 370 */       int j = i - 1;
/* 371 */       ObjectSet<BlockPos> objectSet = list.get(j);
/* 372 */       ObjectSet<BlockPos> objectSet2 = list.get(i);
/*     */       
/* 374 */       for (ObjectIterator<BlockPos> objectIterator = objectSet.iterator(); objectIterator.hasNext(); ) { BlockPos blockPos = objectIterator.next();
/* 375 */         BlockState blockState = world.getBlockState(blockPos);
/* 376 */         if (((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() < j)
/* 377 */           continue;  world.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.DISTANCE_1_7, Integer.valueOf(j)), 18);
/* 378 */         if (i != 7) {
/* 379 */           for (Direction direction : DIRECTIONS) {
/* 380 */             mutable.set((Vec3i)blockPos, direction);
/* 381 */             BlockState blockState2 = world.getBlockState((BlockPos)mutable);
/* 382 */             if (blockState2.contains((Property)Properties.DISTANCE_1_7) && ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() > i) {
/* 383 */               objectSet2.add(mutable.toImmutable());
/*     */             }
/*     */           } 
/*     */         } }
/*     */     
/*     */     } 
/*     */ 
/*     */     
/* 391 */     list.clear();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\UpgradeData$BuiltinLogic$4.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */