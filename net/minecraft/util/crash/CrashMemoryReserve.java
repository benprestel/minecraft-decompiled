/*    */ package net.minecraft.util.crash;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CrashMemoryReserve {
/*    */   @Nullable
/*    */   private static byte[] reservedMemory;
/*    */   
/*    */   public static void reserveMemory() {
/* 10 */     reservedMemory = new byte[10485760];
/*    */   }
/*    */   
/*    */   public static void releaseMemory() {
/* 14 */     if (reservedMemory != null) {
/* 15 */       reservedMemory = null;
/*    */       
/*    */       try {
/* 18 */         System.gc();
/* 19 */         System.gc();
/* 20 */         System.gc();
/* 21 */       } catch (Throwable throwable) {}
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\crash\CrashMemoryReserve.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */