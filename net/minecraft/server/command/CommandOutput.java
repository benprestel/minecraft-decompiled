/*    */ package net.minecraft.server.command;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface CommandOutput
/*    */ {
/*    */   public static final CommandOutput DUMMY = new CommandOutput()
/*    */     {
/*    */       public void sendMessage(Text message) {}
/*    */       
/*    */       public boolean shouldReceiveFeedback() {
/* 16 */         return false;
/*    */       }
/*    */ 
/*    */       
/*    */       public boolean shouldTrackOutput() {
/* 21 */         return false;
/*    */       }
/*    */ 
/*    */       
/*    */       public boolean shouldBroadcastConsoleToOps() {
/* 26 */         return false;
/*    */       }
/*    */     };
/*    */ 
/*    */ 
/*    */   
/*    */   void sendMessage(Text paramText);
/*    */ 
/*    */   
/*    */   boolean shouldReceiveFeedback();
/*    */ 
/*    */   
/*    */   boolean shouldTrackOutput();
/*    */ 
/*    */   
/*    */   boolean shouldBroadcastConsoleToOps();
/*    */ 
/*    */   
/*    */   default boolean cannotBeSilenced() {
/* 45 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\CommandOutput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */