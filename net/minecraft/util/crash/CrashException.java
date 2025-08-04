/*    */ package net.minecraft.util.crash;
/*    */ 
/*    */ public class CrashException extends RuntimeException {
/*    */   private final CrashReport report;
/*    */   
/*    */   public CrashException(CrashReport report) {
/*  7 */     this.report = report;
/*    */   }
/*    */   
/*    */   public CrashReport getReport() {
/* 11 */     return this.report;
/*    */   }
/*    */   
/*    */   public Throwable getCause() {
/* 15 */     return this.report.getCause();
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 19 */     return this.report.getMessage();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\crash\CrashException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */