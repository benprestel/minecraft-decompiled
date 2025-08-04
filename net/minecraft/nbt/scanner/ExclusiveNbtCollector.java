/*    */ package net.minecraft.nbt.scanner;
/*    */ 
/*    */ import java.util.ArrayDeque;
/*    */ import java.util.Deque;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExclusiveNbtCollector
/*    */   extends NbtCollector
/*    */ {
/* 18 */   private final Deque<NbtTreeNode> treeStack = new ArrayDeque<>(); public ExclusiveNbtCollector(NbtScanQuery... excludedQueries) { NbtTreeNode nbtTreeNode = NbtTreeNode.createRoot();
/*    */     
/* 20 */     for (NbtScanQuery nbtScanQuery : excludedQueries) {
/* 21 */       nbtTreeNode.add(nbtScanQuery);
/*    */     }
/*    */     
/* 24 */     this.treeStack.push(nbtTreeNode); }
/*    */ 
/*    */ 
/*    */   
/*    */   public NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) {
/* 29 */     NbtTreeNode nbtTreeNode = this.treeStack.element();
/* 30 */     if (nbtTreeNode.isTypeEqual(type, key)) {
/* 31 */       return NbtScanner.NestedResult.SKIP;
/*    */     }
/* 33 */     if (type == NbtCompound.TYPE) {
/* 34 */       NbtTreeNode nbtTreeNode2 = nbtTreeNode.fieldsToRecurse().get(key);
/* 35 */       if (nbtTreeNode2 != null) {
/* 36 */         this.treeStack.push(nbtTreeNode2);
/*    */       }
/*    */     } 
/*    */     
/* 40 */     return super.startSubNbt(type, key);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public NbtScanner.Result endNested() {
/* 46 */     if (getDepth() == ((NbtTreeNode)this.treeStack.element()).depth()) {
/* 47 */       this.treeStack.pop();
/*    */     }
/*    */     
/* 50 */     return super.endNested();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\scanner\ExclusiveNbtCollector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */