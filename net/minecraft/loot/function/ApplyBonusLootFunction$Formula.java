package net.minecraft.loot.function;

import net.minecraft.util.math.random.Random;

interface Formula {
  int getValue(Random paramRandom, int paramInt1, int paramInt2);
  
  ApplyBonusLootFunction.Type getType();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ApplyBonusLootFunction$Formula.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */