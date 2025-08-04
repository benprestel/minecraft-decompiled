package net.minecraft.command.argument;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collection;
import net.minecraft.server.command.ServerCommandSource;

@FunctionalInterface
public interface GameProfileArgument {
  Collection<GameProfile> getNames(ServerCommandSource paramServerCommandSource) throws CommandSyntaxException;
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\GameProfileArgumentType$GameProfileArgument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */