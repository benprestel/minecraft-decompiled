package net.minecraft.world.entity;

public interface EntityHandler<T> {
  void create(T paramT);
  
  void destroy(T paramT);
  
  void startTicking(T paramT);
  
  void stopTicking(T paramT);
  
  void startTracking(T paramT);
  
  void stopTracking(T paramT);
  
  void updateLoadStatus(T paramT);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\EntityHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */