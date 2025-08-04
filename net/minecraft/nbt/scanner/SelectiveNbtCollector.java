/*    */ package net.minecraft.nbt.scanner;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.ArrayDeque;
/*    */ import java.util.Deque;
/*    */ import java.util.Set;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SelectiveNbtCollector
/*    */   extends NbtCollector
/*    */ {
/*    */   private int queriesLeft;
/*    */   private final Set<NbtType<?>> allPossibleTypes;
/*    */   private final Deque<NbtTreeNode> selectionStack;
/*    */   
/*    */   public SelectiveNbtCollector(NbtScanQuery... queries) {
/* 23 */     this.selectionStack = new ArrayDeque<>(); this.queriesLeft = queries.length;
/* 24 */     ImmutableSet.Builder<NbtType<?>> builder = ImmutableSet.builder();
/* 25 */     NbtTreeNode nbtTreeNode = NbtTreeNode.createRoot();
/*    */     
/* 27 */     for (NbtScanQuery nbtScanQuery : queries) {
/* 28 */       nbtTreeNode.add(nbtScanQuery);
/* 29 */       builder.add(nbtScanQuery.type());
/*    */     } 
/*    */     
/* 32 */     this.selectionStack.push(nbtTreeNode);
/* 33 */     builder.add(NbtCompound.TYPE);
/* 34 */     this.allPossibleTypes = (Set<NbtType<?>>)builder.build();
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result start(NbtType<?> rootType) {
/* 39 */     return (rootType != NbtCompound.TYPE) ? NbtScanner.Result.HALT : super.start(rootType);
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.NestedResult visitSubNbtType(NbtType<?> type) {
/* 44 */     NbtTreeNode nbtTreeNode = this.selectionStack.element();
/* 45 */     if (getDepth() > nbtTreeNode.depth())
/* 46 */       return super.visitSubNbtType(type); 
/* 47 */     if (this.queriesLeft <= 0) {
/* 48 */       return NbtScanner.NestedResult.BREAK;
/*    */     }
/* 50 */     return !this.allPossibleTypes.contains(type) ? NbtScanner.NestedResult.SKIP : super.visitSubNbtType(type);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public NbtScanner.NestedResult startSubNbt(NbtType<?> type, String key) {
/* 56 */     NbtTreeNode nbtTreeNode = this.selectionStack.element();
/* 57 */     if (getDepth() > nbtTreeNode.depth())
/* 58 */       return super.startSubNbt(type, key); 
/* 59 */     if (nbtTreeNode.selectedFields().remove(key, type)) {
/* 60 */       this.queriesLeft--;
/* 61 */       return super.startSubNbt(type, key);
/*    */     } 
/* 63 */     if (type == NbtCompound.TYPE) {
/* 64 */       NbtTreeNode nbtTreeNode2 = nbtTreeNode.fieldsToRecurse().get(key);
/* 65 */       if (nbtTreeNode2 != null) {
/* 66 */         this.selectionStack.push(nbtTreeNode2);
/* 67 */         return super.startSubNbt(type, key);
/*    */       } 
/*    */     } 
/*    */     
/* 71 */     return NbtScanner.NestedResult.SKIP;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public NbtScanner.Result endNested() {
/* 77 */     if (getDepth() == ((NbtTreeNode)this.selectionStack.element()).depth()) {
/* 78 */       this.selectionStack.pop();
/*    */     }
/*    */     
/* 81 */     return super.endNested();
/*    */   }
/*    */   
/*    */   public int getQueriesLeft() {
/* 85 */     return this.queriesLeft;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\scanner\SelectiveNbtCollector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */