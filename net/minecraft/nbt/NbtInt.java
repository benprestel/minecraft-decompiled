/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ 
/*     */ public final class NbtInt
/*     */   extends Record
/*     */   implements AbstractNbtNumber {
/*     */   private final int value;
/*     */   private static final int SIZE = 12;
/*     */   
/*     */   public static final NbtType<NbtInt> TYPE = new NbtType.OfFixedSize<NbtInt>() {
/*     */       public NbtInt read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  18 */         return NbtInt.of(readInt(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  23 */         return visitor.visitInt(readInt(input, tracker));
/*     */       }
/*     */       
/*     */       private static int readInt(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  27 */         tracker.add(12L);
/*  28 */         return input.readInt();
/*     */       }
/*     */ 
/*     */       
/*     */       public int getSizeInBytes() {
/*  33 */         return 4;
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  38 */         return "INT";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  43 */         return "TAG_Int";
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public NbtInt(int value) {
/*  51 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtInt of(int value) {
/*  58 */     return (value >= -128 && value <= 1024) ? Cache.VALUES[value - -128] : new NbtInt(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  63 */     output.writeInt(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  68 */     return 12;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  73 */     return 3;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtInt> getNbtType() {
/*  78 */     return TYPE;
/*     */   }
/*     */   
/*     */   public NbtInt copy() {
/*  82 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/*  87 */     visitor.visitInt(this);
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
/* 102 */     return (short)(this.value & 0xFFFF);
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
/* 122 */     return Integer.valueOf(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 127 */     return visitor.visitInt(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 132 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 133 */     stringNbtWriter.visitInt(this);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/NbtInt;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/nbt/NbtInt;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/NbtInt;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/nbt/NbtInt;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public int value() {
/*     */     return this.value;
/*     */   }
/*     */   
/*     */   private static class Cache {
/*     */     private static final int MAX = 1024;
/*     */     private static final int MIN = -128;
/*     */     static final NbtInt[] VALUES;
/*     */     
/*     */     static {
/*     */       int i;
/*     */       for (VALUES = new NbtInt[1153], i = 0; i < VALUES.length; i++)
/*     */         VALUES[i] = new NbtInt(-128 + i); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtInt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */