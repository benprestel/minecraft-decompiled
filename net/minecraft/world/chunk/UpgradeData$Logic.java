package net.minecraft.world.chunk;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;

public interface Logic {
  BlockState getUpdatedState(BlockState paramBlockState1, Direction paramDirection, BlockState paramBlockState2, WorldAccess paramWorldAccess, BlockPos paramBlockPos1, BlockPos paramBlockPos2);
  
  default void postUpdate(WorldAccess world) {}
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\UpgradeData$Logic.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */