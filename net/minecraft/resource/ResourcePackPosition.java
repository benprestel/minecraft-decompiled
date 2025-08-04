package net.minecraft.resource;

public final class ResourcePackPosition extends Record {
  private final boolean required;
  
  private final ResourcePackProfile.InsertionPosition defaultPosition;
  
  private final boolean fixedPosition;
  
  public ResourcePackPosition(boolean bl, ResourcePackProfile.InsertionPosition insertionPosition, boolean bl2) {
    this.required = bl;
    this.defaultPosition = insertionPosition;
    this.fixedPosition = bl2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/resource/ResourcePackPosition;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/resource/ResourcePackPosition;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/ResourcePackPosition;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/resource/ResourcePackPosition;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/resource/ResourcePackPosition;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/resource/ResourcePackPosition;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public boolean required() {
    return this.required;
  }
  
  public ResourcePackProfile.InsertionPosition defaultPosition() {
    return this.defaultPosition;
  }
  
  public boolean fixedPosition() {
    return this.fixedPosition;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackPosition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */