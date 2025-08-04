/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.AbstractDoubleList;
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ 
/*    */ public class DisjointPairList extends AbstractDoubleList implements PairList {
/*    */   private final DoubleList first;
/*    */   private final DoubleList second;
/*    */   private final boolean inverted;
/*    */   
/*    */   protected DisjointPairList(DoubleList first, DoubleList second, boolean inverted) {
/* 12 */     this.first = first;
/* 13 */     this.second = second;
/* 14 */     this.inverted = inverted;
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 19 */     return this.first.size() + this.second.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean forEachPair(PairList.Consumer predicate) {
/* 24 */     return this.inverted ? iterateSections((x, y, index) -> consumer.merge(y, x, index)) : iterateSections(predicate);
/*    */   }
/*    */   
/*    */   private boolean iterateSections(PairList.Consumer predicate) {
/* 28 */     int i = this.first.size();
/*    */     int j;
/* 30 */     for (j = 0; j < i; j++) {
/* 31 */       if (!predicate.merge(j, -1, j)) {
/* 32 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 36 */     j = this.second.size() - 1;
/*    */     
/* 38 */     for (int k = 0; k < j; k++) {
/* 39 */       if (!predicate.merge(i - 1, k, i + k)) {
/* 40 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 44 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public double getDouble(int position) {
/* 49 */     return (position < this.first.size()) ? this.first.getDouble(position) : this.second.getDouble(position - this.first.size());
/*    */   }
/*    */ 
/*    */   
/*    */   public DoubleList getPairs() {
/* 54 */     return (DoubleList)this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\DisjointPairList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */