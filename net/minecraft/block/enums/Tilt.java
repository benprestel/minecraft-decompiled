/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum Tilt
/*    */   implements StringIdentifiable {
/*    */   NONE("none", true),
/*    */   UNSTABLE("unstable", false),
/*    */   PARTIAL("partial", true),
/*    */   FULL("full", true);
/*    */   private final String name;
/*    */   private final boolean stable;
/*    */   
/*    */   Tilt(String name, boolean stable) {
/* 15 */     this.name = name;
/* 16 */     this.stable = stable;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 21 */     return this.name;
/*    */   }
/*    */   
/*    */   public boolean isStable() {
/* 25 */     return this.stable;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\Tilt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */