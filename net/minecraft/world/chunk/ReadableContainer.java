package net.minecraft.world.chunk;

import com.mojang.serialization.DataResult;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.LongStream;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.collection.IndexedIterable;

public interface ReadableContainer<T> {
  T get(int paramInt1, int paramInt2, int paramInt3);
  
  void forEachValue(Consumer<T> paramConsumer);
  
  void writePacket(PacketByteBuf paramPacketByteBuf);
  
  int getPacketSize();
  
  boolean hasAny(Predicate<T> paramPredicate);
  
  void count(PalettedContainer.Counter<T> paramCounter);
  
  PalettedContainer<T> copy();
  
  PalettedContainer<T> slice();
  
  Serialized<T> serialize(IndexedIterable<T> paramIndexedIterable, PalettedContainer.PaletteProvider paramPaletteProvider);
  
  public static interface Reader<T, C extends ReadableContainer<T>> {
    DataResult<C> read(IndexedIterable<T> param1IndexedIterable, PalettedContainer.PaletteProvider param1PaletteProvider, ReadableContainer.Serialized<T> param1Serialized);
  }
  
  public static final class Serialized<T> extends Record {
    private final List<T> paletteEntries;
    
    private final Optional<LongStream> storage;
    
    public Serialized(List<T> list, Optional<LongStream> optional) {
      this.paletteEntries = list;
      this.storage = optional;
    }
    
    public final String toString() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/ReadableContainer$Serialized;)Ljava/lang/String;
      //   6: areturn
      // Line number table:
      //   Java source line number -> byte code offset
      //   #0	-> 0
      // Local variable table:
      //   start	length	slot	name	descriptor
      //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized;
      // Local variable type table:
      //   start	length	slot	name	signature
      //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized<TT;>;
    }
    
    public final int hashCode() {
      // Byte code:
      //   0: aload_0
      //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/ReadableContainer$Serialized;)I
      //   6: ireturn
      // Line number table:
      //   Java source line number -> byte code offset
      //   #0	-> 0
      // Local variable table:
      //   start	length	slot	name	descriptor
      //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized;
      // Local variable type table:
      //   start	length	slot	name	signature
      //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized<TT;>;
    }
    
    public final boolean equals(Object object) {
      // Byte code:
      //   0: aload_0
      //   1: aload_1
      //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/ReadableContainer$Serialized;Ljava/lang/Object;)Z
      //   7: ireturn
      // Line number table:
      //   Java source line number -> byte code offset
      //   #0	-> 0
      // Local variable table:
      //   start	length	slot	name	descriptor
      //   0	8	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized;
      //   0	8	1	object	Ljava/lang/Object;
      // Local variable type table:
      //   start	length	slot	name	signature
      //   0	8	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized<TT;>;
    }
    
    public List<T> paletteEntries() {
      return this.paletteEntries;
    }
    
    public Optional<LongStream> storage() {
      return this.storage;
    }
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ReadableContainer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */