/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.List;
/*    */ import org.apache.commons.lang3.StringUtils;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class File
/*    */ {
/*    */   @Nullable
/*    */   String name;
/* 61 */   private final List<String> keys = Lists.newArrayList();
/*    */   
/*    */   void addKey(String key) {
/* 64 */     this.keys.add(0, key);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String getName() {
/* 69 */     return this.name;
/*    */   }
/*    */   
/*    */   public String joinKeys() {
/* 73 */     return StringUtils.join(this.keys, "->");
/*    */   }
/*    */   
/*    */   public String toString() {
/* 77 */     if (this.name != null) {
/* 78 */       return this.keys.isEmpty() ? this.name : (this.name + " " + this.name);
/*    */     }
/* 80 */     if (this.keys.isEmpty()) return "(Unknown file)";  return "(Unknown file) " + joinKeys();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\InvalidHierarchicalFileException$File.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */