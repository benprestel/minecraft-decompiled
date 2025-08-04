/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.block.AbstractRedstoneGateBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.RedstoneWireBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public interface RedstoneView
/*    */   extends BlockView {
/*    */   default int getStrongRedstonePower(BlockPos pos, Direction direction) {
/* 14 */     return getBlockState(pos).getStrongRedstonePower(this, pos, direction);
/*    */   }
/*    */   public static final Direction[] DIRECTIONS = Direction.values();
/*    */   default int getReceivedStrongRedstonePower(BlockPos pos) {
/* 18 */     int i = 0;
/* 19 */     i = Math.max(i, getStrongRedstonePower(pos.down(), Direction.DOWN));
/* 20 */     if (i >= 15) {
/* 21 */       return i;
/*    */     }
/* 23 */     i = Math.max(i, getStrongRedstonePower(pos.up(), Direction.UP));
/* 24 */     if (i >= 15) {
/* 25 */       return i;
/*    */     }
/* 27 */     i = Math.max(i, getStrongRedstonePower(pos.north(), Direction.NORTH));
/* 28 */     if (i >= 15) {
/* 29 */       return i;
/*    */     }
/* 31 */     i = Math.max(i, getStrongRedstonePower(pos.south(), Direction.SOUTH));
/* 32 */     if (i >= 15) {
/* 33 */       return i;
/*    */     }
/* 35 */     i = Math.max(i, getStrongRedstonePower(pos.west(), Direction.WEST));
/* 36 */     if (i >= 15) {
/* 37 */       return i;
/*    */     }
/* 39 */     i = Math.max(i, getStrongRedstonePower(pos.east(), Direction.EAST));
/* 40 */     return (i >= 15) ? i : i;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default int getEmittedRedstonePower(BlockPos pos, Direction direction, boolean onlyFromGate) {
/* 49 */     BlockState blockState = getBlockState(pos);
/* 50 */     if (onlyFromGate)
/* 51 */       return AbstractRedstoneGateBlock.isRedstoneGate(blockState) ? getStrongRedstonePower(pos, direction) : 0; 
/* 52 */     if (blockState.isOf(Blocks.REDSTONE_BLOCK))
/* 53 */       return 15; 
/* 54 */     if (blockState.isOf(Blocks.REDSTONE_WIRE)) {
/* 55 */       return ((Integer)blockState.get((Property)RedstoneWireBlock.POWER)).intValue();
/*    */     }
/* 57 */     return blockState.emitsRedstonePower() ? getStrongRedstonePower(pos, direction) : 0;
/*    */   }
/*    */ 
/*    */   
/*    */   default boolean isEmittingRedstonePower(BlockPos pos, Direction direction) {
/* 62 */     return (getEmittedRedstonePower(pos, direction) > 0);
/*    */   }
/*    */   
/*    */   default int getEmittedRedstonePower(BlockPos pos, Direction direction) {
/* 66 */     BlockState blockState = getBlockState(pos);
/* 67 */     int i = blockState.getWeakRedstonePower(this, pos, direction);
/* 68 */     return blockState.isSolidBlock(this, pos) ? Math.max(i, getReceivedStrongRedstonePower(pos)) : i;
/*    */   }
/*    */   
/*    */   default boolean isReceivingRedstonePower(BlockPos pos) {
/* 72 */     if (getEmittedRedstonePower(pos.down(), Direction.DOWN) > 0)
/* 73 */       return true; 
/* 74 */     if (getEmittedRedstonePower(pos.up(), Direction.UP) > 0)
/* 75 */       return true; 
/* 76 */     if (getEmittedRedstonePower(pos.north(), Direction.NORTH) > 0)
/* 77 */       return true; 
/* 78 */     if (getEmittedRedstonePower(pos.south(), Direction.SOUTH) > 0) {
/* 79 */       return true;
/*    */     }
/* 81 */     return (getEmittedRedstonePower(pos.west(), Direction.WEST) > 0) ? true : ((getEmittedRedstonePower(pos.east(), Direction.EAST) > 0));
/*    */   }
/*    */ 
/*    */   
/*    */   default int getReceivedRedstonePower(BlockPos pos) {
/* 86 */     int i = 0;
/*    */     
/* 88 */     for (Direction direction : DIRECTIONS) {
/* 89 */       int j = getEmittedRedstonePower(pos.offset(direction), direction);
/* 90 */       if (j >= 15) {
/* 91 */         return 15;
/*    */       }
/*    */       
/* 94 */       if (j > i) {
/* 95 */         i = j;
/*    */       }
/*    */     } 
/*    */     
/* 99 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\RedstoneView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */