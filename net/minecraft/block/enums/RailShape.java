/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum RailShape
/*    */   implements StringIdentifiable {
/*    */   NORTH_SOUTH("north_south"),
/*    */   EAST_WEST("east_west"),
/*    */   ASCENDING_EAST("ascending_east"),
/*    */   ASCENDING_WEST("ascending_west"),
/*    */   ASCENDING_NORTH("ascending_north"),
/*    */   ASCENDING_SOUTH("ascending_south"),
/*    */   SOUTH_EAST("south_east"),
/*    */   SOUTH_WEST("south_west"),
/*    */   NORTH_WEST("north_west"),
/*    */   NORTH_EAST("north_east");
/*    */   private final String name;
/*    */   
/*    */   RailShape(String name) {
/* 20 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 24 */     return this.name;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 28 */     return this.name;
/*    */   }
/*    */   
/*    */   public boolean isAscending() {
/* 32 */     return (this == ASCENDING_NORTH || this == ASCENDING_EAST || this == ASCENDING_SOUTH || this == ASCENDING_WEST);
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 37 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\RailShape.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */