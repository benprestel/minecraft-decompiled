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
/*    */   implements NbtType.OfVariableSize<NbtString>
/*    */ {
/*    */   public NbtString read(DataInput dataInput, NbtSizeTracker nbtSizeTracker) throws IOException {
/* 19 */     return NbtString.of(readString(dataInput, nbtSizeTracker));
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException {
/* 24 */     return visitor.visitString(readString(input, tracker));
/*    */   }
/*    */   
/*    */   private static String readString(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 28 */     tracker.add(36L);
/* 29 */     String string = input.readUTF();
/* 30 */     tracker.add(2L, string.length());
/* 31 */     return string;
/*    */   }
/*    */ 
/*    */   
/*    */   public void skip(DataInput input, NbtSizeTracker tracker) throws IOException {
/* 36 */     NbtString.skip(input);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCrashReportName() {
/* 41 */     return "STRING";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCommandFeedbackName() {
/* 46 */     return "TAG_String";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\NbtString$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */