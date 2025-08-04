/*    */ package net.minecraft.test;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class TickLimitExceededException extends TestException {
/*    */   protected final Text message;
/*    */   
/*    */   public TickLimitExceededException(Text message) {
/*  9 */     super(message.getString());
/* 10 */     this.message = message;
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getText() {
/* 15 */     return this.message;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TickLimitExceededException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */