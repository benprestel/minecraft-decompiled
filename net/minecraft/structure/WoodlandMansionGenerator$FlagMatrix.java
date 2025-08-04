/*     */ package net.minecraft.structure;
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
/*     */ class FlagMatrix
/*     */ {
/*     */   private final int[][] array;
/*     */   final int n;
/*     */   final int m;
/*     */   private final int fallback;
/*     */   
/*     */   public FlagMatrix(int n, int m, int fallback) {
/*  96 */     this.n = n;
/*  97 */     this.m = m;
/*  98 */     this.fallback = fallback;
/*  99 */     this.array = new int[n][m];
/*     */   }
/*     */   
/*     */   public void set(int i, int j, int value) {
/* 103 */     if (i >= 0 && i < this.n && j >= 0 && j < this.m) {
/* 104 */       this.array[i][j] = value;
/*     */     }
/*     */   }
/*     */   
/*     */   public void fill(int i0, int j0, int i1, int j1, int value) {
/* 109 */     for (int i = j0; i <= j1; i++) {
/* 110 */       for (int j = i0; j <= i1; j++) {
/* 111 */         set(j, i, value);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public int get(int i, int j) {
/* 117 */     return (i >= 0 && i < this.n && j >= 0 && j < this.m) ? this.array[i][j] : this.fallback;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(int i, int j, int expected, int newValue) {
/* 125 */     if (get(i, j) == expected) {
/* 126 */       set(i, j, newValue);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean anyMatchAround(int i, int j, int value) {
/* 131 */     return (get(i - 1, j) == value || get(i + 1, j) == value || get(i, j + 1) == value || get(i, j - 1) == value);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\WoodlandMansionGenerator$FlagMatrix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */