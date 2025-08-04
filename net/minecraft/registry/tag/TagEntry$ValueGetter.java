package net.minecraft.registry.tag;

import java.util.Collection;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public interface ValueGetter<T> {
  @Nullable
  T direct(Identifier paramIdentifier, boolean paramBoolean);
  
  @Nullable
  Collection<T> tag(Identifier paramIdentifier);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagEntry$ValueGetter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */