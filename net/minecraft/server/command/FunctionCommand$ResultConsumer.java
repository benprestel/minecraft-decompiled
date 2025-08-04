package net.minecraft.server.command;

import net.minecraft.util.Identifier;

public interface ResultConsumer<T> {
  void accept(T paramT, Identifier paramIdentifier, int paramInt);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\FunctionCommand$ResultConsumer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */