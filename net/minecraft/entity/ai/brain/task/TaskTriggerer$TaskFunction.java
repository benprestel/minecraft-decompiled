package net.minecraft.entity.ai.brain.task;

import net.minecraft.server.world.ServerWorld;
import org.jetbrains.annotations.Nullable;

interface TaskFunction<E extends net.minecraft.entity.LivingEntity, R> {
  @Nullable
  R run(ServerWorld paramServerWorld, E paramE, long paramLong);
  
  String asString();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\TaskTriggerer$TaskFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */