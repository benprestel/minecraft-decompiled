/*    */ package net.minecraft.resource.fs;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import java.util.Map;
/*    */ 
/*    */ interface ResourceFile {
/*    */   public static final ResourceFile EMPTY = new ResourceFile() {
/*    */       public String toString() {
/*  9 */         return "empty";
/*    */       }
/*    */     };
/*    */   
/*    */   public static final ResourceFile RELATIVE = new ResourceFile() {
/* 14 */       public String toString() { return "relative"; } }; public static final class Directory extends Record implements ResourceFile { private final Map<String, ResourcePath> children; public Directory(Map<String, ResourcePath> map) { this.children = map; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/fs/ResourceFile$Directory;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #14	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 14 */       //   0	7	0	this	Lnet/minecraft/resource/fs/ResourceFile$Directory; } public Map<String, ResourcePath> children() { return this.children; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/fs/ResourceFile$Directory;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #14	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/resource/fs/ResourceFile$Directory; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/fs/ResourceFile$Directory;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #14	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/resource/fs/ResourceFile$Directory;
/* 14 */       //   0	8	1	object	Ljava/lang/Object; } } public static final class File extends Record implements ResourceFile { private final Path contents; public File(Path path) { this.contents = path; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/resource/fs/ResourceFile$File;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #14	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/resource/fs/ResourceFile$File; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/fs/ResourceFile$File;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #14	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/resource/fs/ResourceFile$File; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/resource/fs/ResourceFile$File;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #14	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/resource/fs/ResourceFile$File;
/* 14 */       //   0	8	1	object	Ljava/lang/Object; } public Path contents() { return this.contents; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\fs\ResourceFile.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */