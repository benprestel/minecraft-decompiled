/*     */ package net.minecraft.util.path;
/*     */ 
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.FileAlreadyExistsException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.InvalidPathException;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.SharedConstants;
/*     */ import org.apache.commons.io.FilenameUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PathUtil
/*     */ {
/*     */   private static final Pattern FILE_NAME_WITH_COUNT = Pattern.compile("(<name>.*) \\((<count>\\d*)\\)", 66);
/*     */   private static final int MAX_NAME_LENGTH = 255;
/*     */   private static final Pattern RESERVED_WINDOWS_NAMES = Pattern.compile(".*\\.|(?:COM|CLOCK\\$|CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(?:\\..*)?", 2);
/*     */   private static final Pattern VALID_FILE_NAME = Pattern.compile("[-._a-z0-9]+");
/*     */   
/*     */   public static String replaceInvalidChars(String fileName) {
/*  30 */     for (char c : SharedConstants.INVALID_CHARS_LEVEL_NAME) {
/*  31 */       fileName = fileName.replace(c, '_');
/*     */     }
/*     */     
/*  34 */     return fileName.replaceAll("[./\"]", "_");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getNextUniqueName(Path path, String name, String extension) throws IOException {
/*  50 */     name = replaceInvalidChars(name);
/*  51 */     if (!isNotReservedWindowsName(name)) {
/*  52 */       name = "_" + name + "_";
/*     */     }
/*     */     
/*  55 */     Matcher matcher = FILE_NAME_WITH_COUNT.matcher(name);
/*  56 */     int i = 0;
/*  57 */     if (matcher.matches()) {
/*  58 */       name = matcher.group("name");
/*  59 */       i = Integer.parseInt(matcher.group("count"));
/*     */     } 
/*     */     
/*  62 */     if (name.length() > 255 - extension.length()) {
/*  63 */       name = name.substring(0, 255 - extension.length());
/*     */     }
/*     */     
/*     */     while (true) {
/*  67 */       String string = name;
/*  68 */       if (i != 0) {
/*  69 */         String string2 = " (" + i + ")";
/*  70 */         int j = 255 - string2.length();
/*  71 */         if (string.length() > j) {
/*  72 */           string = string.substring(0, j);
/*     */         }
/*     */         
/*  75 */         string = string + string;
/*     */       } 
/*     */       
/*  78 */       string = string + string;
/*  79 */       Path path2 = path.resolve(string);
/*     */       
/*     */       try {
/*  82 */         Path path3 = Files.createDirectory(path2, (FileAttribute<?>[])new FileAttribute[0]);
/*  83 */         Files.deleteIfExists(path3);
/*  84 */         return path.relativize(path3).toString();
/*  85 */       } catch (FileAlreadyExistsException fileAlreadyExistsException) {
/*  86 */         i++;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isNormal(Path path) {
/*  95 */     Path path2 = path.normalize();
/*  96 */     return path2.equals(path);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isAllowedName(Path path) {
/* 107 */     for (Path path2 : path) {
/* 108 */       if (!isNotReservedWindowsName(path2.toString())) {
/* 109 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 113 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean isNotReservedWindowsName(String path) {
/* 117 */     return !RESERVED_WINDOWS_NAMES.matcher(path).matches();
/*     */   }
/*     */   
/*     */   public static Path getResourcePath(Path path, String resourceName, String extension) {
/* 121 */     String string = resourceName + resourceName;
/* 122 */     Path path2 = Paths.get(string, new String[0]);
/* 123 */     if (path2.endsWith(extension)) {
/* 124 */       throw new InvalidPathException(string, "empty resource name");
/*     */     }
/* 126 */     return path.resolve(path2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getPosixFullPath(String path) {
/* 135 */     return FilenameUtils.getFullPath(path).replace(File.separator, "/");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String normalizeToPosix(String path) {
/* 143 */     return FilenameUtils.normalize(path).replace(File.separator, "/");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DataResult<List<String>> split(String path) {
/* 153 */     int i = path.indexOf('/');
/* 154 */     if (i == -1) {
/* 155 */       switch (path) { case "": case ".": case "..":  }  return 
/*     */         
/* 157 */         !isFileNameValid(path) ? DataResult.error(() -> "Invalid path '" + string + "'") : DataResult.success(List.of(path));
/*     */     } 
/*     */     
/* 160 */     List<String> list = new ArrayList<>();
/* 161 */     int j = 0;
/* 162 */     boolean bl = false;
/*     */     
/*     */     while (true) {
/* 165 */       String string = path.substring(j, i);
/* 166 */       switch (string) {
/*     */         case "":
/*     */         case ".":
/*     */         case "..":
/* 170 */           return DataResult.error(() -> "Invalid segment '" + string + "' in path '" + string2 + "'");
/*     */       } 
/*     */       
/* 173 */       if (!isFileNameValid(string)) {
/* 174 */         return DataResult.error(() -> "Invalid segment '" + string + "' in path '" + string2 + "'");
/*     */       }
/*     */       
/* 177 */       list.add(string);
/* 178 */       if (bl) {
/* 179 */         return DataResult.success(list);
/*     */       }
/*     */       
/* 182 */       j = i + 1;
/* 183 */       i = path.indexOf('/', j);
/* 184 */       if (i == -1) {
/* 185 */         i = path.length();
/* 186 */         bl = true;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Path getPath(Path root, List<String> paths) {
/* 198 */     int i = paths.size();
/*     */     
/* 200 */     switch (i) { case 0:
/*     */       
/*     */       case 1:
/*     */        }
/* 204 */      String[] strings = new String[i - 1];
/*     */     
/* 206 */     for (int j = 1; j < i; j++) {
/* 207 */       strings[j - 1] = paths.get(j);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isFileNameValid(String name) {
/* 222 */     return VALID_FILE_NAME.matcher(name).matches();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validatePath(String... paths) {
/* 232 */     if (paths.length == 0) {
/* 233 */       throw new IllegalArgumentException("Path must have at least one element");
/*     */     }
/* 235 */     for (String string : paths) {
/* 236 */       if (string.equals("..") || string.equals(".") || !isFileNameValid(string)) {
/* 237 */         throw new IllegalArgumentException("Illegal segment " + string + " in path " + Arrays.toString(paths));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void createDirectories(Path path) throws IOException {
/* 247 */     Files.createDirectories(Files.exists(path, new java.nio.file.LinkOption[0]) ? path.toRealPath(new java.nio.file.LinkOption[0]) : path, (FileAttribute<?>[])new FileAttribute[0]);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\PathUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */