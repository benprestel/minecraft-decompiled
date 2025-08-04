/*    */ package net.minecraft.nbt.scanner;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.nbt.NbtType;
/*    */ 
/*    */ public final class NbtTreeNode
/*    */   extends Record {
/*    */   private final int depth;
/*    */   
/*    */   private NbtTreeNode(int depth) {
/* 12 */     this(depth, new HashMap<>(), new HashMap<>());
/*    */   }
/*    */ 
/*    */   
/*    */   private final Map<String, NbtType<?>> selectedFields;
/*    */   
/*    */   private final Map<String, NbtTreeNode> fieldsToRecurse;
/*    */   
/*    */   public static NbtTreeNode createRoot() {
/* 21 */     return new NbtTreeNode(1);
/*    */   }
/*    */   
/*    */   public void add(NbtScanQuery query) {
/* 25 */     if (this.depth <= query.path().size()) {
/* 26 */       ((NbtTreeNode)this.fieldsToRecurse.computeIfAbsent(query.path().get(this.depth - 1), path -> new NbtTreeNode(this.depth + 1))).add(query);
/*    */     } else {
/* 28 */       this.selectedFields.put(query.key(), query.type());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isTypeEqual(NbtType<?> type, String key) {
/* 36 */     return type.equals(selectedFields().get(key));
/*    */   }
/*    */   
/*    */   public NbtTreeNode(int i, Map<String, NbtType<?>> map, Map<String, NbtTreeNode> map2) {
/*    */     this.depth = i;
/*    */     this.selectedFields = map;
/*    */     this.fieldsToRecurse = map2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/nbt/scanner/NbtTreeNode;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/nbt/scanner/NbtTreeNode;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/scanner/NbtTreeNode;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/nbt/scanner/NbtTreeNode;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/scanner/NbtTreeNode;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/nbt/scanner/NbtTreeNode;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int depth() {
/*    */     return this.depth;
/*    */   }
/*    */   
/*    */   public Map<String, NbtType<?>> selectedFields() {
/*    */     return this.selectedFields;
/*    */   }
/*    */   
/*    */   public Map<String, NbtTreeNode> fieldsToRecurse() {
/*    */     return this.fieldsToRecurse;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\scanner\NbtTreeNode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */