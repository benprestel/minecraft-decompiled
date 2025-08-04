package net.minecraft.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public interface FluidModificationItem {
  default void onEmptied(@Nullable LivingEntity user, World world, ItemStack stack, BlockPos pos) {}
  
  boolean placeFluid(@Nullable LivingEntity paramLivingEntity, World paramWorld, BlockPos paramBlockPos, @Nullable BlockHitResult paramBlockHitResult);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FluidModificationItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */