/*     */ package net.minecraft.util.packrat;
/*     */ 
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class MemoizedData
/*     */ {
/*     */   public static final int SIZE_PER_SYMBOL = 2;
/*     */   private static final int MISSING = -1;
/*     */   private Object[] values = new Object[16];
/*     */   private int top;
/*     */   
/*     */   public int get(Symbol<?> symbol) {
/* 186 */     for (int i = 0; i < this.top; i += 2) {
/* 187 */       if (this.values[i] == symbol) {
/* 188 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 192 */     return -1;
/*     */   }
/*     */   
/*     */   public int push(Symbol<?> symbol) {
/* 196 */     int i = this.top;
/* 197 */     this.top += 2;
/* 198 */     int j = i + 1;
/* 199 */     int k = this.values.length;
/* 200 */     if (j >= k) {
/* 201 */       int l = Util.nextCapacity(k, j + 1);
/* 202 */       Object[] objects = new Object[l];
/* 203 */       System.arraycopy(this.values, 0, objects, 0, k);
/* 204 */       this.values = objects;
/*     */     } 
/*     */     
/* 207 */     this.values[i] = symbol;
/* 208 */     return i;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> ParsingStateImpl.MemoizedValue<T> get(int index) {
/* 213 */     return (ParsingStateImpl.MemoizedValue<T>)this.values[index + 1];
/*     */   }
/*     */   
/*     */   public void put(int index, ParsingStateImpl.MemoizedValue<?> value) {
/* 217 */     this.values[index + 1] = value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\ParsingStateImpl$MemoizedData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */