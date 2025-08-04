package net.minecraft.registry;

import java.util.List;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.registry.tag.TagKey;

public interface MutableRegistry<T> extends Registry<T> {
  RegistryEntry.Reference<T> add(RegistryKey<T> paramRegistryKey, T paramT, RegistryEntryInfo paramRegistryEntryInfo);
  
  void setEntries(TagKey<T> paramTagKey, List<RegistryEntry<T>> paramList);
  
  boolean isEmpty();
  
  RegistryEntryLookup<T> createMutableRegistryLookup();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\MutableRegistry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */