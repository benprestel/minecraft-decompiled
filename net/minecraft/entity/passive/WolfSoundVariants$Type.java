/*    */ package net.minecraft.entity.passive;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum Type
/*    */ {
/*    */   CLASSIC("classic", ""),
/*    */   PUGLIN("puglin", "_puglin"),
/*    */   SAD("sad", "_sad"),
/*    */   ANGRY("angry", "_angry"),
/*    */   GRUMPY("grumpy", "_grumpy"),
/*    */   BIG("big", "_big"),
/*    */   CUTE("cute", "_cute");
/*    */   private final String id;
/*    */   private final String suffix;
/*    */   
/*    */   Type(String id, String suffix) {
/* 56 */     this.id = id;
/* 57 */     this.suffix = suffix;
/*    */   }
/*    */   
/*    */   public String getId() {
/* 61 */     return this.id;
/*    */   }
/*    */   
/*    */   public String getSoundEventSuffix() {
/* 65 */     return this.suffix;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WolfSoundVariants$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */