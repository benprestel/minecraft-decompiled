package net.minecraft.world.updater;

import java.util.ListIterator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;

final class WorldData<T> extends Record {
  final RegistryKey<World> dimensionKey;
  
  final T storage;
  
  final ListIterator<WorldUpdater.Region> files;
  
  WorldData(RegistryKey<World> registryKey, T object, ListIterator<WorldUpdater.Region> listIterator) {
    this.dimensionKey = registryKey;
    this.storage = object;
    this.files = listIterator;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/updater/WorldUpdater$WorldData;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/updater/WorldUpdater$WorldData;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/updater/WorldUpdater$WorldData;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData<TT;>;
  }
  
  public RegistryKey<World> dimensionKey() {
    return this.dimensionKey;
  }
  
  public T storage() {
    return this.storage;
  }
  
  public ListIterator<WorldUpdater.Region> files() {
    return this.files;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\worl\\updater\WorldUpdater$WorldData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */