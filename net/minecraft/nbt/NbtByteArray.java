/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import java.util.Arrays;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ import org.apache.commons.lang3.ArrayUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class NbtByteArray
/*     */   implements AbstractNbtList
/*     */ {
/*     */   private static final int SIZE = 24;
/*     */   
/*     */   public static final NbtType<NbtByteArray> TYPE = new NbtType.OfVariableSize<NbtByteArray>()
/*     */     {
/*     */       public NbtByteArray read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  23 */         return new NbtByteArray(readByteArray(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  28 */         return visitor.visitByteArray(readByteArray(input, tracker));
/*     */       }
/*     */       
/*     */       private static byte[] readByteArray(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  32 */         tracker.add(24L);
/*  33 */         int i = input.readInt();
/*  34 */         tracker.add(1L, i);
/*  35 */         byte[] bs = new byte[i];
/*  36 */         input.readFully(bs);
/*  37 */         return bs;
/*     */       }
/*     */ 
/*     */       
/*     */       public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  42 */         input.skipBytes(input.readInt() * 1);
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  47 */         return "BYTE[]";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  52 */         return "TAG_Byte_Array";
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   public NbtByteArray(byte[] value) {
/*  58 */     this.value = value;
/*     */   }
/*     */   private byte[] value;
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  63 */     output.writeInt(this.value.length);
/*  64 */     output.write(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  69 */     return 24 + 1 * this.value.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  74 */     return 7;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtByteArray> getNbtType() {
/*  79 */     return TYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  84 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/*  85 */     stringNbtWriter.visitByteArray(this);
/*  86 */     return stringNbtWriter.getString();
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtElement copy() {
/*  91 */     byte[] bs = new byte[this.value.length];
/*  92 */     System.arraycopy(this.value, 0, bs, 0, this.value.length);
/*  93 */     return new NbtByteArray(bs);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  97 */     return (this == o) ? true : ((o instanceof NbtByteArray && Arrays.equals(this.value, ((NbtByteArray)o).value)));
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 101 */     return Arrays.hashCode(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/* 106 */     visitor.visitByteArray(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public byte[] getByteArray() {
/* 116 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 121 */     return this.value.length;
/*     */   }
/*     */   
/*     */   public NbtByte method_10534(int i) {
/* 125 */     return NbtByte.of(this.value[i]);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setElement(int index, NbtElement element) {
/* 130 */     if (element instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)element;
/* 131 */       this.value[index] = abstractNbtNumber.byteValue();
/* 132 */       return true; }
/*     */     
/* 134 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addElement(int index, NbtElement element) {
/* 140 */     if (element instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)element;
/* 141 */       this.value = ArrayUtils.add(this.value, index, abstractNbtNumber.byteValue());
/* 142 */       return true; }
/*     */     
/* 144 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtByte method_10536(int i) {
/* 149 */     byte b = this.value[i];
/* 150 */     this.value = ArrayUtils.remove(this.value, i);
/* 151 */     return NbtByte.of(b);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 156 */     this.value = new byte[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<byte[]> asByteArray() {
/* 161 */     return (Optional)Optional.of(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 166 */     return visitor.visitByteArray(this.value);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtByteArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */