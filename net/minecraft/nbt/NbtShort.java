/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ 
/*     */ public final class NbtShort
/*     */   extends Record
/*     */   implements AbstractNbtNumber {
/*     */   private final short value;
/*     */   private static final int SIZE = 10;
/*     */   
/*     */   public static final NbtType<NbtShort> TYPE = new NbtType.OfFixedSize<NbtShort>() {
/*     */       public NbtShort read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  18 */         return NbtShort.of(readShort(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  23 */         return visitor.visitShort(readShort(input, tracker));
/*     */       }
/*     */       
/*     */       private static short readShort(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  27 */         tracker.add(10L);
/*  28 */         return input.readShort();
/*     */       }
/*     */ 
/*     */       
/*     */       public int getSizeInBytes() {
/*  33 */         return 2;
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  38 */         return "SHORT";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  43 */         return "TAG_Short";
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public NbtShort(short value) {
/*  51 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtShort of(short value) {
/*  58 */     return (value >= -128 && value <= 1024) ? Cache.VALUES[value - -128] : new NbtShort(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  63 */     output.writeShort(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  68 */     return 10;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  73 */     return 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtShort> getNbtType() {
/*  78 */     return TYPE;
/*     */   }
/*     */   
/*     */   public NbtShort copy() {
/*  82 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/*  87 */     visitor.visitShort(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public long longValue() {
/*  92 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public int intValue() {
/*  97 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public short shortValue() {
/* 102 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte byteValue() {
/* 107 */     return (byte)(this.value & 0xFF);
/*     */   }
/*     */ 
/*     */   
/*     */   public double doubleValue() {
/* 112 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public float floatValue() {
/* 117 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public Number numberValue() {
/* 122 */     return Short.valueOf(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 127 */     return visitor.visitShort(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 132 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 133 */     stringNbtWriter.visitShort(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/NbtShort;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/nbt/NbtShort;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/NbtShort;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/nbt/NbtShort;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public short value() {
/*     */     return this.value;
/*     */   }
/*     */   
/*     */   private static class Cache {
/*     */     private static final int MAX = 1024;
/*     */     private static final int MIN = -128;
/*     */     static final NbtShort[] VALUES;
/*     */     
/*     */     static {
/*     */       int i;
/*     */       for (VALUES = new NbtShort[1153], i = 0; i < VALUES.length; i++)
/*     */         VALUES[i] = new NbtShort((short)(-128 + i)); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtShort.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */