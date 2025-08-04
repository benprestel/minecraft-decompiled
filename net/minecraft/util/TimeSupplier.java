/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import java.util.function.LongSupplier;
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface TimeSupplier {
/*    */   long get(TimeUnit paramTimeUnit);
/*    */   
/*    */   public static interface Nanoseconds
/*    */     extends TimeSupplier, LongSupplier {
/*    */     default long get(TimeUnit timeUnit) {
/* 13 */       return timeUnit.convert(getAsLong(), TimeUnit.NANOSECONDS);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\TimeSupplier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */