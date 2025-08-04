package net.minecraft.server.dedicated;

import net.minecraft.network.QueryableServer;

public interface DedicatedServer extends QueryableServer {
  ServerPropertiesHandler getProperties();
  
  String getHostname();
  
  int getPort();
  
  String getMotd();
  
  String[] getPlayerNames();
  
  String getLevelName();
  
  String getPlugins();
  
  String executeRconCommand(String paramString);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\DedicatedServer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */