package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

@FunctionalInterface
interface BlockEntityFactory<T extends BlockEntity> {
  T create(BlockPos paramBlockPos, BlockState paramBlockState);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BlockEntityType$BlockEntityFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */