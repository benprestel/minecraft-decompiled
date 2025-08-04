package net.minecraft.datafixer.fix;

final class Stat extends Record {
  final String type;
  
  final String typeKey;
  
  Stat(String string, String string2) {
    this.type = string;
    this.typeKey = string2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public String type() {
    return this.type;
  }
  
  public String typeKey() {
    return this.typeKey;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StatsCounterFix$Stat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */