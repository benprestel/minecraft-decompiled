package net.minecraft.network.state;

import io.netty.buffer.ByteBuf;
import java.util.function.Function;

public interface NetworkStateFactory<T extends net.minecraft.network.listener.PacketListener, B extends ByteBuf> extends NetworkState.Factory {
  NetworkState<T> bind(Function<ByteBuf, B> paramFunction);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\state\NetworkStateFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */