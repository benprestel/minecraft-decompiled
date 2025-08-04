package net.minecraft.entity.decoration;

import java.util.List;

public final class TextLines extends Record {
  private final List<DisplayEntity.TextDisplayEntity.TextLine> lines;
  
  private final int width;
  
  public TextLines(List<DisplayEntity.TextDisplayEntity.TextLine> list, int i) {
    this.lines = list;
    this.width = i;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public List<DisplayEntity.TextDisplayEntity.TextLine> lines() {
    return this.lines;
  }
  
  public int width() {
    return this.width;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\DisplayEntity$TextDisplayEntity$TextLines.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */