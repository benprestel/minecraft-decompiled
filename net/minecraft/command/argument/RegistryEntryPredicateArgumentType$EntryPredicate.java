package net.minecraft.command.argument;

import com.mojang.datafixers.util.Either;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;

public interface EntryPredicate<T> extends Predicate<RegistryEntry<T>> {
  Either<RegistryEntry.Reference<T>, RegistryEntryList.Named<T>> getEntry();
  
  <E> Optional<EntryPredicate<E>> tryCast(RegistryKey<? extends Registry<E>> paramRegistryKey);
  
  String asString();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryPredicateArgumentType$EntryPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */