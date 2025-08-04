/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import org.apache.commons.lang3.Validate;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class WordPackedArray
/*    */ {
/*    */   private static final int BIT_TO_LONG_INDEX_SHIFT = 6;
/*    */   private final long[] array;
/*    */   private final int unitSize;
/*    */   private final long maxValue;
/*    */   private final int length;
/*    */   
/*    */   public WordPackedArray(int unitSize, int length) {
/* 21 */     this(unitSize, length, new long[MathHelper.roundUpToMultiple(length * unitSize, 64) / 64]);
/*    */   }
/*    */   
/*    */   public WordPackedArray(int unitSize, int length, long[] array) {
/* 25 */     Validate.inclusiveBetween(1L, 32L, unitSize);
/* 26 */     this.length = length;
/* 27 */     this.unitSize = unitSize;
/* 28 */     this.array = array;
/* 29 */     this.maxValue = (1L << unitSize) - 1L;
/* 30 */     int i = MathHelper.roundUpToMultiple(length * unitSize, 64) / 64;
/* 31 */     if (array.length != i) {
/* 32 */       throw new IllegalArgumentException("Invalid length given for storage, got: " + array.length + " but expected: " + i);
/*    */     }
/*    */   }
/*    */   
/*    */   public void set(int index, int value) {
/* 37 */     Validate.inclusiveBetween(0L, (this.length - 1), index);
/* 38 */     Validate.inclusiveBetween(0L, this.maxValue, value);
/* 39 */     int i = index * this.unitSize;
/* 40 */     int j = i >> 6;
/* 41 */     int k = (index + 1) * this.unitSize - 1 >> 6;
/* 42 */     int l = i ^ j << 6;
/* 43 */     this.array[j] = this.array[j] & (this.maxValue << l ^ 0xFFFFFFFFFFFFFFFFL) | (value & this.maxValue) << l;
/* 44 */     if (j != k) {
/* 45 */       int m = 64 - l;
/* 46 */       int n = this.unitSize - m;
/* 47 */       this.array[k] = this.array[k] >>> n << n | (value & this.maxValue) >> m;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int get(int index) {
/* 52 */     Validate.inclusiveBetween(0L, (this.length - 1), index);
/* 53 */     int i = index * this.unitSize;
/* 54 */     int j = i >> 6;
/* 55 */     int k = (index + 1) * this.unitSize - 1 >> 6;
/* 56 */     int l = i ^ j << 6;
/* 57 */     if (j == k) {
/* 58 */       return (int)(this.array[j] >>> l & this.maxValue);
/*    */     }
/* 60 */     int m = 64 - l;
/* 61 */     return (int)((this.array[j] >>> l | this.array[k] << m) & this.maxValue);
/*    */   }
/*    */ 
/*    */   
/*    */   public long[] getAlignedArray() {
/* 66 */     return this.array;
/*    */   }
/*    */   
/*    */   public int getUnitSize() {
/* 70 */     return this.unitSize;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\WordPackedArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */