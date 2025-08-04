package net.minecraft.world.tick;

import net.minecraft.util.math.BlockPos;

public interface TickScheduler<T> {
  void scheduleTick(OrderedTick<T> paramOrderedTick);
  
  boolean isQueued(BlockPos paramBlockPos, T paramT);
  
  int getTickCount();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\TickScheduler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */