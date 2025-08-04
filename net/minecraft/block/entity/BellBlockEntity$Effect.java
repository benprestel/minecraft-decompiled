package net.minecraft.block.entity;

import java.util.List;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

@FunctionalInterface
interface Effect {
  void run(World paramWorld, BlockPos paramBlockPos, List<LivingEntity> paramList);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BellBlockEntity$Effect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */