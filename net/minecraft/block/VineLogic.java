/*    */ package net.minecraft.block;
/*    */ 
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class VineLogic {
/*    */   private static final double field_31198 = 0.826D;
/*    */   public static final double field_31197 = 0.1D;
/*    */   
/*    */   public static boolean isValidForWeepingStem(BlockState state) {
/* 10 */     return state.isAir();
/*    */   }
/*    */   
/*    */   public static int getGrowthLength(Random random) {
/* 14 */     double d = 1.0D;
/*    */     
/*    */     int i;
/* 17 */     for (i = 0; random.nextDouble() < d; i++) {
/* 18 */       d *= 0.826D;
/*    */     }
/*    */     
/* 21 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\VineLogic.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */