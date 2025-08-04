/*     */ package net.minecraft.util.math.random;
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
/*     */ class WrappedRandom
/*     */   implements Random
/*     */ {
/*     */   private final Random random;
/*     */   
/*     */   WrappedRandom(RandomSequencesState randomSequencesState, Random random) {
/*  91 */     this.random = random;
/*     */   }
/*     */ 
/*     */   
/*     */   public Random split() {
/*  96 */     this.field_44865.markDirty();
/*  97 */     return this.random.split();
/*     */   }
/*     */ 
/*     */   
/*     */   public RandomSplitter nextSplitter() {
/* 102 */     this.field_44865.markDirty();
/* 103 */     return this.random.nextSplitter();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSeed(long seed) {
/* 108 */     this.field_44865.markDirty();
/* 109 */     this.random.setSeed(seed);
/*     */   }
/*     */ 
/*     */   
/*     */   public int nextInt() {
/* 114 */     this.field_44865.markDirty();
/* 115 */     return this.random.nextInt();
/*     */   }
/*     */ 
/*     */   
/*     */   public int nextInt(int bound) {
/* 120 */     this.field_44865.markDirty();
/* 121 */     return this.random.nextInt(bound);
/*     */   }
/*     */ 
/*     */   
/*     */   public long nextLong() {
/* 126 */     this.field_44865.markDirty();
/* 127 */     return this.random.nextLong();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean nextBoolean() {
/* 132 */     this.field_44865.markDirty();
/* 133 */     return this.random.nextBoolean();
/*     */   }
/*     */ 
/*     */   
/*     */   public float nextFloat() {
/* 138 */     this.field_44865.markDirty();
/* 139 */     return this.random.nextFloat();
/*     */   }
/*     */ 
/*     */   
/*     */   public double nextDouble() {
/* 144 */     this.field_44865.markDirty();
/* 145 */     return this.random.nextDouble();
/*     */   }
/*     */ 
/*     */   
/*     */   public double nextGaussian() {
/* 150 */     this.field_44865.markDirty();
/* 151 */     return this.random.nextGaussian();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 155 */     if (this == o) {
/* 156 */       return true;
/*     */     }
/* 158 */     if (o instanceof WrappedRandom) { WrappedRandom wrappedRandom = (WrappedRandom)o; return this.random.equals(wrappedRandom.random); }  return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\RandomSequencesState$WrappedRandom.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */