/*    */ package net.minecraft.test;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class GameTestException extends TestException {
/*    */   protected final Text message;
/*    */   protected final int tick;
/*    */   
/*    */   public GameTestException(Text message, int tick) {
/* 10 */     super(message.getString());
/* 11 */     this.message = message;
/* 12 */     this.tick = tick;
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getText() {
/* 17 */     return (Text)Text.translatable("test.error.tick", new Object[] { this.message, Integer.valueOf(this.tick) });
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 21 */     return getText().getString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\GameTestException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */