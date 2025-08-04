package net.minecraft.component.type;

import java.util.List;
import net.minecraft.text.RawFilteredPair;

public interface BookContent<T, C> {
  List<RawFilteredPair<T>> pages();
  
  C withPages(List<RawFilteredPair<T>> paramList);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BookContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */