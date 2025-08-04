package net.minecraft.server;

import java.util.UUID;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;

public final class ServerResourcePackProperties extends Record {
  private final UUID id;
  
  private final String url;
  
  private final String hash;
  
  private final boolean isRequired;
  
  @Nullable
  private final Text prompt;
  
  public ServerResourcePackProperties(UUID uUID, String string, String string2, boolean bl, @Nullable Text text) {
    this.id = uUID;
    this.url = string;
    this.hash = string2;
    this.isRequired = bl;
    this.prompt = text;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public UUID id() {
    return this.id;
  }
  
  public String url() {
    return this.url;
  }
  
  public String hash() {
    return this.hash;
  }
  
  public boolean isRequired() {
    return this.isRequired;
  }
  
  @Nullable
  public Text prompt() {
    return this.prompt;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\MinecraftServer$ServerResourcePackProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */