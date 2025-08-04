/*     */ package net.minecraft.nbt;
/*     */ 
/*     */ import java.io.DataInput;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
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
/*     */ class null
/*     */   implements NbtType.OfVariableSize<NbtList>
/*     */ {
/*     */   public NbtList read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/*  36 */     nbtSizeTracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  45 */       return readList(dataInput, nbtSizeTracker);
/*     */     } finally {
/*     */       nbtSizeTracker.popStack();
/*     */     }  } private static NbtList readList(DataInput input, NbtSizeTracker tracker) throws IOException {
/*  49 */     tracker.add(36L);
/*  50 */     byte b = input.readByte();
/*  51 */     int i = method_72224(input);
/*  52 */     if (b == 0 && i > 0) {
/*  53 */       throw new InvalidNbtException("Missing type on ListTag");
/*     */     }
/*  55 */     tracker.add(4L, i);
/*  56 */     NbtType<?> nbtType = NbtTypes.byId(b);
/*  57 */     NbtList nbtList = new NbtList(new ArrayList<>(i));
/*     */     
/*  59 */     for (int j = 0; j < i; j++) {
/*  60 */       nbtList.unwrapAndAdd((NbtElement)nbtType.read(input, tracker));
/*     */     }
/*     */     
/*  63 */     return nbtList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/*  69 */     tracker.pushStack();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  78 */       return scanList(input, visitor, tracker);
/*     */     } finally {
/*     */       tracker.popStack();
/*     */     } 
/*  82 */   } private static NbtScanner.Result scanList(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException { tracker.add(36L);
/*  83 */     NbtType<?> nbtType = NbtTypes.byId(input.readByte());
/*  84 */     int i = method_72224(input);
/*  85 */     switch (NbtList.null.field_36245[visitor.visitListMeta(nbtType, i).ordinal()]) {
/*     */       case 1:
/*  87 */         return NbtScanner.Result.HALT;
/*     */       case 2:
/*  89 */         nbtType.skip(input, i, tracker);
/*  90 */         return visitor.endNested();
/*     */     } 
/*  92 */     tracker.add(4L, i);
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
/*     */     int j;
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
/* 127 */     for (j = 0; j < i; ) { switch (NbtList.null.field_36246[visitor.startListItem(nbtType, j).ordinal()]) { case 1: return NbtScanner.Result.HALT;case 2: nbtType.skip(input, tracker); break;case 3: nbtType.skip(input, tracker); break;default: switch (NbtList.null.field_36245[nbtType.doAccept(input, visitor, tracker).ordinal()]) { case 1: return NbtScanner.Result.HALT;case 2: break; }  break; }  j++; }
/*     */     
/*     */     int k = i - 1 - j;
/*     */     if (k > 0)
/*     */       nbtType.skip(input, k, tracker); 
/*     */     return visitor.endNested(); } private static int method_72224(DataInput dataInput) throws IOException {
/* 133 */     int i = dataInput.readInt();
/* 134 */     if (i < 0) {
/* 135 */       throw new InvalidNbtException("ListTag length cannot be negative: " + i);
/*     */     }
/* 137 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 143 */     tracker.pushStack();
/*     */     
/*     */     try {
/* 146 */       NbtType<?> nbtType = NbtTypes.byId(input.readByte());
/* 147 */       int i = input.readInt();
/* 148 */       nbtType.skip(input, i, tracker);
/*     */     } finally {
/* 150 */       tracker.popStack();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCrashReportName() {
/* 156 */     return "LIST";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getCommandFeedbackName() {
/* 161 */     return "TAG_List";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtList$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */