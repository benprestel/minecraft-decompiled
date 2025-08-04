/*    */ package net.minecraft.resource.fs;
/*    */ 
/*    */ import java.nio.file.attribute.BasicFileAttributes;
/*    */ import java.nio.file.attribute.FileTime;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ abstract class ResourceFileAttributes implements BasicFileAttributes {
/*    */   private static final FileTime EPOCH = FileTime.fromMillis(0L);
/*    */   
/*    */   public FileTime lastModifiedTime() {
/* 11 */     return EPOCH;
/*    */   }
/*    */   
/*    */   public FileTime lastAccessTime() {
/* 15 */     return EPOCH;
/*    */   }
/*    */   
/*    */   public FileTime creationTime() {
/* 19 */     return EPOCH;
/*    */   }
/*    */   
/*    */   public boolean isSymbolicLink() {
/* 23 */     return false;
/*    */   }
/*    */   
/*    */   public boolean isOther() {
/* 27 */     return false;
/*    */   }
/*    */   
/*    */   public long size() {
/* 31 */     return 0L;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Object fileKey() {
/* 36 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\fs\ResourceFileAttributes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */