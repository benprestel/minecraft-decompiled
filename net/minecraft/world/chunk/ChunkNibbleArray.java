/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.annotation.Debug;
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
/*     */ public class ChunkNibbleArray
/*     */ {
/*     */   public static final int COPY_TIMES = 16;
/*     */   public static final int COPY_BLOCK_SIZE = 128;
/*     */   public static final int BYTES_LENGTH = 2048;
/*     */   private static final int NIBBLE_BITS = 4;
/*     */   @Nullable
/*     */   protected byte[] bytes;
/*     */   private int defaultValue;
/*     */   
/*     */   public ChunkNibbleArray() {
/*  28 */     this(0);
/*     */   }
/*     */   
/*     */   public ChunkNibbleArray(int defaultValue) {
/*  32 */     this.defaultValue = defaultValue;
/*     */   }
/*     */   
/*     */   public ChunkNibbleArray(byte[] bytes) {
/*  36 */     this.bytes = bytes;
/*  37 */     this.defaultValue = 0;
/*  38 */     if (bytes.length != 2048) {
/*  39 */       throw (IllegalArgumentException)Util.getFatalOrPause(new IllegalArgumentException("DataLayer should be 2048 bytes not: " + bytes.length));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int get(int x, int y, int z) {
/*  47 */     return get(getIndex(x, y, z));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(int x, int y, int z, int value) {
/*  57 */     set(getIndex(x, y, z), value);
/*     */   }
/*     */   
/*     */   private static int getIndex(int x, int y, int z) {
/*  61 */     return y << 8 | z << 4 | x;
/*     */   }
/*     */   
/*     */   private int get(int index) {
/*  65 */     if (this.bytes == null) {
/*  66 */       return this.defaultValue;
/*     */     }
/*  68 */     int i = getArrayIndex(index);
/*  69 */     int j = occupiesSmallerBits(index);
/*  70 */     return this.bytes[i] >> 4 * j & 0xF;
/*     */   }
/*     */ 
/*     */   
/*     */   private void set(int index, int value) {
/*  75 */     byte[] bs = asByteArray();
/*  76 */     int i = getArrayIndex(index);
/*  77 */     int j = occupiesSmallerBits(index);
/*  78 */     int k = 15 << 4 * j ^ 0xFFFFFFFF;
/*  79 */     int l = (value & 0xF) << 4 * j;
/*  80 */     bs[i] = (byte)(bs[i] & k | l);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int occupiesSmallerBits(int i) {
/*  88 */     return i & 0x1;
/*     */   }
/*     */   
/*     */   private static int getArrayIndex(int i) {
/*  92 */     return i >> 1;
/*     */   }
/*     */   
/*     */   public void clear(int defaultValue) {
/*  96 */     this.defaultValue = defaultValue;
/*  97 */     this.bytes = null;
/*     */   }
/*     */   
/*     */   private static byte pack(int value) {
/* 101 */     byte b = (byte)value;
/*     */     
/* 103 */     for (int i = 4; i < 8; i += 4) {
/* 104 */       b = (byte)(b | value << i);
/*     */     }
/*     */     
/* 107 */     return b;
/*     */   }
/*     */   
/*     */   public byte[] asByteArray() {
/* 111 */     if (this.bytes == null) {
/* 112 */       this.bytes = new byte[2048];
/* 113 */       if (this.defaultValue != 0) {
/* 114 */         Arrays.fill(this.bytes, pack(this.defaultValue));
/*     */       }
/*     */     } 
/*     */     
/* 118 */     return this.bytes;
/*     */   }
/*     */   
/*     */   public ChunkNibbleArray copy() {
/* 122 */     return (this.bytes == null) ? new ChunkNibbleArray(this.defaultValue) : new ChunkNibbleArray((byte[])this.bytes.clone());
/*     */   }
/*     */   
/*     */   public String toString() {
/* 126 */     StringBuilder stringBuilder = new StringBuilder();
/*     */     
/* 128 */     for (int i = 0; i < 4096; i++) {
/* 129 */       stringBuilder.append(Integer.toHexString(get(i)));
/* 130 */       if ((i & 0xF) == 15) {
/* 131 */         stringBuilder.append("\n");
/*     */       }
/*     */       
/* 134 */       if ((i & 0xFF) == 255) {
/* 135 */         stringBuilder.append("\n");
/*     */       }
/*     */     } 
/*     */     
/* 139 */     return stringBuilder.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Debug
/*     */   public String bottomToString(int unused) {
/* 152 */     StringBuilder stringBuilder = new StringBuilder();
/*     */     
/* 154 */     for (int i = 0; i < 256; i++) {
/* 155 */       stringBuilder.append(Integer.toHexString(get(i)));
/* 156 */       if ((i & 0xF) == 15) {
/* 157 */         stringBuilder.append("\n");
/*     */       }
/*     */     } 
/*     */     
/* 161 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public boolean isArrayUninitialized() {
/* 165 */     return (this.bytes == null);
/*     */   }
/*     */   
/*     */   public boolean isUninitialized(int expectedDefaultValue) {
/* 169 */     return (this.bytes == null && this.defaultValue == expectedDefaultValue);
/*     */   }
/*     */   
/*     */   public boolean isUninitialized() {
/* 173 */     return (this.bytes == null && this.defaultValue == 0);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkNibbleArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */