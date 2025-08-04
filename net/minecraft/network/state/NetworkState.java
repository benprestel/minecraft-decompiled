package net.minecraft.network.state;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.handler.PacketBundleHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.util.annotation.Debug;
import org.jetbrains.annotations.Nullable;

public interface NetworkState<T extends net.minecraft.network.listener.PacketListener> {
  NetworkPhase id();
  
  NetworkSide side();
  
  PacketCodec<ByteBuf, Packet<? super T>> codec();
  
  @Nullable
  PacketBundleHandler bundleHandler();
  
  public static interface Factory {
    NetworkState.Unbound buildUnbound();
  }
  
  public static interface Unbound {
    NetworkPhase phase();
    
    NetworkSide side();
    
    @Debug
    void forEachPacketType(PacketTypeConsumer param1PacketTypeConsumer);
    
    @FunctionalInterface
    public static interface PacketTypeConsumer {
      void accept(PacketType<?> param2PacketType, int param2Int);
    }
  }
  
  @FunctionalInterface
  public static interface PacketTypeConsumer {
    void accept(PacketType<?> param1PacketType, int param1Int);
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\NetworkState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */