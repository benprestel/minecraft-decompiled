/*    */ package net.minecraft.util;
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
/*    */ public enum Confidence
/*    */ {
/*    */   PROBABLY_NOT("Probably not.", false),
/*    */   VERY_LIKELY("Very likely;", true),
/*    */   DEFINITELY("Definitely;", true);
/*    */   final String description;
/*    */   final boolean modded;
/*    */   
/*    */   Confidence(String description, boolean modded) {
/* 48 */     this.description = description;
/* 49 */     this.modded = modded;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ModStatus$Confidence.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */