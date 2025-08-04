package net.minecraft.loot.entry;

import java.util.List;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.function.LootFunction;

@FunctionalInterface
public interface Factory {
  LeafEntry build(int paramInt1, int paramInt2, List<LootCondition> paramList, List<LootFunction> paramList1);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\LeafEntry$Factory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */