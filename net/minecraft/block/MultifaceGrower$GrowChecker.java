/*     */ package net.minecraft.block;
/*     */ 
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface GrowChecker
/*     */ {
/*     */   @Nullable
/*     */   BlockState getStateWithDirection(BlockState paramBlockState, BlockView paramBlockView, BlockPos paramBlockPos, Direction paramDirection);
/*     */   
/*     */   boolean canGrow(BlockView paramBlockView, BlockPos paramBlockPos, MultifaceGrower.GrowPos paramGrowPos);
/*     */   
/*     */   default MultifaceGrower.GrowType[] getGrowTypes() {
/* 101 */     return MultifaceGrower.GROW_TYPES;
/*     */   }
/*     */   
/*     */   default boolean hasDirection(BlockState state, Direction direction) {
/* 105 */     return MultifaceBlock.hasDirection(state, direction);
/*     */   }
/*     */   
/*     */   default boolean canGrow(BlockState state) {
/* 109 */     return false;
/*     */   }
/*     */   
/*     */   default boolean canGrow(BlockState state, Direction direction) {
/* 113 */     return (canGrow(state) || hasDirection(state, direction));
/*     */   }
/*     */   
/*     */   default boolean place(WorldAccess world, MultifaceGrower.GrowPos growPos, BlockState state, boolean markForPostProcessing) {
/* 117 */     BlockState blockState = getStateWithDirection(state, (BlockView)world, growPos.pos(), growPos.face());
/* 118 */     if (blockState != null) {
/* 119 */       if (markForPostProcessing) {
/* 120 */         world.getChunk(growPos.pos()).markBlockForPostProcessing(growPos.pos());
/*     */       }
/*     */       
/* 123 */       return world.setBlockState(growPos.pos(), blockState, 2);
/*     */     } 
/* 125 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MultifaceGrower$GrowChecker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */