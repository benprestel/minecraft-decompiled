/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ 
/*     */ public final class NbtByte
/*     */   extends Record
/*     */   implements AbstractNbtNumber {
/*     */   private final byte value;
/*     */   private static final int SIZE = 9;
/*     */   
/*     */   public static final NbtType<NbtByte> TYPE = new NbtType.OfFixedSize<NbtByte>() {
/*     */       public NbtByte read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  18 */         return NbtByte.of(readByte(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  23 */         return visitor.visitByte(readByte(input, tracker));
/*     */       }
/*     */       
/*     */       private static byte readByte(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  27 */         tracker.add(9L);
/*  28 */         return input.readByte();
/*     */       }
/*     */ 
/*     */       
/*     */       public int getSizeInBytes() {
/*  33 */         return 1;
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  38 */         return "BYTE";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  43 */         return "TAG_Byte";
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final NbtByte ZERO = of((byte)0);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final NbtByte ONE = of((byte)1);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public NbtByte(byte value) {
/*  63 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtByte of(byte value) {
/*  72 */     return Cache.VALUES[128 + value];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtByte of(boolean value) {
/*  79 */     return value ? ONE : ZERO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  84 */     output.writeByte(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  89 */     return 9;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  94 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtByte> getNbtType() {
/*  99 */     return TYPE;
/*     */   }
/*     */   
/*     */   public NbtByte copy() {
/* 103 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/* 108 */     visitor.visitByte(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public long longValue() {
/* 113 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public int intValue() {
/* 118 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public short shortValue() {
/* 123 */     return (short)this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte byteValue() {
/* 128 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public double doubleValue() {
/* 133 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public float floatValue() {
/* 138 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public Number numberValue() {
/* 143 */     return Byte.valueOf(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 148 */     return visitor.visitByte(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 153 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 154 */     stringNbtWriter.visitByte(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 168 */     return stringNbtWriter.getString();
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/NbtByte;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/nbt/NbtByte;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/NbtByte;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/nbt/NbtByte;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public byte value() {
/*     */     return this.value;
/*     */   }
/*     */   
/*     */   private static class Cache {
/*     */     static final NbtByte[] VALUES;
/*     */     
/*     */     static {
/*     */       int i;
/*     */       for (VALUES = new NbtByte[256], i = 0; i < VALUES.length; i++)
/*     */         VALUES[i] = new NbtByte((byte)(i - 128)); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtByte.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */