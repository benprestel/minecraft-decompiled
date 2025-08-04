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
/*    */   implements NbtType.OfFixedSize<NbtInt>
/*    */ {
/*    */   public NbtInt read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/* 18 */     return NbtInt.of(readInt(dataInput, nbtSizeTracker));
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 23 */     return visitor.visitInt(readInt(input, tracker));
/*    */   }
/*    */   
/*    */   private static int readInt(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 27 */     tracker.add(12L);
/* 28 */     return input.readInt();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSizeInBytes() {
/* 33 */     return 4;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 38 */     return "INT";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 43 */     return "TAG_Int";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtInt$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */