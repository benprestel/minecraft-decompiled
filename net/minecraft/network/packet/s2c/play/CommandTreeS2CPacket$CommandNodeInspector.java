package net.minecraft.network.packet.s2c.play;

import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public interface CommandNodeInspector<S> {
  @Nullable
  Identifier getSuggestionProviderId(ArgumentCommandNode<S, ?> paramArgumentCommandNode);
  
  boolean isExecutable(CommandNode<S> paramCommandNode);
  
  boolean hasRequiredLevel(CommandNode<S> paramCommandNode);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CommandTreeS2CPacket$CommandNodeInspector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */