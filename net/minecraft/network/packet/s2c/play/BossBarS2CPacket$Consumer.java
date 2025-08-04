package net.minecraft.network.packet.s2c.play;

import java.util.UUID;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.text.Text;

public interface Consumer {
  default void add(UUID uuid, Text name, float percent, BossBar.Color color, BossBar.Style style, boolean darkenSky, boolean dragonMusic, boolean thickenFog) {}
  
  default void remove(UUID uuid) {}
  
  default void updateProgress(UUID uuid, float percent) {}
  
  default void updateName(UUID uuid, Text name) {}
  
  default void updateStyle(UUID id, BossBar.Color color, BossBar.Style style) {}
  
  default void updateProperties(UUID uuid, boolean darkenSky, boolean dragonMusic, boolean thickenFog) {}
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BossBarS2CPacket$Consumer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */