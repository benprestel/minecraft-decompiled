package net.minecraft.world.chunk;

import com.mojang.serialization.DataResult;
import net.minecraft.util.collection.IndexedIterable;

public interface Reader<T, C extends ReadableContainer<T>> {
  DataResult<C> read(IndexedIterable<T> paramIndexedIterable, PalettedContainer.PaletteProvider paramPaletteProvider, ReadableContainer.Serialized<T> paramSerialized);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ReadableContainer$Reader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */