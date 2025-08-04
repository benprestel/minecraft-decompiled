/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import it.unimi.dsi.fastutil.ints.IntIterator;
/*    */ import java.util.Iterator;
/*    */ import java.util.NoSuchElementException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Divider
/*    */   implements IntIterator
/*    */ {
/*    */   private final int divisor;
/*    */   private final int quotient;
/*    */   private final int mod;
/*    */   private int returnedCount;
/*    */   private int remainder;
/*    */   
/*    */   public Divider(int dividend, int divisor) {
/* 21 */     this.divisor = divisor;
/* 22 */     if (divisor > 0) {
/* 23 */       this.quotient = dividend / divisor;
/* 24 */       this.mod = dividend % divisor;
/*    */     } else {
/* 26 */       this.quotient = 0;
/* 27 */       this.mod = 0;
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean hasNext() {
/* 32 */     return (this.returnedCount < this.divisor);
/*    */   }
/*    */ 
/*    */   
/*    */   public int nextInt() {
/* 37 */     if (!hasNext()) {
/* 38 */       throw new NoSuchElementException();
/*    */     }
/* 40 */     int i = this.quotient;
/* 41 */     this.remainder += this.mod;
/* 42 */     if (this.remainder >= this.divisor) {
/* 43 */       this.remainder -= this.divisor;
/* 44 */       i++;
/*    */     } 
/*    */     
/* 47 */     this.returnedCount++;
/* 48 */     return i;
/*    */   }
/*    */ 
/*    */   
/*    */   @VisibleForTesting
/*    */   public static Iterable<Integer> asIterable(int dividend, int divisor) {
/* 54 */     return () -> new Divider(i, j);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Divider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */