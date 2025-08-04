package net.minecraft.resource;

import java.io.InputStream;
import java.util.function.BiConsumer;
import net.minecraft.util.Identifier;

@FunctionalInterface
public interface ResultConsumer extends BiConsumer<Identifier, InputSupplier<InputStream>> {}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePack$ResultConsumer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */