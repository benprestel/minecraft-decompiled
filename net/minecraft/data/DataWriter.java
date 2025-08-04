package net.minecraft.data;

import com.google.common.hash.HashCode;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.util.path.PathUtil;

public interface DataWriter {
  public static final DataWriter UNCACHED;
  
  void write(Path paramPath, byte[] paramArrayOfbyte, HashCode paramHashCode) throws IOException;
  
  static {
    UNCACHED = ((path, data, hashCode) -> {
        PathUtil.createDirectories(path.getParent());
        Files.write(path, data, new java.nio.file.OpenOption[0]);
      });
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DataWriter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */