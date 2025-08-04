package net.minecraft.util;

final class ErrorEntry extends Record {
  final ErrorReporter.Impl source;
  
  final ErrorReporter.Error error;
  
  ErrorEntry(ErrorReporter.Impl impl, ErrorReporter.Error error) {
    this.source = impl;
    this.error = error;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/util/ErrorReporter$Impl$ErrorEntry;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public ErrorReporter.Impl source() {
    return this.source;
  }
  
  public ErrorReporter.Error error() {
    return this.error;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ErrorReporter$Impl$ErrorEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */