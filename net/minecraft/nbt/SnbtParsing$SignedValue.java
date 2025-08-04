package net.minecraft.nbt;

final class SignedValue<T> extends Record {
  private final SnbtParsing.Sign sign;
  
  final T value;
  
  SignedValue(SnbtParsing.Sign sign, T object) {
    this.sign = sign;
    this.value = object;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/nbt/SnbtParsing$SignedValue;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/SnbtParsing$SignedValue;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/SnbtParsing$SignedValue;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/nbt/SnbtParsing$SignedValue<TT;>;
  }
  
  public SnbtParsing.Sign sign() {
    return this.sign;
  }
  
  public T value() {
    return this.value;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\SnbtParsing$SignedValue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */