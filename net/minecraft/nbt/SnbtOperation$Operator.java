package net.minecraft.nbt;

import com.mojang.brigadier.StringReader;
import com.mojang.serialization.DynamicOps;
import java.util.List;
import net.minecraft.util.packrat.ParsingState;
import org.jetbrains.annotations.Nullable;

public interface Operator {
  @Nullable
  <T> T apply(DynamicOps<T> paramDynamicOps, List<T> paramList, ParsingState<StringReader> paramParsingState);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\SnbtOperation$Operator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */