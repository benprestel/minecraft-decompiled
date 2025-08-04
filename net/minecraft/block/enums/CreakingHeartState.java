/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum CreakingHeartState
/*    */   implements StringIdentifiable {
/*    */   UPROOTED("uprooted"),
/*    */   DORMANT("dormant"),
/*    */   AWAKE("awake");
/*    */   private final String id;
/*    */   
/*    */   CreakingHeartState(String id) {
/* 13 */     this.id = id;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 17 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 22 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\CreakingHeartState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */