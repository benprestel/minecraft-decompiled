/*    */ package net.minecraft.util.path;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.DirectoryNotEmptyException;
/*    */ import java.nio.file.FileVisitResult;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.NoSuchFileException;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.SimpleFileVisitor;
/*    */ import java.nio.file.attribute.BasicFileAttributes;
/*    */ import java.nio.file.attribute.FileTime;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collections;
/*    */ import java.util.Comparator;
/*    */ import java.util.HashSet;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class CacheFiles
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public static void clear(Path directory, int maxRetained) {
/*    */     try {
/* 28 */       List<CacheFile> list = findCacheFiles(directory);
/* 29 */       int i = list.size() - maxRetained;
/* 30 */       if (i <= 0) {
/*    */         return;
/*    */       }
/*    */       
/* 34 */       list.sort(CacheFile.COMPARATOR);
/* 35 */       List<CacheEntry> list2 = toCacheEntries(list);
/* 36 */       Collections.reverse(list2);
/* 37 */       list2.sort(CacheEntry.COMPARATOR);
/* 38 */       Set<Path> set = new HashSet<>();
/*    */       
/* 40 */       for (int j = 0; j < i; j++) {
/* 41 */         CacheEntry cacheEntry = list2.get(j);
/* 42 */         Path path = cacheEntry.path;
/*    */         
/*    */         try {
/* 45 */           Files.delete(path);
/* 46 */           if (cacheEntry.removalPriority == 0) {
/* 47 */             set.add(path.getParent());
/*    */           }
/* 49 */         } catch (IOException iOException) {
/* 50 */           LOGGER.warn("Failed to delete cache file {}", path, iOException);
/*    */         } 
/*    */       } 
/*    */       
/* 54 */       set.remove(directory);
/*    */       
/* 56 */       for (Path path2 : set) {
/*    */         
/* 58 */         try { Files.delete(path2); }
/* 59 */         catch (DirectoryNotEmptyException directoryNotEmptyException) {  }
/* 60 */         catch (IOException iOException2)
/* 61 */         { LOGGER.warn("Failed to delete empty(?) cache directory {}", path2, iOException2); }
/*    */       
/*    */       } 
/* 64 */     } catch (IOException|java.io.UncheckedIOException exception) {
/* 65 */       LOGGER.error("Failed to vacuum cache dir {}", directory, exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static List<CacheFile> findCacheFiles(Path directory) throws IOException {
/*    */     try {
/* 71 */       List<CacheFile> list = new ArrayList<>();
/* 72 */       Files.walkFileTree(directory, new SimpleFileVisitor<Path>(directory, list) {
/*    */             public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
/* 74 */               if (basicFileAttributes.isRegularFile() && !path.getParent().equals(this.field_47675)) {
/* 75 */                 FileTime fileTime = basicFileAttributes.lastModifiedTime();
/* 76 */                 this.field_47676.add(new CacheFiles.CacheFile(path, fileTime));
/*    */               } 
/*    */               
/* 79 */               return FileVisitResult.CONTINUE;
/*    */             }
/*    */           });
/* 82 */       return list;
/* 83 */     } catch (NoSuchFileException noSuchFileException) {
/* 84 */       return List.of();
/*    */     } 
/*    */   }
/*    */   
/*    */   private static List<CacheEntry> toCacheEntries(List<CacheFile> files) {
/* 89 */     List<CacheEntry> list = new ArrayList<>();
/* 90 */     Object2IntOpenHashMap<Path> object2IntOpenHashMap = new Object2IntOpenHashMap();
/*    */     
/* 92 */     for (CacheFile cacheFile : files) {
/* 93 */       int i = object2IntOpenHashMap.addTo(cacheFile.path.getParent(), 1);
/* 94 */       list.add(new CacheEntry(cacheFile.path, i));
/*    */     } 
/*    */     
/* 97 */     return list;
/*    */   }
/*    */   
/*    */   private static final class CacheFile extends Record {
/*    */     final Path path;
/*    */     private final FileTime modifiedTime;
/*    */     public static final Comparator<CacheFile> COMPARATOR = Comparator.<CacheFile, Comparable>comparing(CacheFile::modifiedTime).reversed();
/*    */     
/*    */     CacheFile(Path path, FileTime fileTime) {
/*    */       this.path = path;
/*    */       this.modifiedTime = fileTime;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/path/CacheFiles$CacheFile;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/path/CacheFiles$CacheFile;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/path/CacheFiles$CacheFile;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/path/CacheFiles$CacheFile;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/path/CacheFiles$CacheFile;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/path/CacheFiles$CacheFile;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Path path() {
/*    */       return this.path;
/*    */     }
/*    */     
/*    */     public FileTime modifiedTime() {
/*    */       return this.modifiedTime;
/*    */     }
/*    */   }
/*    */   
/*    */   private static final class CacheEntry extends Record {
/*    */     final Path path;
/*    */     final int removalPriority;
/*    */     public static final Comparator<CacheEntry> COMPARATOR = Comparator.<CacheEntry, Comparable>comparing(CacheEntry::removalPriority).reversed();
/*    */     
/*    */     CacheEntry(Path path, int i) {
/*    */       this.path = path;
/*    */       this.removalPriority = i;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/path/CacheFiles$CacheEntry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/path/CacheFiles$CacheEntry;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/path/CacheFiles$CacheEntry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/path/CacheFiles$CacheEntry;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/path/CacheFiles$CacheEntry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/path/CacheFiles$CacheEntry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Path path() {
/*    */       return this.path;
/*    */     }
/*    */     
/*    */     public int removalPriority() {
/*    */       return this.removalPriority;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\CacheFiles.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */