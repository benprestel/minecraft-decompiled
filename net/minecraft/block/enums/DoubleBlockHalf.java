/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public enum DoubleBlockHalf
/*    */   implements StringIdentifiable {
/*    */   UPPER(Direction.DOWN),
/*    */   LOWER(Direction.UP);
/*    */   private final Direction oppositeDirection;
/*    */   
/*    */   DoubleBlockHalf(Direction oppositeDirection) {
/* 13 */     this.oppositeDirection = oppositeDirection;
/*    */   }
/*    */   
/*    */   public Direction getOppositeDirection() {
/* 17 */     return this.oppositeDirection;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 21 */     return asString();
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 26 */     return (this == UPPER) ? "upper" : "lower";
/*    */   }
/*    */   
/*    */   public DoubleBlockHalf getOtherHalf() {
/* 30 */     return (this == UPPER) ? LOWER : UPPER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\DoubleBlockHalf.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */