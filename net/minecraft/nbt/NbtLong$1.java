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
/*    */ class null
/*    */   implements NbtType.OfFixedSize<NbtLong>
/*    */ {
/*    */   public NbtLong read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/* 18 */     return NbtLong.of(readLong(dataInput, nbtSizeTracker));
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 23 */     return visitor.visitLong(readLong(input, tracker));
/*    */   }
/*    */   
/*    */   private static long readLong(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 27 */     tracker.add(16L);
/* 28 */     return input.readLong();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSizeInBytes() {
/* 33 */     return 8;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 38 */     return "LONG";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 43 */     return "TAG_Long";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtLong$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */