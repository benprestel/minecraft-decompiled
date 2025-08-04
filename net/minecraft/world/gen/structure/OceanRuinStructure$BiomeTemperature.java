/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.dynamic.Codecs;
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
/*    */ public enum BiomeTemperature
/*    */   implements StringIdentifiable
/*    */ {
/*    */   WARM("warm"),
/*    */   COLD("cold");
/*    */   public static final Codec<BiomeTemperature> CODEC;
/*    */   @Deprecated
/*    */   public static final Codec<BiomeTemperature> ENUM_NAME_CODEC;
/*    */   private final String name;
/*    */   
/*    */   BiomeTemperature(String name) {
/* 62 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 66 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 71 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = (Codec<BiomeTemperature>)StringIdentifiable.createCodec(BiomeTemperature::values);
/*    */     ENUM_NAME_CODEC = Codecs.enumByName(BiomeTemperature::valueOf);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\OceanRuinStructure$BiomeTemperature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */