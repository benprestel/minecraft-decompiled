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
/*     */ public final class NbtFloat
/*     */   extends Record
/*     */   implements AbstractNbtNumber
/*     */ {
/*     */   private final float value;
/*     */   private static final int SIZE = 12;
/*     */   public static final NbtFloat ZERO = new NbtFloat(0.0F);
/*     */   
/*     */   public static final NbtType<NbtFloat> TYPE = new NbtType.OfFixedSize<NbtFloat>()
/*     */     {
/*     */       public NbtFloat read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  23 */         return NbtFloat.of(readFloat(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  28 */         return visitor.visitFloat(readFloat(input, tracker));
/*     */       }
/*     */       
/*     */       private static float readFloat(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  32 */         tracker.add(12L);
/*  33 */         return input.readFloat();
/*     */       }
/*     */ 
/*     */       
/*     */       public int getSizeInBytes() {
/*  38 */         return 4;
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  43 */         return "FLOAT";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  48 */         return "TAG_Float";
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public NbtFloat(float value) {
/*  56 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtFloat of(float value) {
/*  63 */     return (value == 0.0F) ? ZERO : new NbtFloat(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  68 */     output.writeFloat(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  73 */     return 12;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  78 */     return 5;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtFloat> getNbtType() {
/*  83 */     return TYPE;
/*     */   }
/*     */   
/*     */   public NbtFloat copy() {
/*  87 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/*  92 */     visitor.visitFloat(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public long longValue() {
/*  97 */     return (long)this.value;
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
/* 122 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public Number numberValue() {
/* 127 */     return Float.valueOf(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 132 */     return visitor.visitFloat(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 137 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/* 138 */     stringNbtWriter.visitFloat(this);
/* 139 */     return stringNbtWriter.getString();
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/NbtFloat;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/nbt/NbtFloat;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/NbtFloat;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/nbt/NbtFloat;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public float value() {
/*     */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtFloat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */