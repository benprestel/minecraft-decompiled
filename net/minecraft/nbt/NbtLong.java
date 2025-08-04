/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ 
/*     */ public final class NbtLong
/*     */   extends Record
/*     */   implements AbstractNbtNumber {
/*     */   private final long value;
/*     */   private static final int SIZE = 16;
/*     */   
/*     */   public static final NbtType<NbtLong> TYPE = new NbtType.OfFixedSize<NbtLong>() {
/*     */       public NbtLong read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  18 */         return NbtLong.of(readLong(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  23 */         return visitor.visitLong(readLong(input, tracker));
/*     */       }
/*     */       
/*     */       private static long readLong(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  27 */         tracker.add(16L);
/*  28 */         return input.readLong();
/*     */       }
/*     */ 
/*     */       
/*     */       public int getSizeInBytes() {
/*  33 */         return 8;
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  38 */         return "LONG";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  43 */         return "TAG_Long";
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public NbtLong(long value) {
/*  51 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtLong of(long value) {
/*  58 */     return (value >= -128L && value <= 1024L) ? Cache.VALUES[(int)value - -128] : new NbtLong(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  63 */     output.writeLong(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  68 */     return 16;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  73 */     return 4;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtLong> getNbtType() {
/*  78 */     return TYPE;
/*     */   }
/*     */   
/*     */   public NbtLong copy() {
/*  82 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/*  87 */     visitor.visitLong(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public long longValue() {
/*  92 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public int intValue() {
/*  97 */     return (int)(this.value & 0xFFFFFFFFFFFFFFFFL);
/*     */   }
/*     */ 
/*     */   
/*     */   public short shortValue() {
/* 102 */     return (short)(int)(this.value & 0xFFFFL);
/*     */   }
/*     */ 
/*     */   
/*     */   public byte byteValue() {
/* 107 */     return (byte)(int)(this.value & 0xFFL);
/*     */   }
/*     */ 
/*     */   
/*     */   public double doubleValue() {
/* 112 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public float floatValue() {
/* 117 */     return (float)this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public Number numberValue() {
/* 122 */     return Long.valueOf(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 127 */     return visitor.visitLong(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 132 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 133 */     stringNbtWriter.visitLong(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     return stringNbtWriter.getString();
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/NbtLong;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/nbt/NbtLong;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/NbtLong;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/nbt/NbtLong;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public long value() {
/*     */     return this.value;
/*     */   }
/*     */   
/*     */   private static class Cache {
/*     */     private static final int MAX = 1024;
/*     */     private static final int MIN = -128;
/*     */     static final NbtLong[] VALUES;
/*     */     
/*     */     static {
/*     */       int i;
/*     */       for (VALUES = new NbtLong[1153], i = 0; i < VALUES.length; i++)
/*     */         VALUES[i] = new NbtLong((-128 + i)); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtLong.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */