package net.minecraft.screen;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.sync.TrackedSlot;

public interface ScreenHandlerSyncHandler {
  void updateState(ScreenHandler paramScreenHandler, List<ItemStack> paramList, ItemStack paramItemStack, int[] paramArrayOfint);
  
  void updateSlot(ScreenHandler paramScreenHandler, int paramInt, ItemStack paramItemStack);
  
  void updateCursorStack(ScreenHandler paramScreenHandler, ItemStack paramItemStack);
  
  void updateProperty(ScreenHandler paramScreenHandler, int paramInt1, int paramInt2);
  
  TrackedSlot createTrackedSlot();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ScreenHandlerSyncHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */