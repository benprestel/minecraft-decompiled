package net.minecraft.network.handler;

import net.minecraft.network.packet.Packet;
import org.jetbrains.annotations.Nullable;

public interface Bundler {
  @Nullable
  Packet<?> add(Packet<?> paramPacket);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\handler\PacketBundleHandler$Bundler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */