/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum ComparatorMode
/*    */   implements StringIdentifiable {
/*    */   COMPARE("compare"),
/*    */   SUBTRACT("subtract");
/*    */   private final String name;
/*    */   
/*    */   ComparatorMode(String name) {
/* 12 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 16 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 21 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\ComparatorMode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */