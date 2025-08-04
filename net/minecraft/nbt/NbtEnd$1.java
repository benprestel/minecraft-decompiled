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
/*    */ class null
/*    */   implements NbtType<NbtEnd>
/*    */ {
/*    */   public NbtEnd read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) {
/* 19 */     nbtSizeTracker.add(8L);
/* 20 */     return NbtEnd.INSTANCE;
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) {
/* 25 */     tracker.add(8L);
/* 26 */     return visitor.visitEnd();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void skip(DataInput input, int count, NbtSizeTracker tracker) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void skip(DataInput input, NbtSizeTracker tracker) {}
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 39 */     return "END";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 44 */     return "TAG_End";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtEnd$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */