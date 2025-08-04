package net.minecraft.network.packet.c2s.play;

import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public interface Handler {
  void interact(Hand paramHand);
  
  void interactAt(Hand paramHand, Vec3d paramVec3d);
  
  void attack();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerInteractEntityC2SPacket$Handler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */