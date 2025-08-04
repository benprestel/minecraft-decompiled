/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ 
/*     */ public final class NbtDouble
/*     */   extends Record
/*     */   implements AbstractNbtNumber
/*     */ {
/*     */   private final double value;
/*     */   private static final int SIZE = 16;
/*     */   public static final NbtDouble ZERO = new NbtDouble(0.0D);
/*     */   
/*     */   public static final NbtType<NbtDouble> TYPE = new NbtType.OfFixedSize<NbtDouble>()
/*     */     {
/*     */       public NbtDouble read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  23 */         return NbtDouble.of(readDouble(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  28 */         return visitor.visitDouble(readDouble(input, tracker));
/*     */       }
/*     */       
/*     */       private static double readDouble(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  32 */         tracker.add(16L);
/*  33 */         return input.readDouble();
/*     */       }
/*     */ 
/*     */       
/*     */       public int getSizeInBytes() {
/*  38 */         return 8;
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  43 */         return "DOUBLE";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  48 */         return "TAG_Double";
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public NbtDouble(double value) {
/*  56 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtDouble of(double value) {
/*  63 */     return (value == 0.0D) ? ZERO : new NbtDouble(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  68 */     output.writeDouble(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  73 */     return 16;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  78 */     return 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtDouble> getNbtType() {
/*  83 */     return TYPE;
/*     */   }
/*     */   
/*     */   public NbtDouble copy() {
/*  87 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/*  92 */     visitor.visitDouble(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public long longValue() {
/*  97 */     return (long)Math.floor(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int intValue() {
/* 102 */     return MathHelper.floor(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public short shortValue() {
/* 107 */     return (short)(MathHelper.floor(this.value) & 0xFFFF);
/*     */   }
/*     */ 
/*     */   
/*     */   public byte byteValue() {
/* 112 */     return (byte)(MathHelper.floor(this.value) & 0xFF);
/*     */   }
/*     */ 
/*     */   
/*     */   public double doubleValue() {
/* 117 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public float floatValue() {
/* 122 */     return (float)this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public Number numberValue() {
/* 127 */     return Double.valueOf(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 132 */     return visitor.visitDouble(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 137 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 138 */     stringNbtWriter.visitDouble(this);
/* 139 */     return stringNbtWriter.getString();
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/NbtDouble;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/nbt/NbtDouble;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/NbtDouble;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/nbt/NbtDouble;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public double value() {
/*     */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtDouble.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */