/*    */ package net.minecraft.test;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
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
/*    */   implements TestListener
/*    */ {
/*    */   null(TestSet testSet, Consumer consumer) {}
/*    */   
/*    */   public void onStarted(GameTestState test) {}
/*    */   
/*    */   public void onPassed(GameTestState test, TestRunContext context) {}
/*    */   
/*    */   public void onFailed(GameTestState test, TestRunContext context) {
/* 46 */     this.field_25304.accept(test);
/*    */   }
/*    */   
/*    */   public void onRetry(GameTestState lastState, GameTestState nextState, TestRunContext context) {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestSet$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */