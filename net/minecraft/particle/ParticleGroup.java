/*    */ package net.minecraft.particle;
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
/*    */ public class ParticleGroup
/*    */ {
/*    */   private final int maxCount;
/*    */   
/*    */   public ParticleGroup(int maxCount) {
/* 24 */     this.maxCount = maxCount;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 32 */   public static final ParticleGroup SPORE_BLOSSOM_AIR = new ParticleGroup(1000); public int getMaxCount() { return this.maxCount; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\ParticleGroup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */