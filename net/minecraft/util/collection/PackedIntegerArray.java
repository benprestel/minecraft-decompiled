/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import java.util.function.IntConsumer;
/*     */ import org.apache.commons.lang3.Validate;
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
/*     */ public class PackedIntegerArray
/*     */   implements PaletteStorage
/*     */ {
/*     */   private static final int[] INDEX_PARAMETERS = new int[] { 
/*     */       -1, -1, 0, Integer.MIN_VALUE, 0, 0, 1431655765, 1431655765, 0, Integer.MIN_VALUE, 
/*     */       0, 1, 858993459, 858993459, 0, 715827882, 715827882, 0, 613566756, 613566756, 
/*     */       0, Integer.MIN_VALUE, 0, 2, 477218588, 477218588, 0, 429496729, 429496729, 0, 
/*     */       390451572, 390451572, 0, 357913941, 357913941, 0, 330382099, 330382099, 0, 306783378, 
/*     */       306783378, 0, 286331153, 286331153, 0, Integer.MIN_VALUE, 0, 3, 252645135, 252645135, 
/*     */       0, 238609294, 238609294, 0, 226050910, 226050910, 0, 214748364, 214748364, 0, 
/*     */       204522252, 204522252, 0, 195225786, 195225786, 0, 186737708, 186737708, 0, 178956970, 
/*     */       178956970, 0, 171798691, 171798691, 0, 165191049, 165191049, 0, 159072862, 159072862, 
/*     */       0, 153391689, 153391689, 0, 148102320, 148102320, 0, 143165576, 143165576, 0, 
/*     */       138547332, 138547332, 0, Integer.MIN_VALUE, 0, 4, 130150524, 130150524, 0, 126322567, 
/*     */       126322567, 0, 122713351, 122713351, 0, 119304647, 119304647, 0, 116080197, 116080197, 
/*     */       0, 113025455, 113025455, 0, 110127366, 110127366, 0, 107374182, 107374182, 0, 
/*     */       104755299, 104755299, 0, 102261126, 102261126, 0, 99882960, 99882960, 0, 97612893, 
/*     */       97612893, 0, 95443717, 95443717, 0, 93368854, 93368854, 0, 91382282, 91382282, 
/*     */       0, 89478485, 89478485, 0, 87652393, 87652393, 0, 85899345, 85899345, 0, 
/*     */       84215045, 84215045, 0, 82595524, 82595524, 0, 81037118, 81037118, 0, 79536431, 
/*     */       79536431, 0, 78090314, 78090314, 0, 76695844, 76695844, 0, 75350303, 75350303, 
/*     */       0, 74051160, 74051160, 0, 72796055, 72796055, 0, 71582788, 71582788, 0, 
/*     */       70409299, 70409299, 0, 69273666, 69273666, 0, 68174084, 68174084, 0, Integer.MIN_VALUE, 
/*     */       0, 5 };
/*     */   private final long[] data;
/*     */   private final int elementBits;
/*     */   private final long maxValue;
/*     */   private final int size;
/*     */   private final int elementsPerLong;
/*     */   private final int indexScale;
/*     */   private final int indexOffset;
/*     */   private final int indexShift;
/*     */   
/*     */   public PackedIntegerArray(int elementBits, int size, int[] data) {
/* 224 */     this(elementBits, size);
/* 225 */     int i = 0;
/*     */     
/*     */     int j;
/* 228 */     for (j = 0; j <= size - this.elementsPerLong; j += this.elementsPerLong) {
/* 229 */       long l = 0L;
/*     */       
/* 231 */       for (int k = this.elementsPerLong - 1; k >= 0; k--) {
/* 232 */         l <<= elementBits;
/* 233 */         l |= data[j + k] & this.maxValue;
/*     */       } 
/*     */       
/* 236 */       this.data[i++] = l;
/*     */     } 
/*     */     
/* 239 */     int m = size - j;
/* 240 */     if (m > 0) {
/* 241 */       long n = 0L;
/*     */       
/* 243 */       for (int o = m - 1; o >= 0; o--) {
/* 244 */         n <<= elementBits;
/* 245 */         n |= data[j + o] & this.maxValue;
/*     */       } 
/*     */       
/* 248 */       this.data[i] = n;
/*     */     } 
/*     */   }
/*     */   
/*     */   public PackedIntegerArray(int elementBits, int size) {
/* 253 */     this(elementBits, size, (long[])null);
/*     */   }
/*     */   
/*     */   public PackedIntegerArray(int elementBits, int size, @Nullable long[] data) {
/* 257 */     Validate.inclusiveBetween(1L, 32L, elementBits);
/* 258 */     this.size = size;
/* 259 */     this.elementBits = elementBits;
/* 260 */     this.maxValue = (1L << elementBits) - 1L;
/* 261 */     this.elementsPerLong = (char)(64 / elementBits);
/* 262 */     int i = 3 * (this.elementsPerLong - 1);
/* 263 */     this.indexScale = INDEX_PARAMETERS[i + 0];
/* 264 */     this.indexOffset = INDEX_PARAMETERS[i + 1];
/* 265 */     this.indexShift = INDEX_PARAMETERS[i + 2];
/* 266 */     int j = (size + this.elementsPerLong - 1) / this.elementsPerLong;
/* 267 */     if (data != null) {
/* 268 */       if (data.length != j) {
/* 269 */         throw new InvalidLengthException("Invalid length given for storage, got: " + data.length + " but expected: " + j);
/*     */       }
/*     */       
/* 272 */       this.data = data;
/*     */     } else {
/* 274 */       this.data = new long[j];
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getStorageIndex(int index) {
/* 279 */     long l = Integer.toUnsignedLong(this.indexScale);
/* 280 */     long m = Integer.toUnsignedLong(this.indexOffset);
/* 281 */     return (int)(index * l + m >> 32L >> this.indexShift);
/*     */   }
/*     */ 
/*     */   
/*     */   public int swap(int index, int value) {
/* 286 */     Validate.inclusiveBetween(0L, (this.size - 1), index);
/* 287 */     Validate.inclusiveBetween(0L, this.maxValue, value);
/* 288 */     int i = getStorageIndex(index);
/* 289 */     long l = this.data[i];
/* 290 */     int j = (index - i * this.elementsPerLong) * this.elementBits;
/* 291 */     int k = (int)(l >> j & this.maxValue);
/* 292 */     this.data[i] = l & (this.maxValue << j ^ 0xFFFFFFFFFFFFFFFFL) | (value & this.maxValue) << j;
/* 293 */     return k;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(int index, int value) {
/* 298 */     Validate.inclusiveBetween(0L, (this.size - 1), index);
/* 299 */     Validate.inclusiveBetween(0L, this.maxValue, value);
/* 300 */     int i = getStorageIndex(index);
/* 301 */     long l = this.data[i];
/* 302 */     int j = (index - i * this.elementsPerLong) * this.elementBits;
/* 303 */     this.data[i] = l & (this.maxValue << j ^ 0xFFFFFFFFFFFFFFFFL) | (value & this.maxValue) << j;
/*     */   }
/*     */ 
/*     */   
/*     */   public int get(int index) {
/* 308 */     Validate.inclusiveBetween(0L, (this.size - 1), index);
/* 309 */     int i = getStorageIndex(index);
/* 310 */     long l = this.data[i];
/* 311 */     int j = (index - i * this.elementsPerLong) * this.elementBits;
/* 312 */     return (int)(l >> j & this.maxValue);
/*     */   }
/*     */ 
/*     */   
/*     */   public long[] getData() {
/* 317 */     return this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSize() {
/* 322 */     return this.size;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getElementBits() {
/* 327 */     return this.elementBits;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEach(IntConsumer action) {
/* 332 */     int i = 0;
/*     */     
/* 334 */     for (long l : this.data) {
/* 335 */       for (int j = 0; j < this.elementsPerLong; j++) {
/* 336 */         action.accept((int)(l & this.maxValue));
/* 337 */         l >>= this.elementBits;
/* 338 */         if (++i >= this.size) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void writePaletteIndices(int[] out) {
/* 347 */     int i = this.data.length;
/* 348 */     int j = 0;
/*     */     int k;
/* 350 */     for (k = 0; k < i - 1; k++) {
/* 351 */       long l = this.data[k];
/*     */       
/* 353 */       for (int m = 0; m < this.elementsPerLong; m++) {
/* 354 */         out[j + m] = (int)(l & this.maxValue);
/* 355 */         l >>= this.elementBits;
/*     */       } 
/*     */       
/* 358 */       j += this.elementsPerLong;
/*     */     } 
/*     */     
/* 361 */     k = this.size - j;
/* 362 */     if (k > 0) {
/* 363 */       long l = this.data[i - 1];
/*     */       
/* 365 */       for (int m = 0; m < k; m++) {
/* 366 */         out[j + m] = (int)(l & this.maxValue);
/* 367 */         l >>= this.elementBits;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class InvalidLengthException
/*     */     extends RuntimeException
/*     */   {
/*     */     InvalidLengthException(String message) {
/* 379 */       super(message); } } public PaletteStorage copy() {
/* 380 */     return new PackedIntegerArray(this.elementBits, this.size, (long[])this.data.clone());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\PackedIntegerArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */