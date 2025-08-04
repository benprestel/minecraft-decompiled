package net.minecraft.server.function;

import net.minecraft.util.Identifier;

public interface Tracer extends AutoCloseable {
  void traceCommandStart(int paramInt, String paramString);
  
  void traceCommandEnd(int paramInt1, String paramString, int paramInt2);
  
  void traceError(String paramString);
  
  void traceFunctionCall(int paramInt1, Identifier paramIdentifier, int paramInt2);
  
  void close();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\function\Tracer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */