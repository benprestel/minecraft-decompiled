/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.DataOutput;
/*     */ import java.io.IOException;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.visitor.NbtElementVisitor;
/*     */ import net.minecraft.nbt.visitor.StringNbtWriter;
/*     */ 
/*     */ public final class NbtString
/*     */   extends Record
/*     */   implements NbtPrimitive {
/*     */   private final String value;
/*     */   private static final int SIZE = 36;
/*     */   
/*     */   public static final NbtType<NbtString> TYPE = new NbtType.OfVariableSize<NbtString>() {
/*     */       public NbtString read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  19 */         return NbtString.of(readString(dataInput, nbtSizeTracker));
/*     */       }
/*     */ 
/*     */       
/*     */       public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  24 */         return visitor.visitString(readString(input, tracker));
/*     */       }
/*     */       
/*     */       private static String readString(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  28 */         tracker.add(36L);
/*  29 */         String string = input.readUTF();
/*  30 */         tracker.add(2L, string.length());
/*  31 */         return string;
/*     */       }
/*     */ 
/*     */       
/*     */       public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  36 */         NbtString.skip(input);
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCrashReportName() {
/*  41 */         return "STRING";
/*     */       }
/*     */ 
/*     */       
/*     */       public String getCommandFeedbackName() {
/*  46 */         return "TAG_String";
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private static final NbtString EMPTY = new NbtString("");
/*     */   private static final char DOUBLE_QUOTE = '"';
/*     */   private static final char SINGLE_QUOTE = '\'';
/*     */   private static final char BACKSLASH = '\\';
/*     */   private static final char NULL = '\000';
/*     */   
/*     */   @Deprecated(forRemoval = true)
/*     */   public NbtString(String value) {
/*  59 */     this.value = value;
/*     */   }
/*     */   
/*     */   public static void skip(DataInput input) throws IOException {
/*  63 */     input.skipBytes(input.readUnsignedShort());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static NbtString of(String value) {
/*  70 */     return value.isEmpty() ? EMPTY : new NbtString(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void write(DataOutput output) throws IOException {
/*  75 */     output.writeUTF(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/*  80 */     return 36 + 2 * this.value.length();
/*     */   }
/*     */ 
/*     */   
/*     */   public byte getType() {
/*  85 */     return 8;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtType<NbtString> getNbtType() {
/*  90 */     return TYPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  95 */     StringNbtWriter stringNbtWriter = new StringNbtWriter();
/*  96 */     stringNbtWriter.visitString(this);
/*  97 */     return stringNbtWriter.getString();
/*     */   }
/*     */   
/*     */   public NbtString copy() {
/* 101 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<String> asString() {
/* 106 */     return Optional.of(this.value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void accept(NbtElementVisitor visitor) {
/* 111 */     visitor.visitString(this);
/*     */   }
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
/*     */   public static String escape(String value) {
/* 125 */     StringBuilder stringBuilder = new StringBuilder();
/* 126 */     appendEscaped(value, stringBuilder);
/* 127 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public static void appendEscaped(String value, StringBuilder builder) {
/* 131 */     int i = builder.length();
/* 132 */     builder.append(' ');
/* 133 */     char c = Character.MIN_VALUE;
/*     */     
/* 135 */     for (int j = 0; j < value.length(); j++) {
/* 136 */       char d = value.charAt(j);
/* 137 */       if (d == '\\')
/* 138 */       { builder.append("\\\\"); }
/* 139 */       else if (d == '"' || d == '\'')
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 148 */         if (c == '\000') {
/* 149 */           c = (d == '"') ? '\'' : '"';
/*     */         }
/*     */         
/* 152 */         if (c == d) {
/* 153 */           builder.append('\\');
/*     */         }
/*     */         
/* 156 */         builder.append(d); } else { String string = SnbtParsing.escapeSpecialChar(d); if (string != null) { builder.append('\\'); builder.append(string); }
/*     */         else { builder.append(d); }
/*     */          }
/*     */     
/* 160 */     }  if (c == '\000') {
/* 161 */       c = '"';
/*     */     }
/*     */     
/* 164 */     builder.setCharAt(i, c);
/* 165 */     builder.append(c);
/*     */   }
/*     */   
/*     */   public static String method_72226(String string) {
/* 169 */     StringBuilder stringBuilder = new StringBuilder();
/* 170 */     method_72225(string, stringBuilder);
/* 171 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public static void method_72225(String string, StringBuilder stringBuilder) {
/* 175 */     for (int i = 0; i < string.length(); i++) {
/* 176 */       String string2; char c = string.charAt(i);
/* 177 */       switch (c) {
/*     */         case '"':
/*     */         case '\'':
/*     */         case '\\':
/* 181 */           stringBuilder.append('\\');
/* 182 */           stringBuilder.append(c);
/*     */           break;
/*     */         default:
/* 185 */           string2 = SnbtParsing.escapeSpecialChar(c);
/* 186 */           if (string2 != null) {
/* 187 */             stringBuilder.append('\\');
/* 188 */             stringBuilder.append(string2); break;
/*     */           } 
/* 190 */           stringBuilder.append(c);
/*     */           break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(NbtScanner visitor) {
/* 198 */     return visitor.visitString(this.value);
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/nbt/NbtString;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/nbt/NbtString;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object o) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/nbt/NbtString;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/nbt/NbtString;
/*     */     //   0	8	1	o	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public String value() {
/*     */     return this.value;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtString.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */