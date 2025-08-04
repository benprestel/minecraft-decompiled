/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ 
/*    */ 
/*    */ public class FixedBufferInputStream
/*    */   extends InputStream
/*    */ {
/*    */   private static final int DEFAULT_BUFFER_SIZE = 8192;
/*    */   private final InputStream stream;
/*    */   private final byte[] buf;
/*    */   private int end;
/*    */   private int start;
/*    */   
/*    */   public FixedBufferInputStream(InputStream stream) {
/* 17 */     this(stream, 8192);
/*    */   }
/*    */   
/*    */   public FixedBufferInputStream(InputStream stream, int size) {
/* 21 */     this.stream = stream;
/* 22 */     this.buf = new byte[size];
/*    */   }
/*    */   
/*    */   public int read() throws IOException {
/* 26 */     if (this.start >= this.end) {
/* 27 */       fill();
/* 28 */       if (this.start >= this.end) {
/* 29 */         return -1;
/*    */       }
/*    */     } 
/*    */     
/* 33 */     return Byte.toUnsignedInt(this.buf[this.start++]);
/*    */   }
/*    */   
/*    */   public int read(byte[] buf, int offset, int length) throws IOException {
/* 37 */     int i = getAvailableBuffer();
/* 38 */     if (i <= 0) {
/* 39 */       if (length >= this.buf.length) {
/* 40 */         return this.stream.read(buf, offset, length);
/*    */       }
/*    */       
/* 43 */       fill();
/* 44 */       i = getAvailableBuffer();
/* 45 */       if (i <= 0) {
/* 46 */         return -1;
/*    */       }
/*    */     } 
/*    */     
/* 50 */     if (length > i) {
/* 51 */       length = i;
/*    */     }
/*    */     
/* 54 */     System.arraycopy(this.buf, this.start, buf, offset, length);
/* 55 */     this.start += length;
/* 56 */     return length;
/*    */   }
/*    */   
/*    */   public long skip(long n) throws IOException {
/* 60 */     if (n <= 0L) {
/* 61 */       return 0L;
/*    */     }
/* 63 */     long l = getAvailableBuffer();
/* 64 */     if (l <= 0L) {
/* 65 */       return this.stream.skip(n);
/*    */     }
/* 67 */     if (n > l) {
/* 68 */       n = l;
/*    */     }
/*    */     
/* 71 */     this.start = (int)(this.start + n);
/* 72 */     return n;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int available() throws IOException {
/* 78 */     return getAvailableBuffer() + this.stream.available();
/*    */   }
/*    */   
/*    */   public void close() throws IOException {
/* 82 */     this.stream.close();
/*    */   }
/*    */   
/*    */   private int getAvailableBuffer() {
/* 86 */     return this.end - this.start;
/*    */   }
/*    */   
/*    */   private void fill() throws IOException {
/* 90 */     this.end = 0;
/* 91 */     this.start = 0;
/* 92 */     int i = this.stream.read(this.buf, 0, this.buf.length);
/* 93 */     if (i > 0)
/* 94 */       this.end = i; 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\FixedBufferInputStream.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */