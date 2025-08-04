package net.minecraft.block;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.util.StringIdentifiable;

public interface SkullType extends StringIdentifiable {
  public static final Map<String, SkullType> TYPES = (Map<String, SkullType>)new Object2ObjectArrayMap();
  
  public static final Codec<SkullType> CODEC = Codec.stringResolver(StringIdentifiable::asString, TYPES::get);
  
  static {
    Objects.requireNonNull(TYPES);
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SkullBlock$SkullType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */