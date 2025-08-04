/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import java.io.DataInput;
/*     */ import java.io.IOException;
/*     */ import java.util.Map;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements NbtType.OfVariableSize<NbtCompound>
/*     */ {
/*     */   public NbtCompound read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  61 */     nbtSizeTracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  70 */       return readCompound(dataInput, nbtSizeTracker);
/*     */     } finally {
/*     */       nbtSizeTracker.popStack();
/*     */     }  } private static NbtCompound readCompound(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  74 */     tracker.add(48L);
/*  75 */     Map<String, NbtElement> map = Maps.newHashMap();
/*     */     
/*     */     byte b;
/*  78 */     while ((b = input.readByte()) != 0) {
/*  79 */       String string = readString(input, tracker);
/*  80 */       NbtElement nbtElement = NbtCompound.read(NbtTypes.byId(b), string, input, tracker);
/*  81 */       if (map.put(string, nbtElement) == null) {
/*  82 */         tracker.add(36L);
/*     */       }
/*     */     } 
/*     */     
/*  86 */     return new NbtCompound(map);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  91 */     tracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 100 */       return scanCompound(input, visitor, tracker);
/*     */     } finally {
/*     */       tracker.popStack();
/*     */     }  } private static NbtScanner.Result scanCompound(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 104 */     tracker.add(48L);
/*     */     
/*     */     byte b;
/*     */     
/* 108 */     while ((b = input.readByte()) != 0) {
/* 109 */       NbtType<?> nbtType = NbtTypes.byId(b);
/* 110 */       switch (NbtCompound.null.field_36243[visitor.visitSubNbtType(nbtType).ordinal()]) {
/*     */         case 1:
/* 112 */           return NbtScanner.Result.HALT;
/*     */         case 2:
/* 114 */           NbtString.skip(input);
/* 115 */           nbtType.skip(input, tracker);
/*     */           break;
/*     */         case 3:
/* 118 */           NbtString.skip(input);
/* 119 */           nbtType.skip(input, tracker);
/*     */           continue;
/*     */       } 
/* 122 */       String string = readString(input, tracker);
/* 123 */       switch (NbtCompound.null.field_36243[visitor.startSubNbt(nbtType, string).ordinal()]) {
/*     */         case 1:
/* 125 */           return NbtScanner.Result.HALT;
/*     */         case 2:
/* 127 */           nbtType.skip(input, tracker);
/*     */           break;
/*     */         case 3:
/* 130 */           nbtType.skip(input, tracker);
/*     */           continue;
/*     */       } 
/* 133 */       tracker.add(36L);
/* 134 */       switch (NbtCompound.null.field_36244[nbtType.doAccept(input, visitor, tracker).ordinal()]) {
/*     */         case 1:
/* 136 */           return NbtScanner.Result.HALT;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     } 
/* 143 */     if (b != 0) {
/* 144 */       while ((b = input.readByte()) != 0) {
/* 145 */         NbtString.skip(input);
/* 146 */         NbtTypes.byId(b).skip(input, tracker);
/*     */       } 
/*     */     }
/*     */     
/* 150 */     return visitor.endNested();
/*     */   }
/*     */   
/*     */   private static String readString(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 154 */     String string = input.readUTF();
/* 155 */     tracker.add(28L);
/* 156 */     tracker.add(2L, string.length());
/* 157 */     return string;
/*     */   }
/*     */ 
/*     */   
/*     */   public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 162 */     tracker.pushStack();
/*     */     
/*     */     try {
/*     */       byte b;
/* 166 */       while ((b = input.readByte()) != 0) {
/* 167 */         NbtString.skip(input);
/* 168 */         NbtTypes.byId(b).skip(input, tracker);
/*     */       } 
/*     */     } finally {
/* 171 */       tracker.popStack();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCrashReportName() {
/* 177 */     return "COMPOUND";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCommandFeedbackName() {
/* 182 */     return "TAG_Compound";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtCompound$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */