package net.minecraft.registry.entry;

import com.mojang.serialization.Lifecycle;
import java.util.Optional;
import net.minecraft.registry.VersionedIdentifier;

public final class RegistryEntryInfo extends Record {
  private final Optional<VersionedIdentifier> knownPackInfo;
  
  private final Lifecycle lifecycle;
  
  public static final RegistryEntryInfo DEFAULT = new RegistryEntryInfo(Optional.empty(), Lifecycle.stable());
  
  public RegistryEntryInfo(Optional<VersionedIdentifier> optional, Lifecycle lifecycle) {
    this.knownPackInfo = optional;
    this.lifecycle = lifecycle;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/entry/RegistryEntryInfo;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/entry/RegistryEntryInfo;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/entry/RegistryEntryInfo;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/entry/RegistryEntryInfo;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/entry/RegistryEntryInfo;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/entry/RegistryEntryInfo;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Optional<VersionedIdentifier> knownPackInfo() {
    return this.knownPackInfo;
  }
  
  public Lifecycle lifecycle() {
    return this.lifecycle;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryEntryInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */