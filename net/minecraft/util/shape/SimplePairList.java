/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleLists;
/*    */ 
/*    */ public class SimplePairList implements PairList {
/*    */   private static final DoubleList ZERO = DoubleLists.unmodifiable((DoubleList)DoubleArrayList.wrap(new double[] { 0.0D }));
/*    */   private final double[] valueIndices;
/*    */   private final int[] minValues;
/*    */   private final int[] maxValues;
/*    */   private final int size;
/*    */   
/*    */   public SimplePairList(DoubleList first, DoubleList second, boolean includeFirstOnly, boolean includeSecondOnly) {
/* 15 */     double d = Double.NaN;
/* 16 */     int i = first.size();
/* 17 */     int j = second.size();
/* 18 */     int k = i + j;
/* 19 */     this.valueIndices = new double[k];
/* 20 */     this.minValues = new int[k];
/* 21 */     this.maxValues = new int[k];
/* 22 */     boolean bl = !includeFirstOnly;
/* 23 */     boolean bl2 = !includeSecondOnly;
/* 24 */     int l = 0;
/* 25 */     int m = 0;
/* 26 */     int n = 0;
/*    */     
/*    */     while (true) {
/* 29 */       boolean bl3 = (m >= i);
/* 30 */       boolean bl4 = (n >= j);
/* 31 */       if (bl3 && bl4) {
/* 32 */         this.size = Math.max(1, l);
/*    */         
/*    */         return;
/*    */       } 
/* 36 */       boolean bl5 = (!bl3 && (bl4 || first.getDouble(m) < second.getDouble(n) + 1.0E-7D));
/* 37 */       if (bl5) {
/* 38 */         m++;
/* 39 */         if (bl && (n == 0 || bl4)) {
/*    */           continue;
/*    */         }
/*    */       } else {
/* 43 */         n++;
/* 44 */         if (bl2 && (m == 0 || bl3)) {
/*    */           continue;
/*    */         }
/*    */       } 
/*    */       
/* 49 */       int o = m - 1;
/* 50 */       int p = n - 1;
/* 51 */       double e = bl5 ? first.getDouble(o) : second.getDouble(p);
/* 52 */       if (d < e - 1.0E-7D) {
/* 53 */         this.minValues[l] = o;
/* 54 */         this.maxValues[l] = p;
/* 55 */         this.valueIndices[l] = e;
/* 56 */         l++;
/* 57 */         d = e; continue;
/*    */       } 
/* 59 */       this.minValues[l - 1] = o;
/* 60 */       this.maxValues[l - 1] = p;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean forEachPair(PairList.Consumer predicate) {
/* 67 */     int i = this.size - 1;
/*    */     
/* 69 */     for (int j = 0; j < i; j++) {
/* 70 */       if (!predicate.merge(this.minValues[j], this.maxValues[j], j)) {
/* 71 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 75 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 80 */     return this.size;
/*    */   }
/*    */ 
/*    */   
/*    */   public DoubleList getPairs() {
/* 85 */     return (this.size <= 1) ? ZERO : (DoubleList)DoubleArrayList.wrap(this.valueIndices, this.size);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\SimplePairList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */