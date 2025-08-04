/*     */ package net.minecraft.block.piston;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.PistonBlock;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class PistonHandler {
/*     */   public static final int MAX_MOVABLE_BLOCKS = 12;
/*     */   private final World world;
/*     */   private final BlockPos posFrom;
/*     */   private final boolean retracted;
/*     */   private final BlockPos posTo;
/*     */   private final Direction motionDirection;
/*     */   private final List<BlockPos> movedBlocks;
/*     */   private final List<BlockPos> brokenBlocks;
/*     */   private final Direction pistonDirection;
/*     */   
/*     */   public PistonHandler(World world, BlockPos pos, Direction dir, boolean retracted) {
/*  24 */     this.movedBlocks = Lists.newArrayList(); this.brokenBlocks = Lists.newArrayList(); this.world = world;
/*  25 */     this.posFrom = pos;
/*  26 */     this.pistonDirection = dir;
/*  27 */     this.retracted = retracted;
/*  28 */     if (retracted) {
/*  29 */       this.motionDirection = dir;
/*  30 */       this.posTo = pos.offset(dir);
/*     */     } else {
/*  32 */       this.motionDirection = dir.getOpposite();
/*  33 */       this.posTo = pos.offset(dir, 2);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean calculatePush() {
/*  38 */     this.movedBlocks.clear();
/*  39 */     this.brokenBlocks.clear();
/*  40 */     BlockState blockState = this.world.getBlockState(this.posTo);
/*  41 */     if (!PistonBlock.isMovable(blockState, this.world, this.posTo, this.motionDirection, false, this.pistonDirection)) {
/*  42 */       if (this.retracted && blockState.getPistonBehavior() == PistonBehavior.DESTROY) {
/*  43 */         this.brokenBlocks.add(this.posTo);
/*  44 */         return true;
/*     */       } 
/*  46 */       return false;
/*     */     } 
/*  48 */     if (!tryMove(this.posTo, this.motionDirection)) {
/*  49 */       return false;
/*     */     }
/*  51 */     for (int i = 0; i < this.movedBlocks.size(); i++) {
/*  52 */       BlockPos blockPos = this.movedBlocks.get(i);
/*  53 */       if (isBlockSticky(this.world.getBlockState(blockPos)) && !tryMoveAdjacentBlock(blockPos)) {
/*  54 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  58 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isBlockSticky(BlockState state) {
/*  63 */     return (state.isOf(Blocks.SLIME_BLOCK) || state.isOf(Blocks.HONEY_BLOCK));
/*     */   }
/*     */   
/*     */   private static boolean isAdjacentBlockStuck(BlockState state, BlockState adjacentState) {
/*  67 */     if (state.isOf(Blocks.HONEY_BLOCK) && adjacentState.isOf(Blocks.SLIME_BLOCK)) {
/*  68 */       return false;
/*     */     }
/*  70 */     return (state.isOf(Blocks.SLIME_BLOCK) && adjacentState.isOf(Blocks.HONEY_BLOCK)) ? false : ((isBlockSticky(state) || isBlockSticky(adjacentState)));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean tryMove(BlockPos pos, Direction dir) {
/*  75 */     BlockState blockState = this.world.getBlockState(pos);
/*  76 */     if (blockState.isAir())
/*  77 */       return true; 
/*  78 */     if (!PistonBlock.isMovable(blockState, this.world, pos, this.motionDirection, false, dir))
/*  79 */       return true; 
/*  80 */     if (pos.equals(this.posFrom))
/*  81 */       return true; 
/*  82 */     if (this.movedBlocks.contains(pos)) {
/*  83 */       return true;
/*     */     }
/*  85 */     int i = 1;
/*  86 */     if (i + this.movedBlocks.size() > 12) {
/*  87 */       return false;
/*     */     }
/*  89 */     while (isBlockSticky(blockState)) {
/*  90 */       BlockPos blockPos = pos.offset(this.motionDirection.getOpposite(), i);
/*  91 */       BlockState blockState2 = blockState;
/*  92 */       blockState = this.world.getBlockState(blockPos);
/*  93 */       if (blockState.isAir() || !isAdjacentBlockStuck(blockState2, blockState) || !PistonBlock.isMovable(blockState, this.world, blockPos, this.motionDirection, false, this.motionDirection.getOpposite()) || blockPos.equals(this.posFrom)) {
/*     */         break;
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 100 */       if (++i + this.movedBlocks.size() > 12) {
/* 101 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 105 */     int j = 0;
/*     */     int k;
/* 107 */     for (k = i - 1; k >= 0; k--) {
/* 108 */       this.movedBlocks.add(pos.offset(this.motionDirection.getOpposite(), k));
/* 109 */       j++;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 150 */     k = 1; while (true) { BlockPos blockPos2 = pos.offset(this.motionDirection, k); int l = this.movedBlocks.indexOf(blockPos2); if (l > -1) { setMovedBlocks(j, l); for (int m = 0; m <= l + j; m++) { BlockPos blockPos3 = this.movedBlocks.get(m); if (isBlockSticky(this.world.getBlockState(blockPos3)) && !tryMoveAdjacentBlock(blockPos3)) return false;  }  return true; }  blockState = this.world.getBlockState(blockPos2); if (blockState.isAir()) return true;  if (!PistonBlock.isMovable(blockState, this.world, blockPos2, this.motionDirection, true, this.motionDirection) || blockPos2.equals(this.posFrom)) return false;  if (blockState.getPistonBehavior() == PistonBehavior.DESTROY) { this.brokenBlocks.add(blockPos2); return true; }  if (this.movedBlocks.size() >= 12) return false;  this.movedBlocks.add(blockPos2); j++; k++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void setMovedBlocks(int from, int to) {
/* 157 */     List<BlockPos> list = Lists.newArrayList();
/* 158 */     List<BlockPos> list2 = Lists.newArrayList();
/* 159 */     List<BlockPos> list3 = Lists.newArrayList();
/* 160 */     list.addAll(this.movedBlocks.subList(0, to));
/* 161 */     list2.addAll(this.movedBlocks.subList(this.movedBlocks.size() - from, this.movedBlocks.size()));
/* 162 */     list3.addAll(this.movedBlocks.subList(to, this.movedBlocks.size() - from));
/* 163 */     this.movedBlocks.clear();
/* 164 */     this.movedBlocks.addAll(list);
/* 165 */     this.movedBlocks.addAll(list2);
/* 166 */     this.movedBlocks.addAll(list3);
/*     */   }
/*     */   
/*     */   private boolean tryMoveAdjacentBlock(BlockPos pos) {
/* 170 */     BlockState blockState = this.world.getBlockState(pos);
/*     */     
/* 172 */     for (Direction direction : Direction.values()) {
/* 173 */       if (direction.getAxis() != this.motionDirection.getAxis()) {
/* 174 */         BlockPos blockPos = pos.offset(direction);
/* 175 */         BlockState blockState2 = this.world.getBlockState(blockPos);
/* 176 */         if (isAdjacentBlockStuck(blockState2, blockState) && !tryMove(blockPos, direction)) {
/* 177 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 182 */     return true;
/*     */   }
/*     */   
/*     */   public Direction getMotionDirection() {
/* 186 */     return this.motionDirection;
/*     */   }
/*     */   
/*     */   public List<BlockPos> getMovedBlocks() {
/* 190 */     return this.movedBlocks;
/*     */   }
/*     */   
/*     */   public List<BlockPos> getBrokenBlocks() {
/* 194 */     return this.brokenBlocks;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\piston\PistonHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */