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
/*     */ public final class NbtIntArray
/*     */   implements AbstractNbtList
/*     */ {
/*     */   private static final int SIZE = 24;
/*     */   
/*     */   public static final NbtType<NbtIntArray> TYPE = new NbtType.OfVariableSize<NbtIntArray>()
/*     */     {
/*     */       public NbtIntArray read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  23 */         return new NbtIntArray(readIntArray(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  28 */         return visitor.visitIntArray(readIntArray(input, tracker));
/*     */       }
/*     */       
/*     */       private static int[] readIntArray(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  32 */         tracker.add(24L);
/*  33 */         int i = input.readInt();
/*  34 */         tracker.add(4L, i);
/*  35 */         int[] is = new int[i];
/*     */         
/*  37 */         for (int j = 0; j < i; j++) {
/*  38 */           is[j] = input.readInt();
/*     */         }
/*     */         
/*  41 */         return is;
/*     */       }
/*     */ 
/*     */       
/*     */       public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  46 */         input.skipBytes(input.readInt() * 4);
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  51 */         return "INT[]";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  56 */         return "TAG_Int_Array";
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   public NbtIntArray(int[] value) {
/*  62 */     this.value = value;
/*     */   }
/*     */   private int[] value;
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  67 */     output.writeInt(this.value.length);
/*     */     
/*  69 */     for (int i : this.value) {
/*  70 */       output.writeInt(i);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  76 */     return 24 + 4 * this.value.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  81 */     return 11;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtIntArray> getNbtType() {
/*  86 */     return TYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  91 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/*  92 */     stringNbtWriter.visitIntArray(this);
/*  93 */     return stringNbtWriter.getString();
/*     */   }
/*     */   
/*     */   public NbtIntArray copy() {
/*  97 */     int[] is = new int[this.value.length];
/*  98 */     System.arraycopy(this.value, 0, is, 0, this.value.length);
/*  99 */     return new NbtIntArray(is);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 103 */     return (this == o) ? true : ((o instanceof NbtIntArray && Arrays.equals(this.value, ((NbtIntArray)o).value)));
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 107 */     return Arrays.hashCode(this.value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int[] getIntArray() {
/* 117 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/* 122 */     visitor.visitIntArray(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 127 */     return this.value.length;
/*     */   }
/*     */   
/*     */   public NbtInt method_10534(int i) {
/* 131 */     return NbtInt.of(this.value[i]);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setElement(int index, NbtElement element) {
/* 136 */     if (element instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)element;
/* 137 */       this.value[index] = abstractNbtNumber.intValue();
/* 138 */       return true; }
/*     */     
/* 140 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addElement(int index, NbtElement element) {
/* 146 */     if (element instanceof AbstractNbtNumber) { AbstractNbtNumber abstractNbtNumber = (AbstractNbtNumber)element;
/* 147 */       this.value = ArrayUtils.add(this.value, index, abstractNbtNumber.intValue());
/* 148 */       return true; }
/*     */     
/* 150 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtInt method_10536(int i) {
/* 155 */     int j = this.value[i];
/* 156 */     this.value = ArrayUtils.remove(this.value, i);
/* 157 */     return NbtInt.of(j);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 162 */     this.value = new int[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<int[]> asIntArray() {
/* 167 */     return (Optional)Optional.of(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 172 */     return visitor.visitIntArray(this.value);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtIntArray.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */