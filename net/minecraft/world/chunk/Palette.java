package net.minecraft.world.chunk;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.collection.IndexedIterable;

public interface Palette<T> {
  int index(T paramT);
  
  boolean hasAny(Predicate<T> paramPredicate);
  
  T get(int paramInt);
  
  void readPacket(PacketByteBuf paramPacketByteBuf);
  
  void writePacket(PacketByteBuf paramPacketByteBuf);
  
  int getPacketSize();
  
  int getSize();
  
  Palette<T> copy(PaletteResizeListener<T> paramPaletteResizeListener);
  
  public static interface Factory {
    <A> Palette<A> create(int param1Int, IndexedIterable<A> param1IndexedIterable, PaletteResizeListener<A> param1PaletteResizeListener, List<A> param1List);
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\Palette.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */