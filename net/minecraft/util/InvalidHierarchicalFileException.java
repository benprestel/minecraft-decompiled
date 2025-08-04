/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.io.IOException;
/*    */ import java.util.List;
/*    */ import org.apache.commons.lang3.StringUtils;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InvalidHierarchicalFileException
/*    */   extends IOException
/*    */ {
/*    */   private final List<File> invalidFiles;
/*    */   private final String message;
/*    */   
/*    */   public InvalidHierarchicalFileException(String message) {
/* 19 */     this.invalidFiles = Lists.newArrayList(); this.invalidFiles.add(new File());
/* 20 */     this.message = message;
/*    */   }
/*    */   
/*    */   public InvalidHierarchicalFileException(String message, Throwable cause) {
/* 24 */     super(cause); this.invalidFiles = Lists.newArrayList();
/* 25 */     this.invalidFiles.add(new File());
/* 26 */     this.message = message;
/*    */   }
/*    */   
/*    */   public void addInvalidKey(String key) {
/* 30 */     ((File)this.invalidFiles.get(0)).addKey(key);
/*    */   }
/*    */   
/*    */   public void addInvalidFile(String fileName) {
/* 34 */     ((File)this.invalidFiles.get(0)).name = fileName;
/* 35 */     this.invalidFiles.add(0, new File());
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 39 */     return "Invalid " + String.valueOf(this.invalidFiles.get(this.invalidFiles.size() - 1)) + ": " + this.message;
/*    */   }
/*    */   
/*    */   public static InvalidHierarchicalFileException wrap(Exception cause) {
/* 43 */     if (cause instanceof InvalidHierarchicalFileException) {
/* 44 */       return (InvalidHierarchicalFileException)cause;
/*    */     }
/* 46 */     String string = cause.getMessage();
/* 47 */     if (cause instanceof java.io.FileNotFoundException) {
/* 48 */       string = "File not found";
/*    */     }
/*    */     
/* 51 */     return new InvalidHierarchicalFileException(string, cause);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static class File
/*    */   {
/*    */     @Nullable
/*    */     String name;
/*    */     
/* 61 */     private final List<String> keys = Lists.newArrayList();
/*    */     
/*    */     void addKey(String key) {
/* 64 */       this.keys.add(0, key);
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public String getName() {
/* 69 */       return this.name;
/*    */     }
/*    */     
/*    */     public String joinKeys() {
/* 73 */       return StringUtils.join(this.keys, "->");
/*    */     }
/*    */     
/*    */     public String toString() {
/* 77 */       if (this.name != null) {
/* 78 */         return this.keys.isEmpty() ? this.name : (this.name + " " + this.name);
/*    */       }
/* 80 */       if (this.keys.isEmpty()) return "(Unknown file)";  return "(Unknown file) " + joinKeys();
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\InvalidHierarchicalFileException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */