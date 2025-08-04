package net.minecraft.world;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;

public interface TestableWorld {
  boolean testBlockState(BlockPos paramBlockPos, Predicate<BlockState> paramPredicate);
  
  boolean testFluidState(BlockPos paramBlockPos, Predicate<FluidState> paramPredicate);
  
  <T extends net.minecraft.block.entity.BlockEntity> Optional<T> getBlockEntity(BlockPos paramBlockPos, BlockEntityType<T> paramBlockEntityType);
  
  BlockPos getTopPosition(Heightmap.Type paramType, BlockPos paramBlockPos);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\TestableWorld.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */