/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.ChestBlock;
/*     */ import net.minecraft.block.HorizontalFacingBlock;
/*     */ import net.minecraft.block.StemBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.ChestBlockEntity;
/*     */ import net.minecraft.block.enums.ChestType;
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
/*     */ enum BuiltinLogic
/*     */   implements UpgradeData.Logic
/*     */ {
/*     */   BLACKLIST(new Block[] { 
/*     */       Blocks.OBSERVER, Blocks.NETHER_PORTAL, Blocks.WHITE_CONCRETE_POWDER, Blocks.ORANGE_CONCRETE_POWDER, Blocks.MAGENTA_CONCRETE_POWDER, Blocks.LIGHT_BLUE_CONCRETE_POWDER, Blocks.YELLOW_CONCRETE_POWDER, Blocks.LIME_CONCRETE_POWDER, Blocks.PINK_CONCRETE_POWDER, Blocks.GRAY_CONCRETE_POWDER, 
/*     */       Blocks.LIGHT_GRAY_CONCRETE_POWDER, Blocks.CYAN_CONCRETE_POWDER, Blocks.PURPLE_CONCRETE_POWDER, Blocks.BLUE_CONCRETE_POWDER, Blocks.BROWN_CONCRETE_POWDER, Blocks.GREEN_CONCRETE_POWDER, Blocks.RED_CONCRETE_POWDER, Blocks.BLACK_CONCRETE_POWDER, Blocks.ANVIL, Blocks.CHIPPED_ANVIL, 
/*     */       Blocks.DAMAGED_ANVIL, Blocks.DRAGON_EGG, Blocks.GRAVEL, Blocks.SAND, Blocks.RED_SAND, Blocks.OAK_SIGN, Blocks.SPRUCE_SIGN, Blocks.BIRCH_SIGN, Blocks.ACACIA_SIGN, Blocks.CHERRY_SIGN, 
/*     */       Blocks.JUNGLE_SIGN, Blocks.DARK_OAK_SIGN, Blocks.PALE_OAK_SIGN, Blocks.OAK_WALL_SIGN, Blocks.SPRUCE_WALL_SIGN, Blocks.BIRCH_WALL_SIGN, Blocks.ACACIA_WALL_SIGN, Blocks.JUNGLE_WALL_SIGN, Blocks.DARK_OAK_WALL_SIGN, Blocks.PALE_OAK_WALL_SIGN, 
/*     */       Blocks.OAK_HANGING_SIGN, Blocks.SPRUCE_HANGING_SIGN, Blocks.BIRCH_HANGING_SIGN, Blocks.ACACIA_HANGING_SIGN, Blocks.JUNGLE_HANGING_SIGN, Blocks.DARK_OAK_HANGING_SIGN, Blocks.PALE_OAK_HANGING_SIGN, Blocks.OAK_WALL_HANGING_SIGN, Blocks.SPRUCE_WALL_HANGING_SIGN, Blocks.BIRCH_WALL_HANGING_SIGN, 
/*     */       Blocks.ACACIA_WALL_HANGING_SIGN, Blocks.JUNGLE_WALL_HANGING_SIGN, Blocks.DARK_OAK_WALL_HANGING_SIGN, Blocks.PALE_OAK_WALL_HANGING_SIGN })
/*     */   {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/* 298 */       return oldState;
/*     */     }
/*     */   },
/*     */   DEFAULT(new Block[0])
/*     */   {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/* 304 */       return oldState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, currentPos, direction, otherPos, world.getBlockState(otherPos), world.getRandom());
/*     */     }
/*     */   },
/*     */   CHEST(new Block[] { Blocks.CHEST, Blocks.TRAPPED_CHEST })
/*     */   {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/* 310 */       if (otherState.isOf(oldState.getBlock()) && direction.getAxis().isHorizontal())
/*     */       {
/* 312 */         if (oldState.get((Property)ChestBlock.CHEST_TYPE) == ChestType.SINGLE && otherState.get((Property)ChestBlock.CHEST_TYPE) == ChestType.SINGLE) {
/*     */           
/* 314 */           Direction direction2 = (Direction)oldState.get((Property)ChestBlock.FACING);
/* 315 */           if (direction.getAxis() != direction2.getAxis() && direction2 == otherState.get((Property)ChestBlock.FACING)) {
/* 316 */             ChestType chestType = (direction == direction2.rotateYClockwise()) ? ChestType.LEFT : ChestType.RIGHT;
/* 317 */             world.setBlockState(otherPos, (BlockState)otherState.with((Property)ChestBlock.CHEST_TYPE, (Comparable)chestType.getOpposite()), 18);
/* 318 */             if (direction2 == Direction.NORTH || direction2 == Direction.EAST) {
/* 319 */               BlockEntity blockEntity = world.getBlockEntity(currentPos);
/* 320 */               BlockEntity blockEntity2 = world.getBlockEntity(otherPos);
/* 321 */               if (blockEntity instanceof ChestBlockEntity && blockEntity2 instanceof ChestBlockEntity) {
/* 322 */                 ChestBlockEntity.copyInventory((ChestBlockEntity)blockEntity, (ChestBlockEntity)blockEntity2);
/*     */               }
/*     */             } 
/*     */             
/* 326 */             return (BlockState)oldState.with((Property)ChestBlock.CHEST_TYPE, (Comparable)chestType);
/*     */           } 
/*     */         } 
/*     */       }
/* 330 */       return oldState;
/*     */     }
/*     */   },
/*     */   LEAVES(true, new Block[] { Blocks.ACACIA_LEAVES, Blocks.CHERRY_LEAVES, Blocks.BIRCH_LEAVES, Blocks.PALE_OAK_LEAVES, Blocks.DARK_OAK_LEAVES, Blocks.JUNGLE_LEAVES, Blocks.OAK_LEAVES, Blocks.SPRUCE_LEAVES })
/*     */   {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 344 */     private final ThreadLocal<List<ObjectSet<BlockPos>>> distanceToPositions = ThreadLocal.withInitial(() -> Lists.newArrayListWithCapacity(7));
/*     */ 
/*     */     
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/* 348 */       BlockState blockState = oldState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, currentPos, direction, otherPos, world.getBlockState(otherPos), world.getRandom());
/* 349 */       if (oldState != blockState) {
/* 350 */         int i = ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue();
/* 351 */         List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/* 352 */         if (list.isEmpty()) {
/* 353 */           for (int j = 0; j < 7; j++) {
/* 354 */             list.add(new ObjectOpenHashSet());
/*     */           }
/*     */         }
/*     */         
/* 358 */         ((ObjectSet)list.get(i)).add(currentPos.toImmutable());
/*     */       } 
/*     */       
/* 361 */       return oldState;
/*     */     }
/*     */ 
/*     */     
/*     */     public void postUpdate(WorldAccess world) {
/* 366 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 367 */       List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/*     */       
/* 369 */       for (int i = 2; i < list.size(); i++) {
/* 370 */         int j = i - 1;
/* 371 */         ObjectSet<BlockPos> objectSet = list.get(j);
/* 372 */         ObjectSet<BlockPos> objectSet2 = list.get(i);
/*     */         
/* 374 */         for (ObjectIterator<BlockPos> objectIterator = objectSet.iterator(); objectIterator.hasNext(); ) { BlockPos blockPos = objectIterator.next();
/* 375 */           BlockState blockState = world.getBlockState(blockPos);
/* 376 */           if (((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() < j)
/* 377 */             continue;  world.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.DISTANCE_1_7, Integer.valueOf(j)), 18);
/* 378 */           if (i != 7) {
/* 379 */             for (Direction direction : DIRECTIONS) {
/* 380 */               mutable.set((Vec3i)blockPos, direction);
/* 381 */               BlockState blockState2 = world.getBlockState((BlockPos)mutable);
/* 382 */               if (blockState2.contains((Property)Properties.DISTANCE_1_7) && ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() > i) {
/* 383 */                 objectSet2.add(mutable.toImmutable());
/*     */               }
/*     */             } 
/*     */           } }
/*     */       
/*     */       } 
/*     */ 
/*     */       
/* 391 */       list.clear();
/*     */     }
/*     */   },
/*     */   STEM_BLOCK(new Block[] { Blocks.MELON_STEM, Blocks.PUMPKIN_STEM })
/*     */   {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/* 397 */       if (((Integer)oldState.get((Property)StemBlock.AGE)).intValue() == 7) {
/* 398 */         Block block = oldState.isOf(Blocks.PUMPKIN_STEM) ? Blocks.PUMPKIN : Blocks.MELON;
/* 399 */         if (otherState.isOf(block)) {
/* 400 */           return (BlockState)(oldState.isOf(Blocks.PUMPKIN_STEM) ? Blocks.ATTACHED_PUMPKIN_STEM : Blocks.ATTACHED_MELON_STEM).getDefaultState().with((Property)HorizontalFacingBlock.FACING, (Comparable)direction);
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 406 */       return oldState;
/*     */     }
/*     */   };
/*     */ 
/*     */ 
/*     */   
/*     */   public static final Direction[] DIRECTIONS;
/*     */ 
/*     */ 
/*     */   
/*     */   BuiltinLogic(boolean addCallback, Block... blocks) {
/* 417 */     for (Block block : blocks) {
/* 418 */       UpgradeData.BLOCK_TO_LOGIC.put(block, this);
/*     */     }
/*     */     
/* 421 */     if (addCallback)
/* 422 */       UpgradeData.CALLBACK_LOGICS.add(this); 
/*     */   }
/*     */   
/*     */   static {
/*     */     DIRECTIONS = Direction.values();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\UpgradeData$BuiltinLogic.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */