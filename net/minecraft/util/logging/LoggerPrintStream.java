/*    */ package net.minecraft.util.logging;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.OutputStream;
/*    */ import java.io.PrintStream;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class LoggerPrintStream extends PrintStream {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   protected final String name;
/*    */   
/*    */   public LoggerPrintStream(String name, OutputStream out) {
/* 14 */     super(out);
/* 15 */     this.name = name;
/*    */   }
/*    */   
/*    */   public void println(@Nullable String message) {
/* 19 */     log(message);
/*    */   }
/*    */   
/*    */   public void println(Object object) {
/* 23 */     log(String.valueOf(object));
/*    */   }
/*    */   
/*    */   protected void log(@Nullable String message) {
/* 27 */     LOGGER.info("[{}]: {}", this.name, message);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\LoggerPrintStream.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */