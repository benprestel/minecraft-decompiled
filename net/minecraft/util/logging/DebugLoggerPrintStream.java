/*    */ package net.minecraft.util.logging;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.OutputStream;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class DebugLoggerPrintStream extends LoggerPrintStream {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   public DebugLoggerPrintStream(String string, OutputStream outputStream) {
/* 11 */     super(string, outputStream);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void log(String message) {
/* 16 */     StackTraceElement[] stackTraceElements = Thread.currentThread().getStackTrace();
/* 17 */     StackTraceElement stackTraceElement = stackTraceElements[Math.min(3, stackTraceElements.length)];
/* 18 */     LOGGER.info("[{}]@.({}:{}): {}", new Object[] { this.name, stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()), message });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\DebugLoggerPrintStream.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */