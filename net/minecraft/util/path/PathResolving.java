/*    */ package net.minecraft.util.path;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.IOException;
/*    */ import java.net.URI;
/*    */ import java.nio.file.FileSystemAlreadyExistsException;
/*    */ import java.nio.file.FileSystemNotFoundException;
/*    */ import java.nio.file.FileSystems;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.Paths;
/*    */ import java.util.Collections;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class PathResolving {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public static Path toPath(URI uri) throws IOException {
/*    */     
/* 19 */     try { return Paths.get(uri); }
/* 20 */     catch (FileSystemNotFoundException fileSystemNotFoundException) {  }
/* 21 */     catch (Throwable throwable)
/* 22 */     { LOGGER.warn("Unable to get path for: {}", uri, throwable); }
/*    */ 
/*    */     
/*    */     try {
/* 26 */       FileSystems.newFileSystem(uri, Collections.emptyMap());
/* 27 */     } catch (FileSystemAlreadyExistsException fileSystemAlreadyExistsException) {}
/*    */ 
/*    */     
/* 30 */     return Paths.get(uri);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\PathResolving.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */