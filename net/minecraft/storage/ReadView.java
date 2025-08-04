package net.minecraft.storage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.registry.RegistryWrapper;

public interface ReadView {
  <T> Optional<T> read(String paramString, Codec<T> paramCodec);
  
  @Deprecated
  <T> Optional<T> read(MapCodec<T> paramMapCodec);
  
  Optional<ReadView> getOptionalReadView(String paramString);
  
  ReadView getReadView(String paramString);
  
  Optional<ListReadView> getOptionalListReadView(String paramString);
  
  ListReadView getListReadView(String paramString);
  
  <T> Optional<TypedListReadView<T>> getOptionalTypedListView(String paramString, Codec<T> paramCodec);
  
  <T> TypedListReadView<T> getTypedListView(String paramString, Codec<T> paramCodec);
  
  boolean getBoolean(String paramString, boolean paramBoolean);
  
  byte getByte(String paramString, byte paramByte);
  
  int getShort(String paramString, short paramShort);
  
  Optional<Integer> getOptionalInt(String paramString);
  
  int getInt(String paramString, int paramInt);
  
  long getLong(String paramString, long paramLong);
  
  Optional<Long> getOptionalLong(String paramString);
  
  float getFloat(String paramString, float paramFloat);
  
  double getDouble(String paramString, double paramDouble);
  
  Optional<String> getOptionalString(String paramString);
  
  String getString(String paramString1, String paramString2);
  
  Optional<int[]> getOptionalIntArray(String paramString);
  
  @Deprecated
  RegistryWrapper.WrapperLookup getRegistries();
  
  public static interface TypedListReadView<T> extends Iterable<T> {
    boolean isEmpty();
    
    Stream<T> stream();
  }
  
  public static interface ListReadView extends Iterable<ReadView> {
    boolean isEmpty();
    
    Stream<ReadView> stream();
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\ReadView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */