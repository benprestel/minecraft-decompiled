/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import java.io.DataInput;
/*    */ import java.io.IOException;
/*    */ import net.minecraft.nbt.scanner.NbtScanner;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements NbtType.OfVariableSize<NbtLongArray>
/*    */ {
/*    */   public NbtLongArray read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/* 23 */     return new NbtLongArray(readLongArray(dataInput, nbtSizeTracker));
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 28 */     return visitor.visitLongArray(readLongArray(input, tracker));
/*    */   }
/*    */   
/*    */   private static long[] readLongArray(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 32 */     tracker.add(24L);
/* 33 */     int i = input.readInt();
/* 34 */     tracker.add(8L, i);
/* 35 */     long[] ls = new long[i];
/*    */     
/* 37 */     for (int j = 0; j < i; j++) {
/* 38 */       ls[j] = input.readLong();
/*    */     }
/*    */     
/* 41 */     return ls;
/*    */   }
/*    */ 
/*    */   
/*    */   public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 46 */     input.skipBytes(input.readInt() * 8);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 51 */     return "LONG[]";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 56 */     return "TAG_Long_Array";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtLongArray$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */