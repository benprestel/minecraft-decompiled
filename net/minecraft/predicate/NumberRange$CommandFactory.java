package net.minecraft.predicate;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Optional;

@FunctionalInterface
public interface CommandFactory<T extends Number, R extends NumberRange<T>> {
  R create(StringReader paramStringReader, Optional<T> paramOptional1, Optional<T> paramOptional2) throws CommandSyntaxException;
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\NumberRange$CommandFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */