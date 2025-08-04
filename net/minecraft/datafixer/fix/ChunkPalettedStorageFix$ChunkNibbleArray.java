/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ChunkNibbleArray
/*     */ {
/*     */   private static final int CONTENTS_LENGTH = 2048;
/*     */   private static final int field_29880 = 4;
/*     */   private final byte[] contents;
/*     */   
/*     */   public ChunkNibbleArray() {
/* 114 */     this.contents = new byte[2048];
/*     */   }
/*     */   
/*     */   public ChunkNibbleArray(byte[] contents) {
/* 118 */     this.contents = contents;
/* 119 */     if (contents.length != 2048) {
/* 120 */       throw new IllegalArgumentException("ChunkNibbleArrays should be 2048 bytes not: " + contents.length);
/*     */     }
/*     */   }
/*     */   
/*     */   public int get(int x, int y, int z) {
/* 125 */     int i = getRawIndex(y << 8 | z << 4 | x);
/* 126 */     return usesLowNibble(y << 8 | z << 4 | x) ? (this.contents[i] & 0xF) : (this.contents[i] >> 4 & 0xF);
/*     */   }
/*     */   
/*     */   private boolean usesLowNibble(int index) {
/* 130 */     return ((index & 0x1) == 0);
/*     */   }
/*     */   
/*     */   private int getRawIndex(int index) {
/* 134 */     return index >> 1;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkPalettedStorageFix$ChunkNibbleArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */