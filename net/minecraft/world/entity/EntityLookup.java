package net.minecraft.world.entity;

import java.util.UUID;
import java.util.function.Consumer;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.function.LazyIterationConsumer;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.Nullable;

public interface EntityLookup<T extends EntityLike> {
  @Nullable
  T get(int paramInt);
  
  @Nullable
  T get(UUID paramUUID);
  
  Iterable<T> iterate();
  
  <U extends T> void forEach(TypeFilter<T, U> paramTypeFilter, LazyIterationConsumer<U> paramLazyIterationConsumer);
  
  void forEachIntersects(Box paramBox, Consumer<T> paramConsumer);
  
  <U extends T> void forEachIntersects(TypeFilter<T, U> paramTypeFilter, Box paramBox, LazyIterationConsumer<U> paramLazyIterationConsumer);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\EntityLookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */