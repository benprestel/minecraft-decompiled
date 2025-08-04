/*    */ package net.minecraft.util;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ 
/*    */ public class TextifiedException
/*    */   extends Exception
/*    */ {
/*    */   private final Text messageText;
/*    */   
/*    */   public TextifiedException(Text messageText) {
/* 12 */     super(messageText.getString());
/* 13 */     this.messageText = messageText;
/*    */   }
/*    */   
/*    */   public TextifiedException(Text messageText, Throwable cause) {
/* 17 */     super(messageText.getString(), cause);
/* 18 */     this.messageText = messageText;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Text getMessageText() {
/* 25 */     return this.messageText;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\TextifiedException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */