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
/*     */ public final class NbtLongArray
/*     */   implements AbstractNbtList
/*     */ {
/*     */   private static final int SIZE = 24;
/*     */   
/*     */   public static final NbtType<NbtLongArray> TYPE = new NbtType.OfVariableSize<NbtLongArray>()
/*     */     {
/*     */       public NbtLongArray read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  23 */         return new NbtLongArray(readLongArray(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  28 */         return visitor.visitLongArray(readLongArray(input, tracker));
/*     */       }
/*     */       
/*     */       private static long[] readLongArray(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  32 */         tracker.add(24L);
/*  33 */         int i = input.readInt();
/*  34 */         tracker.add(8L, i);
/*  35 */         long[] ls = new long[i];
/*     */         
/*  37 */         for (int j = 0; j < i; j++) {
/*  38 */           ls[j] = input.readLong();
/*     */         }
/*     */         
/*  41 */         return ls;
/*     */       }
/*     */ 
/*     */       
/*     */       public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  46 */         input.skipBytes(input.readInt() * 8);
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  51 */         return "LONG[]";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  56 */         return "TAG_Long_Array";
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   public NbtLongArray(long[] value) {
/*  62 */     this.value = value;
/*     */   }
/*     */   private long[] value;
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  67 */     output.writeInt(this.value.length);
/*     */     
/*  69 */     for (long l : this.value) {
/*  70 */       output.writeLong(l);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  76 */     return 24 + 8 * this.value.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  81 */     return 12;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtLongArray> getNbtType() {
/*  86 */     return TYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  91 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/*  92 */     stringNbtWriter.visitLongArray(this);
/*  93 */     return stringNbtWriter.getString();
/*     */   }
/*     */   
/*     */   public NbtLongArray copy() {
/*  97 */     long[] ls = new long[this.value.length];
/*  98 */     System.arraycopy(this.value, 0, ls, 0, this.value.length);
/*  99 */     return new NbtLongArray(ls);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 103 */     return (this == o) ? true : ((o instanceof NbtLongArray && Arrays.equals(this.value, ((NbtLongArray)o).value)));
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 107 */     return Arrays.hashCode(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/* 112 */     visitor.visitLongArray(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long[] getLongArray() {
/* 122 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 127 */     return this.value.length;
/*     */   }
/*     */   
/*     */   public NbtLong method_10534(int i) {
/* 131 */     return NbtLong.of(this.value[i]);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setElement(int index, NbtElement element) {
/* 136 */     if (element instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)element;
/* 137 */       this.value[index] = abstractNbtNumber.longValue();
/* 138 */       return true; }
/*     */     
/* 140 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addElement(int index, NbtElement element) {
/* 146 */     if (element instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)element;
/* 147 */       this.value = ArrayUtils.add(this.value, index, abstractNbtNumber.longValue());
/* 148 */       return true; }
/*     */     
/* 150 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtLong method_10536(int i) {
/* 155 */     long l = this.value[i];
/* 156 */     this.value = ArrayUtils.remove(this.value, i);
/* 157 */     return NbtLong.of(l);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 162 */     this.value = new long[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<long[]> asLongArray() {
/* 167 */     return (Optional)Optional.of(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 172 */     return visitor.visitLongArray(this.value);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtLongArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */