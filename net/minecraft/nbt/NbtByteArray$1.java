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
/*    */   implements NbtType.OfVariableSize<NbtByteArray>
/*    */ {
/*    */   public NbtByteArray read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/* 23 */     return new NbtByteArray(readByteArray(dataInput, nbtSizeTracker));
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 28 */     return visitor.visitByteArray(readByteArray(input, tracker));
/*    */   }
/*    */   
/*    */   private static byte[] readByteArray(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 32 */     tracker.add(24L);
/* 33 */     int i = input.readInt();
/* 34 */     tracker.add(1L, i);
/* 35 */     byte[] bs = new byte[i];
/* 36 */     input.readFully(bs);
/* 37 */     return bs;
/*    */   }
/*    */ 
/*    */   
/*    */   public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 42 */     input.skipBytes(input.readInt() * 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 47 */     return "BYTE[]";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 52 */     return "TAG_Byte_Array";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtByteArray$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */