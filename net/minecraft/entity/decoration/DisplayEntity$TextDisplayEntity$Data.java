package net.minecraft.entity.decoration;

import net.minecraft.text.Text;

public final class Data extends Record {
  private final Text text;
  
  private final int lineWidth;
  
  final DisplayEntity.IntLerper textOpacity;
  
  final DisplayEntity.IntLerper backgroundColor;
  
  private final byte flags;
  
  public Data(Text text, int i, DisplayEntity.IntLerper intLerper, DisplayEntity.IntLerper intLerper2, byte b) {
    this.text = text;
    this.lineWidth = i;
    this.textOpacity = intLerper;
    this.backgroundColor = intLerper2;
    this.flags = b;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Text text() {
    return this.text;
  }
  
  public int lineWidth() {
    return this.lineWidth;
  }
  
  public DisplayEntity.IntLerper textOpacity() {
    return this.textOpacity;
  }
  
  public DisplayEntity.IntLerper backgroundColor() {
    return this.backgroundColor;
  }
  
  public byte flags() {
    return this.flags;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\DisplayEntity$TextDisplayEntity$Data.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */