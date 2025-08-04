/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum StructureTerrainAdaptation
/*    */   implements StringIdentifiable {
/*    */   NONE("none"),
/*    */   BURY("bury"),
/*    */   BEARD_THIN("beard_thin"),
/*    */   BEARD_BOX("beard_box"),
/*    */   ENCAPSULATE("encapsulate");
/*    */   public static final Codec<StructureTerrainAdaptation> CODEC;
/*    */   private final String name;
/*    */   
/*    */   StructureTerrainAdaptation(String name) {
/* 17 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 22 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<StructureTerrainAdaptation>)StringIdentifiable.createCodec(StructureTerrainAdaptation::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\StructureTerrainAdaptation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */