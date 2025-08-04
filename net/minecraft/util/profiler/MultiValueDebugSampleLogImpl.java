/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import net.minecraft.util.profiler.log.ArrayDebugSampleLog;
/*    */ import net.minecraft.util.profiler.log.MultiValueDebugSampleLog;
/*    */ 
/*    */ public class MultiValueDebugSampleLogImpl extends ArrayDebugSampleLog implements MultiValueDebugSampleLog {
/*    */   public static final int LOG_SIZE = 240;
/*    */   private final long[][] multiValues;
/*    */   private int start;
/*    */   private int length;
/*    */   
/*    */   public MultiValueDebugSampleLogImpl(int dimensions) {
/* 13 */     this(dimensions, new long[dimensions]);
/*    */   }
/*    */   
/*    */   public MultiValueDebugSampleLogImpl(int i, long[] ls) {
/* 17 */     super(i, ls);
/* 18 */     this.multiValues = new long[240][i];
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onPush() {
/* 23 */     int i = wrap(this.start + this.length);
/* 24 */     System.arraycopy(this.values, 0, this.multiValues[i], 0, this.values.length);
/* 25 */     if (this.length < 240) {
/* 26 */       this.length++;
/*    */     } else {
/* 28 */       this.start = wrap(this.start + 1);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getDimension() {
/* 34 */     return this.multiValues.length;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getLength() {
/* 39 */     return this.length;
/*    */   }
/*    */ 
/*    */   
/*    */   public long get(int index) {
/* 44 */     return get(index, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public long get(int index, int dimension) {
/* 49 */     if (index < 0 || index >= this.length)
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 57 */       throw new IndexOutOfBoundsException("" + index + " out of bounds for length " + index); } 
/*    */     long[] ls = this.multiValues[wrap(this.start + index)];
/*    */     if (dimension < 0 || dimension >= ls.length)
/*    */       throw new IndexOutOfBoundsException("" + dimension + " out of bounds for dimensions " + dimension); 
/*    */     return ls[dimension]; } private int wrap(int index) {
/* 62 */     return index % 240;
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 67 */     this.start = 0;
/* 68 */     this.length = 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\MultiValueDebugSampleLogImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */