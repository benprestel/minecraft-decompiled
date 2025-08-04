package net.minecraft.server.chase;

import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

final class TeleportPos extends Record {
  final RegistryKey<World> dimension;
  
  final Vec3d pos;
  
  final Vec2f rot;
  
  TeleportPos(RegistryKey<World> dimension, Vec3d pos, Vec2f rot) {
    this.dimension = dimension;
    this.pos = pos;
    this.rot = rot;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/server/chase/ChaseClient$TeleportPos;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/chase/ChaseClient$TeleportPos;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/chase/ChaseClient$TeleportPos;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/chase/ChaseClient$TeleportPos;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/server/chase/ChaseClient$TeleportPos;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/server/chase/ChaseClient$TeleportPos;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public RegistryKey<World> dimension() {
    return this.dimension;
  }
  
  public Vec3d pos() {
    return this.pos;
  }
  
  public Vec2f rot() {
    return this.rot;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\chase\ChaseClient$TeleportPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */