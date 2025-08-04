/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class PalettedSection
/*     */ {
/*     */   private static final long MIN_UNIT_SIZE = 4L;
/*     */   private final List<? extends Dynamic<?>> palette;
/*     */   private final long[] data;
/*     */   private final int unitSize;
/*     */   private final long unitMask;
/*     */   private final int unitsPerLong;
/*     */   
/*     */   public PalettedSection(List<? extends Dynamic<?>> palette, long[] data) {
/* 205 */     this.palette = palette;
/* 206 */     this.data = data;
/* 207 */     this.unitSize = Math.max(4, ChunkHeightAndBiomeFix.ceilLog2(palette.size()));
/* 208 */     this.unitMask = (1L << this.unitSize) - 1L;
/* 209 */     this.unitsPerLong = (char)(64 / this.unitSize);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Dynamic<?> get(int localX, int localY, int localZ) {
/* 214 */     int i = this.palette.size();
/* 215 */     if (i < 1)
/* 216 */       return null; 
/* 217 */     if (i == 1) {
/* 218 */       return this.palette.get(0);
/*     */     }
/* 220 */     int j = packLocalPos(localX, localY, localZ);
/* 221 */     int k = j / this.unitsPerLong;
/* 222 */     if (k < 0 || k >= this.data.length)
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 228 */       return null; } 
/*     */     long l = this.data[k];
/*     */     int m = (j - k * this.unitsPerLong) * this.unitSize;
/*     */     int n = (int)(l >> m & this.unitMask);
/*     */     return (n < 0 || n >= i) ? null : this.palette.get(n);
/*     */   } private int packLocalPos(int localX, int localY, int localZ) {
/* 234 */     return (localY << 4 | localZ) << 4 | localX;
/*     */   }
/*     */   
/*     */   public List<? extends Dynamic<?>> getPalette() {
/* 238 */     return this.palette;
/*     */   }
/*     */   
/*     */   public long[] getData() {
/* 242 */     return this.data;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ProtoChunkTickListFix$PalettedSection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */