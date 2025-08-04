package net.minecraft.world.timer;

import com.mojang.serialization.MapCodec;

public interface TimerCallback<T> {
  void call(T paramT, Timer<T> paramTimer, long paramLong);
  
  MapCodec<? extends TimerCallback<T>> getCodec();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\timer\TimerCallback.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */