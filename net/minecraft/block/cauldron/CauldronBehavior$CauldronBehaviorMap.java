package net.minecraft.block.cauldron;

import java.util.Map;
import net.minecraft.item.Item;

public final class CauldronBehaviorMap extends Record {
  private final String name;
  
  private final Map<Item, CauldronBehavior> map;
  
  public CauldronBehaviorMap(String string, Map<Item, CauldronBehavior> map) {
    this.name = string;
    this.map = map;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/block/cauldron/CauldronBehavior$CauldronBehaviorMap;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public String name() {
    return this.name;
  }
  
  public Map<Item, CauldronBehavior> map() {
    return this.map;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\cauldron\CauldronBehavior$CauldronBehaviorMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */