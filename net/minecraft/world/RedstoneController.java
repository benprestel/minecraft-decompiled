/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.RedstoneWireBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class RedstoneController {
/*    */   protected RedstoneController(RedstoneWireBlock wire) {
/* 14 */     this.wire = wire;
/*    */   }
/*    */   protected final RedstoneWireBlock wire;
/*    */   public abstract void update(World paramWorld, BlockPos paramBlockPos, BlockState paramBlockState, @Nullable WireOrientation paramWireOrientation, boolean paramBoolean);
/*    */   
/*    */   protected int getStrongPowerAt(World world, BlockPos pos) {
/* 20 */     return this.wire.getStrongPower(world, pos);
/*    */   }
/*    */   
/*    */   protected int getWirePowerAt(BlockPos world, BlockState pos) {
/* 24 */     return pos.isOf((Block)this.wire) ? ((Integer)pos.get((Property)RedstoneWireBlock.POWER)).intValue() : 0;
/*    */   }
/*    */   
/*    */   protected int calculateWirePowerAt(World world, BlockPos pos) {
/* 28 */     int i = 0;
/*    */     
/* 30 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 31 */       BlockPos blockPos = pos.offset(direction);
/* 32 */       BlockState blockState = world.getBlockState(blockPos);
/* 33 */       i = Math.max(i, getWirePowerAt(blockPos, blockState));
/* 34 */       BlockPos blockPos2 = pos.up();
/* 35 */       if (blockState.isSolidBlock(world, blockPos) && !world.getBlockState(blockPos2).isSolidBlock(world, blockPos2)) {
/* 36 */         BlockPos blockPos3 = blockPos.up();
/* 37 */         i = Math.max(i, getWirePowerAt(blockPos3, world.getBlockState(blockPos3))); continue;
/* 38 */       }  if (!blockState.isSolidBlock(world, blockPos)) {
/* 39 */         BlockPos blockPos3 = blockPos.down();
/* 40 */         i = Math.max(i, getWirePowerAt(blockPos3, world.getBlockState(blockPos3)));
/*    */       } 
/*    */     } 
/*    */     
/* 44 */     return Math.max(0, i - 1);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\RedstoneController.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */