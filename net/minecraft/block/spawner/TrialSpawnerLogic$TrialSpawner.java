package net.minecraft.block.spawner;

import net.minecraft.block.enums.TrialSpawnerState;
import net.minecraft.world.World;

public interface TrialSpawner {
  void setSpawnerState(World paramWorld, TrialSpawnerState paramTrialSpawnerState);
  
  TrialSpawnerState getSpawnerState();
  
  void updateListeners();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\TrialSpawnerLogic$TrialSpawner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */