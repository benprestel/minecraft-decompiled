package net.minecraft.server;

import net.minecraft.registry.CombinedDynamicRegistries;
import net.minecraft.registry.ServerDynamicRegistryType;
import net.minecraft.resource.LifecycledResourceManager;

@FunctionalInterface
public interface SaveApplierFactory<D, R> {
  R create(LifecycledResourceManager paramLifecycledResourceManager, DataPackContents paramDataPackContents, CombinedDynamicRegistries<ServerDynamicRegistryType> paramCombinedDynamicRegistries, D paramD);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\SaveLoading$SaveApplierFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */