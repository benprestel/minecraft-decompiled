/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.io.DataInputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.nio.ByteOrder;
/*    */ import java.util.HexFormat;
/*    */ 
/*    */ public final class PngMetadata
/*    */   extends Record {
/*    */   private final int width;
/*    */   private final int height;
/*    */   private static final HexFormat HEX_FORMAT = HexFormat.of().withUpperCase().withPrefix("0x");
/*    */   
/*    */   public static PngMetadata fromStream(InputStream stream) throws IOException {
/* 18 */     DataInputStream dataInputStream = new DataInputStream(stream);
/* 19 */     long l = dataInputStream.readLong();
/* 20 */     if (l != -8552249625308161526L) {
/* 21 */       throw new IOException("Bad PNG Signature: " + HEX_FORMAT.toHexDigits(l));
/*    */     }
/* 23 */     int i = dataInputStream.readInt();
/* 24 */     if (i != 13) {
/* 25 */       throw new IOException("Bad length for IHDR chunk: " + i);
/*    */     }
/* 27 */     int j = dataInputStream.readInt();
/* 28 */     if (j != 1229472850) {
/* 29 */       throw new IOException("Bad type for IHDR chunk: " + HEX_FORMAT.toHexDigits(j));
/*    */     }
/* 31 */     int k = dataInputStream.readInt();
/* 32 */     int m = dataInputStream.readInt();
/* 33 */     return new PngMetadata(k, m);
/*    */   }
/*    */   
/*    */   private static final long PNG_SIGNATURE = -8552249625308161526L;
/*    */   private static final int IHDR_CHUNK_TYPE = 1229472850;
/*    */   
/*    */   public static PngMetadata fromBytes(byte[] bytes) throws IOException {
/* 40 */     return fromStream(new ByteArrayInputStream(bytes)); } private static final int IHDR_CHUNK_LENGTH = 13; public PngMetadata(int i, int j) {
/*    */     this.width = i;
/*    */     this.height = j;
/*    */   } public static void validate(ByteBuffer buf) throws IOException {
/* 44 */     ByteOrder byteOrder = buf.order();
/* 45 */     buf.order(ByteOrder.BIG_ENDIAN);
/* 46 */     if (buf.getLong(0) != -8552249625308161526L)
/* 47 */       throw new IOException("Bad PNG Signature"); 
/* 48 */     if (buf.getInt(8) != 13)
/* 49 */       throw new IOException("Bad length for IHDR chunk!"); 
/* 50 */     if (buf.getInt(12) != 1229472850) {
/* 51 */       throw new IOException("Bad type for IHDR chunk!");
/*    */     }
/* 53 */     buf.order(byteOrder);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/PngMetadata;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/PngMetadata;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/PngMetadata;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/PngMetadata;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/PngMetadata;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/PngMetadata;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int width() {
/*    */     return this.width;
/*    */   }
/*    */   
/*    */   public int height() {
/*    */     return this.height;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\PngMetadata.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */