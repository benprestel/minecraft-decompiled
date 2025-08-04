/*    */ package net.minecraft.world;
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Set;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.RedstoneWireBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class DefaultRedstoneController extends RedstoneController {
/*    */   public DefaultRedstoneController(RedstoneWireBlock redstoneWireBlock) {
/* 15 */     super(redstoneWireBlock);
/*    */   }
/*    */ 
/*    */   
/*    */   public void update(World world, BlockPos pos, BlockState state, @Nullable WireOrientation orientation, boolean blockAdded) {
/* 20 */     int i = calculateTotalPowerAt(world, pos);
/* 21 */     if (((Integer)state.get((Property)RedstoneWireBlock.POWER)).intValue() != i) {
/* 22 */       if (world.getBlockState(pos) == state) {
/* 23 */         world.setBlockState(pos, (BlockState)state.with((Property)RedstoneWireBlock.POWER, Integer.valueOf(i)), 2);
/*    */       }
/*    */       
/* 26 */       Set<BlockPos> set = Sets.newHashSet();
/* 27 */       set.add(pos);
/*    */       
/* 29 */       for (Direction direction : Direction.values()) {
/* 30 */         set.add(pos.offset(direction));
/*    */       }
/*    */       
/* 33 */       for (BlockPos blockPos : set) {
/* 34 */         world.updateNeighbors(blockPos, (Block)this.wire);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   private int calculateTotalPowerAt(World world, BlockPos pos) {
/* 40 */     int i = getStrongPowerAt(world, pos);
/* 41 */     return (i == 15) ? i : Math.max(i, calculateWirePowerAt(world, pos));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\DefaultRedstoneController.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */