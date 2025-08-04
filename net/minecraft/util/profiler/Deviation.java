/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import java.time.Instant;
/*    */ 
/*    */ public final class Deviation {
/*    */   public final Instant instant;
/*    */   public final int ticks;
/*    */   public final ProfileResult result;
/*    */   
/*    */   public Deviation(Instant instant, int ticks, ProfileResult result) {
/* 11 */     this.instant = instant;
/* 12 */     this.ticks = ticks;
/* 13 */     this.result = result;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\Deviation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */