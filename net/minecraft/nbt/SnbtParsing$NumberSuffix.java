package net.minecraft.nbt;

import org.jetbrains.annotations.Nullable;

final class NumberSuffix extends Record {
  @Nullable
  final SnbtParsing.Signedness signed;
  
  @Nullable
  final SnbtParsing.NumericType type;
  
  public static final NumberSuffix DEFAULT = new NumberSuffix(null, null);
  
  NumberSuffix(@Nullable SnbtParsing.Signedness signedness, @Nullable SnbtParsing.NumericType numericType) {
    this.signed = signedness;
    this.type = numericType;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/nbt/SnbtParsing$NumberSuffix;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  @Nullable
  public SnbtParsing.Signedness signed() {
    return this.signed;
  }
  
  @Nullable
  public SnbtParsing.NumericType type() {
    return this.type;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\SnbtParsing$NumberSuffix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */