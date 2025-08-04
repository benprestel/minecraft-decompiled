/*    */ package net.minecraft.test;
/*    */ 
/*    */ class NotEnoughSuccessesError extends Throwable {
/*    */   public NotEnoughSuccessesError(int attempts, int successes, GameTestState test) {
/*  5 */     super("Not enough successes: " + successes + " out of " + attempts + " attempts. Required successes: " + test
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 11 */         .getRequiredSuccesses() + ". max attempts: " + test.getMaxAttempts() + ".", test.getThrowable());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\NotEnoughSuccessesError.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */