package net.minecraft.world.border;

import net.minecraft.util.shape.VoxelShape;

interface Area {
  double getBoundWest();
  
  double getBoundEast();
  
  double getBoundNorth();
  
  double getBoundSouth();
  
  double getSize();
  
  double getShrinkingSpeed();
  
  long getSizeLerpTime();
  
  double getSizeLerpTarget();
  
  WorldBorderStage getStage();
  
  void onMaxRadiusChanged();
  
  void onCenterChanged();
  
  Area getAreaInstance();
  
  VoxelShape asVoxelShape();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\border\WorldBorder$Area.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */