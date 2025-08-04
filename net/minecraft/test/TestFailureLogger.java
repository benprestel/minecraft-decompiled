/*    */ package net.minecraft.test;
/*    */ 
/*    */ public class TestFailureLogger {
/*    */   private static TestCompletionListener completionListener = new FailureLoggingTestCompletionListener();
/*    */   
/*    */   public static void setCompletionListener(TestCompletionListener listener) {
/*  7 */     completionListener = listener;
/*    */   }
/*    */   
/*    */   public static void failTest(GameTestState test) {
/* 11 */     completionListener.onTestFailed(test);
/*    */   }
/*    */   
/*    */   public static void passTest(GameTestState test) {
/* 15 */     completionListener.onTestPassed(test);
/*    */   }
/*    */   
/*    */   public static void stop() {
/* 19 */     completionListener.onStopped();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestFailureLogger.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */