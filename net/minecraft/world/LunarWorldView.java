/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.world.dimension.DimensionType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface LunarWorldView
/*    */   extends WorldView
/*    */ {
/*    */   long getLunarTime();
/*    */   
/*    */   default float getMoonSize() {
/* 14 */     return DimensionType.MOON_SIZES[getDimension().getMoonPhase(getLunarTime())];
/*    */   }
/*    */   
/*    */   default float getSkyAngle(float tickProgress) {
/* 18 */     return getDimension().getSkyAngle(getLunarTime());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default int getMoonPhase() {
/* 27 */     return getDimension().getMoonPhase(getLunarTime());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\LunarWorldView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */