/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum ChestType
/*    */   implements StringIdentifiable {
/*    */   SINGLE("single"),
/*    */   LEFT("left"),
/*    */   RIGHT("right");
/*    */   private final String name;
/*    */   
/*    */   ChestType(String name) {
/* 13 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 18 */     return this.name;
/*    */   }
/*    */   
/*    */   public ChestType getOpposite() {
/* 22 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: case 1: case 2: break; }  return 
/*    */ 
/*    */       
/* 25 */       LEFT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\ChestType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */