package net.minecraft.util.collection;

import java.util.function.IntConsumer;

public interface PaletteStorage {
  int swap(int paramInt1, int paramInt2);
  
  void set(int paramInt1, int paramInt2);
  
  int get(int paramInt);
  
  long[] getData();
  
  int getSize();
  
  int getElementBits();
  
  void forEach(IntConsumer paramIntConsumer);
  
  void writePaletteIndices(int[] paramArrayOfint);
  
  PaletteStorage copy();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\PaletteStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */