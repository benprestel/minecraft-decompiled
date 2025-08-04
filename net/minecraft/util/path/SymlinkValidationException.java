/*    */ package net.minecraft.util.path;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import java.util.List;
/*    */ import java.util.stream.Collectors;
/*    */ 
/*    */ public class SymlinkValidationException extends Exception {
/*    */   private final Path path;
/*    */   private final List<SymlinkEntry> symlinks;
/*    */   
/*    */   public SymlinkValidationException(Path path, List<SymlinkEntry> symlinks) {
/* 12 */     this.path = path;
/* 13 */     this.symlinks = symlinks;
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 17 */     return getMessage(this.path, this.symlinks);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getMessage(Path path, List<SymlinkEntry> symlinks) {
/* 24 */     return "Failed to validate '" + String.valueOf(path) + "'. Found forbidden symlinks: " + (String)symlinks.stream().map(symlink -> String.valueOf(symlink.link()) + "->" + String.valueOf(symlink.link())).collect(Collectors.joining(", "));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\SymlinkValidationException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */