/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum BlockFace
/*    */   implements StringIdentifiable {
/*    */   FLOOR("floor"),
/*    */   WALL("wall"),
/*    */   CEILING("ceiling");
/*    */   private final String name;
/*    */   
/*    */   BlockFace(String name) {
/* 13 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 18 */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\BlockFace.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */