/*     */ package net.minecraft.world.block;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class SixWayEntry
/*     */   implements ChainRestrictedNeighborUpdater.Entry
/*     */ {
/*     */   private final BlockPos pos;
/*     */   private final Block sourceBlock;
/*     */   @Nullable
/*     */   private WireOrientation orientation;
/*     */   @Nullable
/*     */   private final Direction except;
/*     */   private int currentDirectionIndex;
/*     */   
/*     */   SixWayEntry(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation, @Nullable Direction except) {
/* 117 */     this.currentDirectionIndex = 0; this.pos = pos;
/* 118 */     this.sourceBlock = sourceBlock;
/* 119 */     this.orientation = orientation;
/* 120 */     this.except = except;
/* 121 */     if (NeighborUpdater.UPDATE_ORDER[this.currentDirectionIndex] == except) {
/* 122 */       this.currentDirectionIndex++;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean update(World world) {
/* 128 */     Direction direction = NeighborUpdater.UPDATE_ORDER[this.currentDirectionIndex++];
/* 129 */     BlockPos blockPos = this.pos.offset(direction);
/* 130 */     BlockState blockState = world.getBlockState(blockPos);
/* 131 */     WireOrientation wireOrientation = null;
/* 132 */     if (world.getEnabledFeatures().contains(FeatureFlags.REDSTONE_EXPERIMENTS)) {
/* 133 */       if (this.orientation == null) {
/* 134 */         this.orientation = OrientationHelper.getEmissionOrientation(world, (this.except == null) ? null : this.except.getOpposite(), null);
/*     */       }
/*     */       
/* 137 */       wireOrientation = this.orientation.withFront(direction);
/*     */     } 
/*     */     
/* 140 */     NeighborUpdater.tryNeighborUpdate(world, blockState, blockPos, this.sourceBlock, wireOrientation, false);
/* 141 */     if (this.currentDirectionIndex < NeighborUpdater.UPDATE_ORDER.length && NeighborUpdater.UPDATE_ORDER[this.currentDirectionIndex] == this.except) {
/* 142 */       this.currentDirectionIndex++;
/*     */     }
/*     */     
/* 145 */     return (this.currentDirectionIndex < NeighborUpdater.UPDATE_ORDER.length);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\ChainRestrictedNeighborUpdater$SixWayEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */