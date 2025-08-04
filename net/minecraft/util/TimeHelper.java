/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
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
/*    */ public class TimeHelper
/*    */ {
/*    */   public static final long SECOND_IN_NANOS = TimeUnit.SECONDS.toNanos(1L);
/*    */   public static final long MILLI_IN_NANOS = TimeUnit.MILLISECONDS.toNanos(1L);
/*    */   public static final long SECOND_IN_MILLIS = TimeUnit.SECONDS.toMillis(1L);
/*    */   public static final long HOUR_IN_SECONDS = TimeUnit.HOURS.toSeconds(1L);
/*    */   public static final int MINUTE_IN_SECONDS = (int)TimeUnit.MINUTES.toSeconds(1L);
/*    */   
/*    */   public static UniformIntProvider betweenSeconds(int min, int max) {
/* 36 */     return UniformIntProvider.create(min * 20, max * 20);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\TimeHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */