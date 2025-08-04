/*    */ package net.minecraft.block;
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
/*    */ public enum Type
/*    */   implements SkullBlock.SkullType
/*    */ {
/*    */   SKELETON("skeleton"),
/*    */   WITHER_SKELETON("wither_skeleton"),
/*    */   PLAYER("player"),
/*    */   ZOMBIE("zombie"),
/*    */   CREEPER("creeper"),
/*    */   PIGLIN("piglin"),
/*    */   DRAGON("dragon");
/*    */   private final String id;
/*    */   
/*    */   Type(String id) {
/* 90 */     this.id = id;
/* 91 */     TYPES.put(id, this);
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 96 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SkullBlock$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */