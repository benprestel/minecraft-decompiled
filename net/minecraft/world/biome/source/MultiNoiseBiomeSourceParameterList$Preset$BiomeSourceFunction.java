package net.minecraft.world.biome.source;

import java.util.function.Function;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;

@FunctionalInterface
interface BiomeSourceFunction {
  <T> MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> paramFunction);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\MultiNoiseBiomeSourceParameterList$Preset$BiomeSourceFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */