/*    */ package net.minecraft.test;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class UnknownTestException extends TestException {
/*    */   private final Throwable throwable;
/*    */   
/*    */   public UnknownTestException(Throwable throwable) {
/*  9 */     super(throwable.getMessage());
/* 10 */     this.throwable = throwable;
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getText() {
/* 15 */     return (Text)Text.translatable("test.error.unknown", new Object[] { this.throwable.getMessage() });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\UnknownTestException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */