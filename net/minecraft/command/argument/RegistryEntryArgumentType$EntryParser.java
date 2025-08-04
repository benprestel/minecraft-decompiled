package net.minecraft.command.argument;

import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;

public interface EntryParser<T, O> {
  RegistryEntry<T> parse(ImmutableStringReader paramImmutableStringReader, RegistryWrapper.WrapperLookup paramWrapperLookup, DynamicOps<O> paramDynamicOps, Codec<T> paramCodec, RegistryWrapper.Impl<T> paramImpl) throws CommandSyntaxException;
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryArgumentType$EntryParser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */