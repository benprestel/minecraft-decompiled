package net.minecraft.entity.ai.brain.task;

import net.minecraft.server.world.ServerWorld;

public interface Task<E extends net.minecraft.entity.LivingEntity> {
  MultiTickTask.Status getStatus();
  
  boolean tryStarting(ServerWorld paramServerWorld, E paramE, long paramLong);
  
  void tick(ServerWorld paramServerWorld, E paramE, long paramLong);
  
  void stop(ServerWorld paramServerWorld, E paramE, long paramLong);
  
  String getName();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\Task.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */