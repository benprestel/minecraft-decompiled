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
/*    */   implements NbtType.OfFixedSize<NbtFloat>
/*    */ {
/*    */   public NbtFloat read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/* 23 */     return NbtFloat.of(readFloat(dataInput, nbtSizeTracker));
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 28 */     return visitor.visitFloat(readFloat(input, tracker));
/*    */   }
/*    */   
/*    */   private static float readFloat(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 32 */     tracker.add(12L);
/* 33 */     return input.readFloat();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSizeInBytes() {
/* 38 */     return 4;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 43 */     return "FLOAT";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 48 */     return "TAG_Float";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtFloat$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */