/*    */ package net.minecraft.block;
/*    */ import net.minecraft.block.enums.RailShape;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.vehicle.AbstractMinecartEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.CollisionView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ExperimentalMinecartShapeContext extends EntityShapeContext {
/*    */   @Nullable
/*    */   private BlockPos belowPos;
/*    */   @Nullable
/*    */   private BlockPos ascendingPos;
/*    */   
/*    */   protected ExperimentalMinecartShapeContext(AbstractMinecartEntity minecart, boolean collidesWithFluid) {
/* 18 */     super((Entity)minecart, collidesWithFluid, false);
/* 19 */     setIgnoredPositions(minecart);
/*    */   }
/*    */   
/*    */   private void setIgnoredPositions(AbstractMinecartEntity minecart) {
/* 23 */     BlockPos blockPos = minecart.getRailOrMinecartPos();
/* 24 */     BlockState blockState = minecart.getWorld().getBlockState(blockPos);
/* 25 */     boolean bl = AbstractRailBlock.isRail(blockState);
/* 26 */     if (bl) {
/* 27 */       this.belowPos = blockPos.down();
/* 28 */       RailShape railShape = (RailShape)blockState.get(((AbstractRailBlock)blockState.getBlock()).getShapeProperty());
/* 29 */       if (railShape.isAscending()) {
/* 30 */         switch (null.field_53826[railShape.ordinal()]) { case 1: case 2: case 3: case 4: default: break; }  this
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 35 */           .ascendingPos = null;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public VoxelShape getCollisionShape(BlockState state, CollisionView world, BlockPos pos) {
/* 43 */     return (pos.equals(this.belowPos) || pos.equals(this.ascendingPos)) ? VoxelShapes.empty() : super.getCollisionShape(state, world, pos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ExperimentalMinecartShapeContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */