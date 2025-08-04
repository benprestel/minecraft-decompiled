package net.minecraft.world.updater;

import java.util.List;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.storage.RegionFile;

final class Region extends Record {
  final RegionFile file;
  
  final List<ChunkPos> chunksToUpgrade;
  
  Region(RegionFile regionFile, List<ChunkPos> list) {
    this.file = regionFile;
    this.chunksToUpgrade = list;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/updater/WorldUpdater$Region;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$Region;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/updater/WorldUpdater$Region;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$Region;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/updater/WorldUpdater$Region;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/updater/WorldUpdater$Region;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public RegionFile file() {
    return this.file;
  }
  
  public List<ChunkPos> chunksToUpgrade() {
    return this.chunksToUpgrade;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\worl\\updater\WorldUpdater$Region.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */