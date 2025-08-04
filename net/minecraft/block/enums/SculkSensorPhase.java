/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum SculkSensorPhase
/*    */   implements StringIdentifiable {
/*    */   INACTIVE("inactive"),
/*    */   ACTIVE("active"),
/*    */   COOLDOWN("cooldown");
/*    */   private final String name;
/*    */   
/*    */   SculkSensorPhase(String name) {
/* 13 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 17 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 22 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\SculkSensorPhase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */