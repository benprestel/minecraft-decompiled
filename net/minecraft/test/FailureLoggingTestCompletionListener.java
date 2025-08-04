/*    */ package net.minecraft.test;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.util.Util;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class FailureLoggingTestCompletionListener
/*    */   implements TestCompletionListener {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public void onTestFailed(GameTestState test) {
/* 12 */     String string = test.getPos().toShortString();
/* 13 */     if (test.isRequired()) {
/* 14 */       LOGGER.error("{} failed at {}! {}", new Object[] { test.getId(), string, Util.getInnermostMessage(test.getThrowable()) });
/*    */     } else {
/* 16 */       LOGGER.warn("(optional) {} failed at {}. {}", new Object[] { test.getId(), string, Util.getInnermostMessage(test.getThrowable()) });
/*    */     } 
/*    */   }
/*    */   
/*    */   public void onTestPassed(GameTestState test) {}
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\FailureLoggingTestCompletionListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */