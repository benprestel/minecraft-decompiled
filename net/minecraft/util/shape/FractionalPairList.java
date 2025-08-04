/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import com.google.common.math.IntMath;
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ 
/*    */ public final class FractionalPairList implements PairList {
/*    */   private final FractionalDoubleList mergedList;
/*    */   private final int firstSectionCount;
/*    */   private final int gcd;
/*    */   
/*    */   FractionalPairList(int i, int j) {
/* 12 */     this.mergedList = new FractionalDoubleList((int)VoxelShapes.lcm(i, j));
/* 13 */     int k = IntMath.gcd(i, j);
/* 14 */     this.firstSectionCount = i / k;
/* 15 */     this.gcd = j / k;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean forEachPair(PairList.Consumer predicate) {
/* 20 */     int i = this.mergedList.size() - 1;
/*    */     
/* 22 */     for (int j = 0; j < i; j++) {
/* 23 */       if (!predicate.merge(j / this.gcd, j / this.firstSectionCount, j)) {
/* 24 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 28 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 33 */     return this.mergedList.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public DoubleList getPairs() {
/* 38 */     return (DoubleList)this.mergedList;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\FractionalPairList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */