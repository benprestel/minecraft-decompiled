/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum StairShape
/*    */   implements StringIdentifiable {
/*    */   STRAIGHT("straight"),
/*    */   INNER_LEFT("inner_left"),
/*    */   INNER_RIGHT("inner_right"),
/*    */   OUTER_LEFT("outer_left"),
/*    */   OUTER_RIGHT("outer_right");
/*    */   private final String name;
/*    */   
/*    */   StairShape(String name) {
/* 15 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 19 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 24 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\StairShape.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */