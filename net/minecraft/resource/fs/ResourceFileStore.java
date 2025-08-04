/*    */ package net.minecraft.resource.fs;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.nio.file.FileStore;
/*    */ import java.nio.file.attribute.BasicFileAttributeView;
/*    */ import java.nio.file.attribute.FileAttributeView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ class ResourceFileStore
/*    */   extends FileStore {
/*    */   private final String name;
/*    */   
/*    */   public ResourceFileStore(String name) {
/* 14 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String name() {
/* 18 */     return this.name;
/*    */   }
/*    */   
/*    */   public String type() {
/* 22 */     return "index";
/*    */   }
/*    */   
/*    */   public boolean isReadOnly() {
/* 26 */     return true;
/*    */   }
/*    */   
/*    */   public long getTotalSpace() {
/* 30 */     return 0L;
/*    */   }
/*    */   
/*    */   public long getUsableSpace() {
/* 34 */     return 0L;
/*    */   }
/*    */   
/*    */   public long getUnallocatedSpace() {
/* 38 */     return 0L;
/*    */   }
/*    */   
/*    */   public boolean supportsFileAttributeView(Class<? extends FileAttributeView> type) {
/* 42 */     return (type == BasicFileAttributeView.class);
/*    */   }
/*    */   
/*    */   public boolean supportsFileAttributeView(String name) {
/* 46 */     return "basic".equals(name);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public <V extends java.nio.file.attribute.FileStoreAttributeView> V getFileStoreAttributeView(Class<V> type) {
/* 51 */     return null;
/*    */   }
/*    */   
/*    */   public Object getAttribute(String attribute) throws IOException {
/* 55 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\fs\ResourceFileStore.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */