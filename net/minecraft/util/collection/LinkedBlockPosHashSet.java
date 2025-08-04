/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.HashCommon;
/*     */ import it.unimi.dsi.fastutil.longs.Long2LongLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
/*     */ import java.util.NoSuchElementException;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LinkedBlockPosHashSet
/*     */   extends LongLinkedOpenHashSet
/*     */ {
/*     */   private final Storage buffer;
/*     */   
/*     */   public LinkedBlockPosHashSet(int expectedSize, float loadFactor) {
/*  29 */     super(expectedSize, loadFactor);
/*  30 */     this.buffer = new Storage(expectedSize / 64, loadFactor);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean add(long posLong) {
/*  38 */     return this.buffer.add(posLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean rem(long posLong) {
/*  46 */     return this.buffer.rem(posLong);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long removeFirstLong() {
/*  54 */     return this.buffer.removeFirstLong();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/*  62 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static class Storage
/*     */     extends Long2LongLinkedOpenHashMap
/*     */   {
/*     */     private static final int STARTING_OFFSET = MathHelper.floorLog2(60000000);
/*     */     
/*     */     private static final int HORIZONTAL_COLUMN_BIT_SEPARATION = MathHelper.floorLog2(60000000);
/*     */     
/*     */     private static final int FIELD_SPACING = 64 - STARTING_OFFSET - HORIZONTAL_COLUMN_BIT_SEPARATION;
/*     */     
/*     */     private static final int Y_BIT_OFFSET = 0;
/*     */     
/*     */     private static final int X_BIT_OFFSET = FIELD_SPACING;
/*     */     
/*     */     private static final int Z_BIT_OFFSET = FIELD_SPACING + HORIZONTAL_COLUMN_BIT_SEPARATION;
/*     */     
/*     */     private static final long MAX_POSITION = 3L << Z_BIT_OFFSET | 0x3L | 3L << X_BIT_OFFSET;
/*     */     
/*     */     private int lastWrittenIndex;
/*     */     
/*     */     private long lastWrittenKey;
/*     */     
/*     */     private final int expectedSize;
/*     */ 
/*     */     
/*     */     public Storage(int expectedSize, float loadFactor) {
/*  92 */       super(expectedSize, loadFactor); this.lastWrittenIndex = -1;
/*  93 */       this.expectedSize = expectedSize;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static long getKey(long posLong) {
/* 101 */       return posLong & (MAX_POSITION ^ 0xFFFFFFFFFFFFFFFFL);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static int getBlockOffset(long posLong) {
/* 108 */       int i = (int)(posLong >>> Z_BIT_OFFSET & 0x3L);
/* 109 */       int j = (int)(posLong >>> 0L & 0x3L);
/* 110 */       int k = (int)(posLong >>> X_BIT_OFFSET & 0x3L);
/* 111 */       return i << 4 | k << 2 | j;
/*     */     }
/*     */     
/*     */     static long getBlockPosLong(long key, int valueLength) {
/* 115 */       key |= (valueLength >>> 4 & 0x3) << Z_BIT_OFFSET;
/* 116 */       key |= (valueLength >>> 2 & 0x3) << X_BIT_OFFSET;
/* 117 */       key |= (valueLength >>> 0 & 0x3) << 0L; return key;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean add(long posLong) {
/*     */       int j;
/* 126 */       long l = getKey(posLong);
/* 127 */       int i = getBlockOffset(posLong);
/* 128 */       long m = 1L << i;
/*     */       
/* 130 */       if (l == 0L) {
/* 131 */         if (this.containsNullKey) {
/* 132 */           return setBits(this.n, m);
/*     */         }
/*     */         
/* 135 */         this.containsNullKey = true;
/* 136 */         j = this.n;
/*     */       } else {
/* 138 */         if (this.lastWrittenIndex != -1 && l == this.lastWrittenKey) {
/* 139 */           return setBits(this.lastWrittenIndex, m);
/*     */         }
/*     */         
/* 142 */         long[] ls = this.key;
/* 143 */         j = (int)HashCommon.mix(l) & this.mask;
/*     */         long n;
/* 145 */         for (n = ls[j]; n != 0L; n = ls[j]) {
/* 146 */           if (n == l) {
/* 147 */             this.lastWrittenIndex = j;
/* 148 */             this.lastWrittenKey = l;
/* 149 */             return setBits(j, m);
/*     */           } 
/*     */           
/* 152 */           j = j + 1 & this.mask;
/*     */         } 
/*     */       } 
/*     */       
/* 156 */       this.key[j] = l;
/* 157 */       this.value[j] = m;
/* 158 */       if (this.size == 0) {
/* 159 */         this.first = this.last = j;
/* 160 */         this.link[j] = -1L;
/*     */       } else {
/* 162 */         this.link[this.last] = this.link[this.last] ^ (this.link[this.last] ^ j & 0xFFFFFFFFL) & 0xFFFFFFFFL;
/* 163 */         this.link[j] = (this.last & 0xFFFFFFFFL) << 32L | 0xFFFFFFFFL;
/* 164 */         this.last = j;
/*     */       } 
/*     */       
/* 167 */       if (this.size++ >= this.maxFill) {
/* 168 */         rehash(HashCommon.arraySize(this.size + 1, this.f));
/*     */       }
/*     */       
/* 171 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean setBits(int index, long mask) {
/* 184 */       boolean bl = ((this.value[index] & mask) != 0L);
/* 185 */       this.value[index] = this.value[index] | mask;
/* 186 */       return bl;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean rem(long posLong) {
/* 193 */       long l = getKey(posLong);
/* 194 */       int i = getBlockOffset(posLong);
/* 195 */       long m = 1L << i;
/* 196 */       if (l == 0L)
/* 197 */         return this.containsNullKey ? unsetBits(m) : false; 
/* 198 */       if (this.lastWrittenIndex != -1 && l == this.lastWrittenKey) {
/* 199 */         return unsetBitsAt(this.lastWrittenIndex, m);
/*     */       }
/* 201 */       long[] ls = this.key;
/* 202 */       int j = (int)HashCommon.mix(l) & this.mask;
/*     */       
/* 204 */       long n = ls[j]; while (true) { if (n == 0L)
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 214 */           return false; } 
/*     */         if (l == n) {
/*     */           this.lastWrittenIndex = j;
/*     */           this.lastWrittenKey = l;
/*     */           return unsetBitsAt(j, m);
/*     */         } 
/*     */         j = j + 1 & this.mask;
/*     */         n = ls[j]; }
/*     */     
/*     */     }
/*     */     
/*     */     private boolean unsetBits(long mask) {
/* 226 */       if ((this.value[this.n] & mask) == 0L) {
/* 227 */         return false;
/*     */       }
/* 229 */       this.value[this.n] = this.value[this.n] & (mask ^ 0xFFFFFFFFFFFFFFFFL);
/* 230 */       if (this.value[this.n] != 0L) {
/* 231 */         return true;
/*     */       }
/* 233 */       this.containsNullKey = false;
/* 234 */       this.size--;
/* 235 */       fixPointers(this.n);
/* 236 */       if (this.size < this.maxFill / 4 && this.n > 16) {
/* 237 */         rehash(this.n / 2);
/*     */       }
/*     */       
/* 240 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean unsetBitsAt(int index, long mask) {
/* 251 */       if ((this.value[index] & mask) == 0L) {
/* 252 */         return false;
/*     */       }
/* 254 */       this.value[index] = this.value[index] & (mask ^ 0xFFFFFFFFFFFFFFFFL);
/* 255 */       if (this.value[index] != 0L) {
/* 256 */         return true;
/*     */       }
/* 258 */       this.lastWrittenIndex = -1;
/* 259 */       this.size--;
/* 260 */       fixPointers(index);
/* 261 */       shiftKeys(index);
/* 262 */       if (this.size < this.maxFill / 4 && this.n > 16) {
/* 263 */         rehash(this.n / 2);
/*     */       }
/*     */       
/* 266 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public long removeFirstLong() {
/* 273 */       if (this.size == 0) {
/* 274 */         throw new NoSuchElementException();
/*     */       }
/* 276 */       int i = this.first;
/* 277 */       long l = this.key[i];
/* 278 */       int j = Long.numberOfTrailingZeros(this.value[i]);
/* 279 */       this.value[i] = this.value[i] & (1L << j ^ 0xFFFFFFFFFFFFFFFFL);
/* 280 */       if (this.value[i] == 0L) {
/* 281 */         removeFirstLong();
/* 282 */         this.lastWrittenIndex = -1;
/*     */       } 
/*     */       
/* 285 */       return getBlockPosLong(l, j);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected void rehash(int newN) {
/* 291 */       if (newN > this.expectedSize)
/* 292 */         super.rehash(newN); 
/*     */     } } public boolean isEmpty() {
/* 294 */     return this.buffer.isEmpty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\LinkedBlockPosHashSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */