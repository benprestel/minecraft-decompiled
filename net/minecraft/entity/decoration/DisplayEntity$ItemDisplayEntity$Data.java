package net.minecraft.entity.decoration;

import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;

public final class Data extends Record {
  private final ItemStack itemStack;
  
  private final ItemDisplayContext itemTransform;
  
  public Data(ItemStack itemStack, ItemDisplayContext itemDisplayContext) {
    this.itemStack = itemStack;
    this.itemTransform = itemDisplayContext;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public ItemStack itemStack() {
    return this.itemStack;
  }
  
  public ItemDisplayContext itemTransform() {
    return this.itemTransform;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\DisplayEntity$ItemDisplayEntity$Data.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */