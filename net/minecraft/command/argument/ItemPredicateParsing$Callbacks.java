package net.minecraft.command.argument;

import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Dynamic;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.util.Identifier;

public interface Callbacks<T, C, P> {
  T itemMatchPredicate(ImmutableStringReader paramImmutableStringReader, Identifier paramIdentifier) throws CommandSyntaxException;
  
  Stream<Identifier> streamItemIds();
  
  T tagMatchPredicate(ImmutableStringReader paramImmutableStringReader, Identifier paramIdentifier) throws CommandSyntaxException;
  
  Stream<Identifier> streamTags();
  
  C componentCheck(ImmutableStringReader paramImmutableStringReader, Identifier paramIdentifier) throws CommandSyntaxException;
  
  Stream<Identifier> streamComponentIds();
  
  T componentMatchPredicate(ImmutableStringReader paramImmutableStringReader, C paramC, Dynamic<?> paramDynamic) throws CommandSyntaxException;
  
  T componentPresencePredicate(ImmutableStringReader paramImmutableStringReader, C paramC);
  
  P subPredicateCheck(ImmutableStringReader paramImmutableStringReader, Identifier paramIdentifier) throws CommandSyntaxException;
  
  Stream<Identifier> streamSubPredicateIds();
  
  T subPredicatePredicate(ImmutableStringReader paramImmutableStringReader, P paramP, Dynamic<?> paramDynamic) throws CommandSyntaxException;
  
  T negate(T paramT);
  
  T anyOf(List<T> paramList);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemPredicateParsing$Callbacks.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */