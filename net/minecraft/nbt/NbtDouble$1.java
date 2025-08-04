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
/*    */   implements NbtType.OfFixedSize<NbtDouble>
/*    */ {
/*    */   public NbtDouble read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/* 23 */     return NbtDouble.of(readDouble(dataInput, nbtSizeTracker));
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 28 */     return visitor.visitDouble(readDouble(input, tracker));
/*    */   }
/*    */   
/*    */   private static double readDouble(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 32 */     tracker.add(16L);
/* 33 */     return input.readDouble();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSizeInBytes() {
/* 38 */     return 8;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 43 */     return "DOUBLE";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 48 */     return "TAG_Double";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtDouble$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */