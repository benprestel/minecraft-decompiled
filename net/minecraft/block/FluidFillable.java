package net.minecraft.block;

import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

public interface FluidFillable {
  boolean canFillWithFluid(@Nullable LivingEntity paramLivingEntity, BlockView paramBlockView, BlockPos paramBlockPos, BlockState paramBlockState, Fluid paramFluid);
  
  boolean tryFillWithFluid(WorldAccess paramWorldAccess, BlockPos paramBlockPos, BlockState paramBlockState, FluidState paramFluidState);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FluidFillable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */