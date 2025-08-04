package net.minecraft.util.logging;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Path;
import org.jetbrains.annotations.Nullable;

public interface LogFile {
  Path path();
  
  LogFileCompressor.LogId id();
  
  @Nullable
  Reader getReader() throws IOException;
  
  LogFileCompressor.Compressed compress() throws IOException;
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\LogFileCompressor$LogFile.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */