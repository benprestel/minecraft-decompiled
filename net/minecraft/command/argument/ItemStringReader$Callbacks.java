package net.minecraft.command.argument;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import net.minecraft.component.ComponentType;
import net.minecraft.item.Item;
import net.minecraft.registry.entry.RegistryEntry;

public interface Callbacks {
  default void onItem(RegistryEntry<Item> item) {}
  
  default <T> void onComponentAdded(ComponentType<T> type, T value) {}
  
  default <T> void onComponentRemoved(ComponentType<T> type) {}
  
  default void setSuggestor(Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestor) {}
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemStringReader$Callbacks.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */