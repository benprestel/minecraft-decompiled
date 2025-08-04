/*    */ package net.minecraft.world;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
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
/*    */ public enum BoundingBox
/*    */   implements StringIdentifiable
/*    */ {
/*    */   PIECE("piece"),
/*    */   STRUCTURE("full");
/*    */   public static final Codec<BoundingBox> CODEC;
/*    */   private final String name;
/*    */   
/*    */   BoundingBox(String name) {
/* 26 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 31 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<BoundingBox>)StringIdentifiable.createCodec(BoundingBox::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\StructureSpawns$BoundingBox.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */