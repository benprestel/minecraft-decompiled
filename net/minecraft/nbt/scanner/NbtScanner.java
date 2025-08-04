package net.minecraft.nbt.scanner;

import net.minecraft.nbt.NbtType;

public interface NbtScanner {
  Result visitEnd();
  
  Result visitString(String paramString);
  
  Result visitByte(byte paramByte);
  
  Result visitShort(short paramShort);
  
  Result visitInt(int paramInt);
  
  Result visitLong(long paramLong);
  
  Result visitFloat(float paramFloat);
  
  Result visitDouble(double paramDouble);
  
  Result visitByteArray(byte[] paramArrayOfbyte);
  
  Result visitIntArray(int[] paramArrayOfint);
  
  Result visitLongArray(long[] paramArrayOflong);
  
  Result visitListMeta(NbtType<?> paramNbtType, int paramInt);
  
  NestedResult visitSubNbtType(NbtType<?> paramNbtType);
  
  NestedResult startSubNbt(NbtType<?> paramNbtType, String paramString);
  
  NestedResult startListItem(NbtType<?> paramNbtType, int paramInt);
  
  Result endNested();
  
  Result start(NbtType<?> paramNbtType);
  
  public enum NestedResult {
    ENTER, SKIP, BREAK, HALT;
  }
  
  public enum Result {
    CONTINUE, BREAK, HALT;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\scanner\NbtScanner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */