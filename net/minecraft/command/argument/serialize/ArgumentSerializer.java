package net.minecraft.command.argument.serialize;

import com.google.gson.JsonObject;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.network.PacketByteBuf;

public interface ArgumentSerializer<A extends com.mojang.brigadier.arguments.ArgumentType<?>, T extends ArgumentSerializer.ArgumentTypeProperties<A>> {
  void writePacket(T paramT, PacketByteBuf paramPacketByteBuf);
  
  T fromPacket(PacketByteBuf paramPacketByteBuf);
  
  void writeJson(T paramT, JsonObject paramJsonObject);
  
  T getArgumentTypeProperties(A paramA);
  
  public static interface ArgumentTypeProperties<A extends com.mojang.brigadier.arguments.ArgumentType<?>> {
    A createType(CommandRegistryAccess param1CommandRegistryAccess);
    
    ArgumentSerializer<A, ?> getSerializer();
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\ArgumentSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */