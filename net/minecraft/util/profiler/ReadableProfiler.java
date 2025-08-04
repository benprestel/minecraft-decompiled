package net.minecraft.util.profiler;

import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.Nullable;

public interface ReadableProfiler extends Profiler {
  ProfileResult getResult();
  
  @Nullable
  ProfilerSystem.LocatedInfo getInfo(String paramString);
  
  Set<Pair<String, SampleType>> getSampleTargets();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ReadableProfiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */