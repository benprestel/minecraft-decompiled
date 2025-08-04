package net.minecraft.world;

import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;

public interface ShapeProvider {
  VoxelShape get(BlockState paramBlockState, BlockView paramBlockView, BlockPos paramBlockPos, ShapeContext paramShapeContext);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\RaycastContext$ShapeProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */