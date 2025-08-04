/*    */ package net.minecraft.world.explosion;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum DestructionType
/*    */ {
/*    */   KEEP(false),
/*    */   DESTROY(true),
/*    */   DESTROY_WITH_DECAY(true),
/*    */   TRIGGER_BLOCK(false);
/*    */   private final boolean destroysBlocks;
/*    */   
/*    */   DestructionType(boolean destroysBlocks) {
/* 55 */     this.destroysBlocks = destroysBlocks;
/*    */   }
/*    */   
/*    */   public boolean destroysBlocks() {
/* 59 */     return this.destroysBlocks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\explosion\Explosion$DestructionType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */