package net.minecraft.command.argument;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.scoreboard.ScoreAccess;

@FunctionalInterface
public interface Operation {
  void apply(ScoreAccess paramScoreAccess1, ScoreAccess paramScoreAccess2) throws CommandSyntaxException;
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\OperationArgumentType$Operation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */