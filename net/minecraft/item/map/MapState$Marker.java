package net.minecraft.item.map;

import net.minecraft.registry.entry.RegistryEntry;

final class Marker extends Record {
  private final RegistryEntry<MapDecorationType> type;
  
  private final byte x;
  
  private final byte y;
  
  private final byte rot;
  
  Marker(RegistryEntry<MapDecorationType> registryEntry, byte b, byte c, byte d) {
    this.type = registryEntry;
    this.x = b;
    this.y = c;
    this.rot = d;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/item/map/MapState$Marker;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/item/map/MapState$Marker;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/map/MapState$Marker;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/item/map/MapState$Marker;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/item/map/MapState$Marker;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/item/map/MapState$Marker;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public RegistryEntry<MapDecorationType> type() {
    return this.type;
  }
  
  public byte x() {
    return this.x;
  }
  
  public byte y() {
    return this.y;
  }
  
  public byte rot() {
    return this.rot;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\map\MapState$Marker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */