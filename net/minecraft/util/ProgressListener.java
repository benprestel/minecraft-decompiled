package net.minecraft.util;

import net.minecraft.text.Text;

public interface ProgressListener {
  void setTitle(Text paramText);
  
  void setTitleAndTask(Text paramText);
  
  void setTask(Text paramText);
  
  void progressStagePercentage(int paramInt);
  
  void setDone();
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ProgressListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */