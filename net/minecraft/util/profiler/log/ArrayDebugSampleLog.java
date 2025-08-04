/*    */ package net.minecraft.util.profiler.log;
/*    */ 
/*    */ public abstract class ArrayDebugSampleLog implements DebugSampleLog {
/*    */   protected final long[] defaults;
/*    */   protected final long[] values;
/*    */   
/*    */   protected ArrayDebugSampleLog(int size, long[] defaults) {
/*  8 */     if (defaults.length != size) {
/*  9 */       throw new IllegalArgumentException("defaults have incorrect length of " + defaults.length);
/*    */     }
/* 11 */     this.values = new long[size];
/* 12 */     this.defaults = defaults;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void set(long[] values) {
/* 18 */     System.arraycopy(values, 0, this.values, 0, values.length);
/* 19 */     onPush();
/* 20 */     clearValues();
/*    */   }
/*    */ 
/*    */   
/*    */   public void push(long value) {
/* 25 */     this.values[0] = value;
/* 26 */     onPush();
/* 27 */     clearValues();
/*    */   }
/*    */ 
/*    */   
/*    */   public void push(long value, int column) {
/* 32 */     if (column < 1 || column >= this.values.length)
/*    */     {
/*    */       
/* 35 */       throw new IndexOutOfBoundsException("" + column + " out of bounds for dimensions " + column); } 
/*    */     this.values[column] = value;
/*    */   }
/*    */   
/*    */   protected abstract void onPush();
/*    */   
/*    */   protected void clearValues() {
/* 42 */     System.arraycopy(this.defaults, 0, this.values, 0, this.defaults.length);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\log\ArrayDebugSampleLog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */