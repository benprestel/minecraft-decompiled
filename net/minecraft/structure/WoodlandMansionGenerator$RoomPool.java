package net.minecraft.structure;

import net.minecraft.util.math.random.Random;

abstract class RoomPool {
  public abstract String getSmallRoom(Random paramRandom);
  
  public abstract String getSmallSecretRoom(Random paramRandom);
  
  public abstract String getMediumFunctionalRoom(Random paramRandom, boolean paramBoolean);
  
  public abstract String getMediumGenericRoom(Random paramRandom, boolean paramBoolean);
  
  public abstract String getMediumSecretRoom(Random paramRandom);
  
  public abstract String getBigRoom(Random paramRandom);
  
  public abstract String getBigSecretRoom(Random paramRandom);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\WoodlandMansionGenerator$RoomPool.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */