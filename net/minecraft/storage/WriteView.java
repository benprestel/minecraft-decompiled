package net.minecraft.storage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import org.jetbrains.annotations.Nullable;

public interface WriteView {
  <T> void put(String paramString, Codec<T> paramCodec, T paramT);
  
  <T> void putNullable(String paramString, Codec<T> paramCodec, @Nullable T paramT);
  
  @Deprecated
  <T> void put(MapCodec<T> paramMapCodec, T paramT);
  
  void putBoolean(String paramString, boolean paramBoolean);
  
  void putByte(String paramString, byte paramByte);
  
  void putShort(String paramString, short paramShort);
  
  void putInt(String paramString, int paramInt);
  
  void putLong(String paramString, long paramLong);
  
  void putFloat(String paramString, float paramFloat);
  
  void putDouble(String paramString, double paramDouble);
  
  void putString(String paramString1, String paramString2);
  
  void putIntArray(String paramString, int[] paramArrayOfint);
  
  WriteView get(String paramString);
  
  ListView getList(String paramString);
  
  <T> ListAppender<T> getListAppender(String paramString, Codec<T> paramCodec);
  
  void remove(String paramString);
  
  boolean isEmpty();
  
  public static interface ListAppender<T> {
    void add(T param1T);
    
    boolean isEmpty();
  }
  
  public static interface ListView {
    WriteView add();
    
    void removeLast();
    
    boolean isEmpty();
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\storage\WriteView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */