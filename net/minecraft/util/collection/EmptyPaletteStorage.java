/*    */ package net.minecraft.util.collection;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import java.util.function.IntConsumer;
/*    */ import org.apache.commons.lang3.Validate;
/*    */ 
/*    */ 
/*    */ public class EmptyPaletteStorage
/*    */   implements PaletteStorage
/*    */ {
/*    */   public static final long[] EMPTY_DATA = new long[0];
/*    */   private final int size;
/*    */   
/*    */   public EmptyPaletteStorage(int size) {
/* 15 */     this.size = size;
/*    */   }
/*    */ 
/*    */   
/*    */   public int swap(int index, int value) {
/* 20 */     Validate.inclusiveBetween(0L, (this.size - 1), index);
/* 21 */     Validate.inclusiveBetween(0L, 0L, value);
/* 22 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(int index, int value) {
/* 27 */     Validate.inclusiveBetween(0L, (this.size - 1), index);
/* 28 */     Validate.inclusiveBetween(0L, 0L, value);
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(int index) {
/* 33 */     Validate.inclusiveBetween(0L, (this.size - 1), index);
/* 34 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public long[] getData() {
/* 39 */     return EMPTY_DATA;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSize() {
/* 44 */     return this.size;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getElementBits() {
/* 49 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void forEach(IntConsumer action) {
/* 54 */     for (int i = 0; i < this.size; i++) {
/* 55 */       action.accept(0);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void writePaletteIndices(int[] out) {
/* 61 */     Arrays.fill(out, 0, this.size, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public PaletteStorage copy() {
/* 66 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\EmptyPaletteStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */