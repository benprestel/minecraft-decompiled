/*    */ package net.minecraft.nbt.scanner;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.nbt.NbtType;
/*    */ 
/*    */ public final class NbtScanQuery extends Record {
/*    */   private final List<String> path;
/*    */   private final NbtType<?> type;
/*    */   private final String key;
/*    */   
/*    */   public NbtScanQuery(NbtType<?> type, String key) {
/* 12 */     this(List.of(), type, key);
/*    */   }
/*    */   
/*    */   public NbtScanQuery(String path, NbtType<?> type, String key) {
/* 16 */     this(List.of(path), type, key);
/*    */   }
/*    */   
/*    */   public NbtScanQuery(String path1, String path2, NbtType<?> type, String key) {
/* 20 */     this(List.of(path1, path2), type, key);
/*    */   }
/*    */   
/*    */   public NbtScanQuery(List<String> list, NbtType<?> nbtType, String string) {
/*    */     this.path = list;
/*    */     this.type = nbtType;
/*    */     this.key = string;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/nbt/scanner/NbtScanQuery;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/nbt/scanner/NbtScanQuery;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/scanner/NbtScanQuery;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/nbt/scanner/NbtScanQuery;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/scanner/NbtScanQuery;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/nbt/scanner/NbtScanQuery;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<String> path() {
/*    */     return this.path;
/*    */   }
/*    */   
/*    */   public NbtType<?> type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public String key() {
/*    */     return this.key;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\scanner\NbtScanQuery.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */