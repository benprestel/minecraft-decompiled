package net.minecraft.network.packet.s2c.play;

import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface BlockEntityVisitor {
  void accept(BlockPos paramBlockPos, BlockEntityType<?> paramBlockEntityType, @Nullable NbtCompound paramNbtCompound);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChunkData$BlockEntityVisitor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */