/*     */ package net.minecraft.nbt.visitor;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.nbt.NbtByte;
/*     */ import net.minecraft.nbt.NbtByteArray;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtDouble;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtEnd;
/*     */ import net.minecraft.nbt.NbtFloat;
/*     */ import net.minecraft.nbt.NbtInt;
/*     */ import net.minecraft.nbt.NbtIntArray;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtLong;
/*     */ import net.minecraft.nbt.NbtLongArray;
/*     */ import net.minecraft.nbt.NbtShort;
/*     */ import net.minecraft.nbt.NbtString;
/*     */ 
/*     */ public class StringNbtWriter
/*     */   implements NbtElementVisitor
/*     */ {
/*     */   private static final Pattern QUOTATION_UNNECESSARY_PATTERN = Pattern.compile("[A-Za-z._]+[A-Za-z0-9._+-]*");
/*     */   private final StringBuilder result = new StringBuilder();
/*     */   
/*     */   public String getString() {
/*  30 */     return this.result.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitString(NbtString element) {
/*  35 */     this.result.append(NbtString.escape(element.value()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitByte(NbtByte element) {
/*  40 */     this.result.append(element.value()).append('b');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitShort(NbtShort element) {
/*  45 */     this.result.append(element.value()).append('s');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitInt(NbtInt element) {
/*  50 */     this.result.append(element.value());
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLong(NbtLong element) {
/*  55 */     this.result.append(element.value()).append('L');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitFloat(NbtFloat element) {
/*  60 */     this.result.append(element.value()).append('f');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitDouble(NbtDouble element) {
/*  65 */     this.result.append(element.value()).append('d');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitByteArray(NbtByteArray element) {
/*  70 */     this.result.append("[B;");
/*  71 */     byte[] bs = element.getByteArray();
/*     */     
/*  73 */     for (int i = 0; i < bs.length; i++) {
/*  74 */       if (i != 0) {
/*  75 */         this.result.append(',');
/*     */       }
/*     */       
/*  78 */       this.result.append(bs[i]).append('B');
/*     */     } 
/*     */     
/*  81 */     this.result.append(']');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitIntArray(NbtIntArray element) {
/*  86 */     this.result.append("[I;");
/*  87 */     int[] is = element.getIntArray();
/*     */     
/*  89 */     for (int i = 0; i < is.length; i++) {
/*  90 */       if (i != 0) {
/*  91 */         this.result.append(',');
/*     */       }
/*     */       
/*  94 */       this.result.append(is[i]);
/*     */     } 
/*     */     
/*  97 */     this.result.append(']');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitLongArray(NbtLongArray element) {
/* 102 */     this.result.append("[L;");
/* 103 */     long[] ls = element.getLongArray();
/*     */     
/* 105 */     for (int i = 0; i < ls.length; i++) {
/* 106 */       if (i != 0) {
/* 107 */         this.result.append(',');
/*     */       }
/*     */       
/* 110 */       this.result.append(ls[i]).append('L');
/*     */     } 
/*     */     
/* 113 */     this.result.append(']');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitList(NbtList element) {
/* 118 */     this.result.append('[');
/*     */     
/* 120 */     for (int i = 0; i < element.size(); i++) {
/* 121 */       if (i != 0) {
/* 122 */         this.result.append(',');
/*     */       }
/*     */       
/* 125 */       element.method_10534(i).accept(this);
/*     */     } 
/*     */     
/* 128 */     this.result.append(']');
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitCompound(NbtCompound compound) {
/* 133 */     this.result.append('{');
/* 134 */     List<Map.Entry<String, NbtElement>> list = new ArrayList<>(compound.entrySet());
/* 135 */     list.sort((Comparator)Map.Entry.comparingByKey());
/*     */     
/* 137 */     for (int i = 0; i < list.size(); i++) {
/* 138 */       Map.Entry<String, NbtElement> entry = list.get(i);
/* 139 */       if (i != 0) {
/* 140 */         this.result.append(',');
/*     */       }
/*     */       
/* 143 */       append(entry.getKey());
/* 144 */       this.result.append(':');
/* 145 */       ((NbtElement)entry.getValue()).accept(this);
/*     */     } 
/*     */     
/* 148 */     this.result.append('}');
/*     */   }
/*     */   
/*     */   private void append(String string) {
/* 152 */     if (!string.equalsIgnoreCase("true") && !string.equalsIgnoreCase("false") && QUOTATION_UNNECESSARY_PATTERN.matcher(string).matches()) {
/* 153 */       this.result.append(string);
/*     */     } else {
/* 155 */       NbtString.appendEscaped(string, this.result);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void visitEnd(NbtEnd element) {
/* 161 */     this.result.append("END");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\visitor\StringNbtWriter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */