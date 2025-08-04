package net.minecraft.advancement;

public interface Listener {
  void onRootAdded(PlacedAdvancement paramPlacedAdvancement);
  
  void onRootRemoved(PlacedAdvancement paramPlacedAdvancement);
  
  void onDependentAdded(PlacedAdvancement paramPlacedAdvancement);
  
  void onDependentRemoved(PlacedAdvancement paramPlacedAdvancement);
  
  void onClear();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementManager$Listener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */