/*    */ package net.minecraft.world.storage;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import it.unimi.dsi.fastutil.ints.IntCollection;
/*    */ import it.unimi.dsi.fastutil.ints.IntSet;
/*    */ import java.util.BitSet;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ public class SectorMap {
/*    */   private final BitSet bitSet = new BitSet();
/*    */   
/*    */   public void allocate(int start, int size) {
/* 13 */     this.bitSet.set(start, start + size);
/*    */   }
/*    */   
/*    */   public void free(int start, int size) {
/* 17 */     this.bitSet.clear(start, start + size);
/*    */   }
/*    */   
/*    */   public int allocate(int size) {
/* 21 */     int i = 0;
/*    */     
/*    */     while (true) {
/* 24 */       int j = this.bitSet.nextClearBit(i);
/* 25 */       int k = this.bitSet.nextSetBit(j);
/* 26 */       if (k == -1 || k - j >= size) {
/* 27 */         allocate(j, size);
/* 28 */         return j;
/*    */       } 
/*    */       
/* 31 */       i = k;
/*    */     } 
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   public IntSet getAllocatedBits() {
/* 37 */     return this.bitSet.stream().<IntSet>collect(it.unimi.dsi.fastutil.ints.IntArraySet::new, IntCollection::add, IntCollection::addAll);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\SectorMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */